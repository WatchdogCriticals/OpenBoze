/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtAccounter
 *  net.minecraft.nbt.NbtException
 *  net.minecraft.nbt.NbtIo
 *  org.apache.commons.io.IOUtils
 */
package dev.boze.client.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.client.command.arguments.ArgumentTypeImpl;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.gui.components.AccountComponent1;
import dev.boze.client.gui.components.ClientComponent132;
import dev.boze.client.gui.components.ConfigComponent2;
import dev.boze.client.gui.components.MacroComponent1;
import dev.boze.client.utils.BozeFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.PreviewModuleHelper;
import dev.boze.client.utils.data.CollectionHolder;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtException;
import net.minecraft.nbt.NbtIo;
import org.apache.commons.io.IOUtils;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GETFileHelper {
    public static final File a;
    public static final File b;
    public static final File c;
    public static final File d;
    public static final File e;
    public static final File f;
    public static final File g;
    public static final File h;
    public static final File i;
    public static String j;
    public static boolean k;
    private static final long m;
    private static final Map p;

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = m ^ l) ^ 0x1DA664D43D8EL;
        CallSite callSite = ZkmStringPool.a("r", (long)-4824217329578823672L, (long)l);
        try {
            String string;
            block11: {
                File file;
                block10: {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l2;
                    File file2 = new File(BozeFileHelper.a(objectArray2), "at");
                    file = file2;
                    if (callSite == false) break block10;
                    {
                        catch (Exception exception) {
                            throw ZkmStringPool.a("r", (Object)exception, (long)-4742246773432677609L, (long)l);
                        }
                    }
                    try {
                        if (!file.exists()) return;
                        file = file2;
                    }
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-4742246773432677609L, (long)l);
                    }
                }
                String string2 = Files.readString(file.toPath());
                string = string2;
                if (callSite == false) break block11;
                {
                    catch (Exception exception) {
                        throw ZkmStringPool.a("r", (Object)exception, (long)-4742246773432677609L, (long)l);
                    }
                }
                try {
                    if (string.length() <= 1) return;
                    string = string2;
                }
                catch (Exception exception) {
                    throw ZkmStringPool.a("r", (Object)exception, (long)-4742246773432677609L, (long)l);
                }
            }
            j = string;
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void b(Object[] objectArray) {
        Bootstrap.c.mkdir();
        a.mkdir();
        b.mkdir();
        c.mkdir();
        d.mkdir();
        e.mkdir();
        f.mkdir();
        g.mkdir();
        h.mkdir();
        i.mkdir();
    }

    public static void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x213AC2A1715DL;
        long l4 = l2 ^ 0x5C06DE44F9DBL;
        long l5 = l2 ^ 0x52FA773212B2L;
        long l6 = l2 ^ 0x5C06DE44F9DBL;
        long l7 = l2 ^ 0x32546D21976L;
        long l8 = l2 ^ 0x5C06DE44F9DBL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = false;
        MainProfileTaskHelper.e(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l8;
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-5650958431887070060L, (long)l))).a(objectArray3);
        objectArray4[2] = "accounts";
        objectArray4[1] = Bootstrap.c;
        objectArray4[0] = l5;
        GETFileHelper.e(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-5689111967811452476L, (long)l))).a(objectArray5);
        objectArray6[2] = "macros";
        objectArray6[1] = Bootstrap.c;
        objectArray6[0] = l5;
        GETFileHelper.e(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l6;
        Object[] objectArray8 = new Object[4];
        objectArray8[3] = ((ClientComponent132)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-5680882408455575098L, (long)l))).a(objectArray7);
        objectArray8[2] = "proxies";
        objectArray8[1] = Bootstrap.c;
        objectArray8[0] = l5;
        GETFileHelper.e(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l7;
        Object[] objectArray10 = new Object[4];
        objectArray10[3] = ConfigComponent2.a.b(objectArray9);
        objectArray10[2] = "local-storage";
        objectArray10[1] = Bootstrap.c;
        objectArray10[0] = l5;
        GETFileHelper.e(objectArray10);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x17BD56AA77A6L;
        long l4 = l2 ^ 0x1AD093C8A497L;
        long l5 = l2 ^ 0x30A58011BFD3L;
        long l6 = l2 ^ 0x633CE836034AL;
        long l7 = l2 ^ 0x4021F181BCA6L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l5;
        objectArray2[1] = "accounts";
        objectArray2[0] = Bootstrap.c;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = GETFileHelper.a(objectArray2);
        ((AccountComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2058102367340249480L, (long)l))).a(objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l5;
        objectArray4[1] = "macros";
        objectArray4[0] = Bootstrap.c;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l6;
        objectArray5[0] = GETFileHelper.a(objectArray4);
        ((MacroComponent1)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2022165450217450712L, (long)l))).a(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l5;
        objectArray6[1] = "proxies";
        objectArray6[0] = Bootstrap.c;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = GETFileHelper.a(objectArray6);
        objectArray7[0] = l3;
        ((ClientComponent132)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)2032646812809479386L, (long)l))).a(objectArray7);
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = l5;
        objectArray8[1] = "local-storage";
        objectArray8[0] = Bootstrap.c;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = GETFileHelper.a(objectArray8);
        objectArray9[0] = l7;
        ConfigComponent2.a.a(objectArray9);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void e(Object[] objectArray) {
        FileWriter fileWriter;
        long l = (Long)objectArray[0];
        File file = (File)objectArray[1];
        String string = (String)objectArray[2];
        JsonObject jsonObject = (JsonObject)objectArray[3];
        l = m ^ l;
        try {
            if (jsonObject == null) {
                return;
            }
        }
        catch (IOException iOException) {
            throw ZkmStringPool.a("r", (Object)iOException, (long)-7192129933484971753L, (long)l);
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        Gson gson = gsonBuilder.setPrettyPrinting().create();
        try {
            fileWriter = new FileWriter(new File(file, string + ".json"));
        }
        catch (IOException iOException) {
            return;
        }
        try {
            JsonParser jsonParser = new JsonParser();
            JsonElement jsonElement = jsonParser.parse(jsonObject.toString());
            String string2 = gson.toJson(jsonElement);
            fileWriter.write(string2);
        }
        catch (IOException iOException) {
        }
        finally {
            try {
                fileWriter.flush();
                fileWriter.close();
            }
            catch (IOException iOException) {}
        }
    }

    public static JsonObject a(Object[] objectArray) {
        File file = (File)objectArray[0];
        String string = (String)objectArray[1];
        ((Long)objectArray[2]).longValue();
        try {
            JsonParser jsonParser = new JsonParser();
            FileReader fileReader = new FileReader(new File(file, string + ".json"));
            return (JsonObject)jsonParser.parse((Reader)fileReader);
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static byte[] a(Object[] var0) {
        var1_1 = (String)var0[0];
        var4_2 = (CompoundTag)var0[1];
        var2_3 = (Long)var0[2];
        var2_3 = GETFileHelper.m ^ var2_3;
        var6_4 = new ByteArrayOutputStream();
        var5_5 = ZkmStringPool.a("r", (long)4659327843051947774L, (long)var2_3);
        NbtIo.write((CompoundTag)var4_2, (DataOutput)new DataOutputStream(var6_4));
        var7_6 = var6_4.toByteArray();
        try {
            v0 = var7_6.length;
            v1 = 0x2000000;
        }
        catch (NbtException v2) {
            try {
                throw ZkmStringPool.a("r", (Object)v2, (long)4828543837310711333L, (long)var2_3);
            }
            catch (NbtException v3) {
                try {
                    throw ZkmStringPool.a("r", (Object)v3, (long)4828543837310711333L, (long)var2_3);
                }
                catch (NbtException v4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v4, (long)4828543837310711333L, (long)var2_3);
                    }
                    catch (NbtException v5) {
                        throw ZkmStringPool.a("r", (Object)v5, (long)4828543837310711333L, (long)var2_3);
                    }
                }
            }
        }
        {
            if (v0 <= v1) ** GOTO lbl-1000
        }
        Bootstrap.a.error("Saving " + var1_1 + " at " + var7_6.length / 1024 + " KB, over the 32 MB load limit - it will not load back");
        return var7_6;
lbl-1000:
        // 1 sources

        {
            v6 = var7_6.length;
        }
        try {
            if (v6 <= 0x800000) return var7_6;
            Bootstrap.a.warn("Saving " + var1_1 + " at " + var7_6.length / 1024 + " KB, approaching the 32 MB load limit");
            return var7_6;
        }
        catch (NbtException v7) {
            throw ZkmStringPool.a("r", (Object)v7, (long)4828543837310711333L, (long)var2_3);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        ConfigProfileMode configProfileMode = (ConfigProfileMode)((Object)objectArray[3]);
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x21108AD3EF2FL;
        long l4 = l2 ^ 0x75CB12C585E0L;
        long l5 = l2 ^ 0x545A8C6DE10BL;
        long l6 = l2 ^ 0x3B09B04788CFL;
        CallSite callSite = ZkmStringPool.a("r", (long)-6998623297410133029L, (long)l);
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = string;
            if (PreviewModuleHelper.a.b(objectArray2)) {
                return;
            }
        }
        catch (IOException iOException) {
            throw ZkmStringPool.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
        }
        try {
            block19: {
                ConfigProfileMode configProfileMode2;
                ConfigProfileMode configProfileMode3;
                block17: {
                    block18: {
                        block15: {
                            URL uRL = new URL("https://config.boze.dev/upload_" + configProfileMode.name().toLowerCase(Locale.ROOT));
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)-7176507478500658920L, (long)l));
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"POST", (long)-7166745423955170562L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-7100822213954758816L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-6931698031976189857L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Content-Type", (Object)"application/octet-stream", (long)-7264638828130671934L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-7264638828130671934L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-7264638828130671934L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-7264638828130671934L, (long)l);
                            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-7018596606811719877L, (long)l);
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l5;
                            objectArray3[1] = compoundTag;
                            objectArray3[0] = string;
                            ((OutputStream)((Object)callSite2)).write(GETFileHelper.a(objectArray3));
                            ((OutputStream)((Object)callSite2)).flush();
                            ((OutputStream)((Object)callSite2)).close();
                            CallSite callSite3 = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-7165769227833308275L, (long)l);
                            if (callSite == false) break block15;
                            {
                                catch (IOException iOException) {
                                    throw ZkmStringPool.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                                }
                            }
                            try {
                                if (callSite3 != 200) {
                                    Bootstrap.a.warn("Unable to save " + string + ", this might result in some settings being reset/reverted");
                                }
                            }
                            catch (IOException iOException) {
                                throw ZkmStringPool.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                            }
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-7143212985800039566L, (long)l);
                        }
                        try {
                            configProfileMode3 = configProfileMode;
                            configProfileMode2 = ConfigProfileMode.PROFILE;
                            if (callSite == false) break block17;
                            if (configProfileMode3 != configProfileMode2) break block18;
                            break block19;
                        }
                        catch (IOException iOException) {
                            throw ZkmStringPool.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                        }
                    }
                    configProfileMode3 = configProfileMode;
                    configProfileMode2 = ConfigProfileMode.CONFIG;
                }
                try {
                    if (configProfileMode3 == configProfileMode2) {
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = string;
                        objectArray4[0] = l4;
                        ArgumentTypeImpl.a(objectArray4);
                    }
                }
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-7069756989668153148L, (long)l);
                }
            }
            Bootstrap.a.info("Saved " + string + " to " + configProfileMode.name().toLowerCase(Locale.ROOT) + "s");
            return;
        }
        catch (IOException iOException) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l6;
            objectArray5[0] = iOException;
            CollectionHolder.a(objectArray5);
            Bootstrap.a.warn("Error saving " + string + ", this might result in some settings being reset/reverted");
        }
    }

    public static String a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        String string2 = (String)objectArray[3];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0xFF360A87FEL;
        long l4 = l2 ^ 0x75B530B489DAL;
        long l5 = l2 ^ 0x1AE60C9EE01EL;
        try {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l3;
            objectArray2[0] = string;
            if (PreviewModuleHelper.a.b(objectArray2)) {
                return null;
            }
        }
        catch (IOException iOException) {
            throw ZkmStringPool.a("r", (Object)iOException, (long)-778545946615627755L, (long)l);
        }
        try {
            URL uRL = new URL("https://config.boze.dev/share");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)-813236633652307511L, (long)l));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"POST", (long)-838871375456796113L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-745928209834475599L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-640486748285986674L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Content-Type", (Object)"application/octet-stream", (long)-864708076276839917L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-864708076276839917L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-864708076276839917L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-864708076276839917L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Type", (Object)string2, (long)-864708076276839917L, (long)l);
            CallSite callSite = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-699801227560427542L, (long)l);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l4;
            objectArray3[1] = compoundTag;
            objectArray3[0] = string;
            ((OutputStream)((Object)callSite)).write(GETFileHelper.a(objectArray3));
            ((OutputStream)((Object)callSite)).flush();
            ((OutputStream)((Object)callSite)).close();
            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-837894699379629220L, (long)l);
            try {
                if (callSite2 != 200) {
                    Bootstrap.a.warn("Unable to share " + string);
                }
            }
            catch (IOException iOException) {
                throw ZkmStringPool.a("r", (Object)iOException, (long)-778545946615627755L, (long)l);
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-637076285299016204L, (long)l))));
            String string3 = bufferedReader.readLine();
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-860446680733512797L, (long)l);
            return string3;
        }
        catch (IOException iOException) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l5;
            objectArray4[0] = iOException;
            CollectionHolder.a(objectArray4);
            Bootstrap.a.warn("Unable to share " + string);
            return null;
        }
    }

    public static CompoundTag a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        ConfigProfileMode configProfileMode = (ConfigProfileMode)((Object)objectArray[2]);
        long l2 = (l = m ^ l) ^ 0x31A7E3220BA7L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = 0;
        objectArray2[2] = configProfileMode;
        objectArray2[1] = l2;
        objectArray2[0] = string;
        return GETFileHelper.b(objectArray2);
    }

    public static CompoundTag b(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        ConfigProfileMode configProfileMode = (ConfigProfileMode)((Object)objectArray[2]);
        int n = (Integer)objectArray[3];
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x162A9F5D3FEAL;
        long l4 = l2 ^ 0x6C63559A14DDL;
        long l5 = l2 ^ 0x6CBFB383B121L;
        try {
            URL uRL = new URL("https://config.boze.dev/download_" + configProfileMode.name().toLowerCase(Locale.ROOT));
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)-6518472489590552330L, (long)l));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"GET", (long)-6528868486134181104L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-6585783934917661042L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-6475051551373342287L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-6719222417332970708L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-6719222417332970708L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-6719222417332970708L, (long)l);
            CompoundTag compoundTag = NbtIo.read((DataInput)new DataInputStream((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-6478480669521449781L, (long)l))), (NbtAccounter)NbtAccounter.create((long)0x2000000L));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-6543622417281295716L, (long)l);
            Bootstrap.a.info("Loaded " + string + " from " + configProfileMode.name().toLowerCase(Locale.ROOT) + "s");
            return compoundTag;
        }
        catch (NbtException nbtException) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l5;
            objectArray2[0] = nbtException;
            CollectionHolder.a(objectArray2);
            Bootstrap.a.error("Refused to parse " + string + ", it is malformed or larger than the 32 MB limit");
            return new CompoundTag();
        }
        catch (FileNotFoundException fileNotFoundException) {
            Bootstrap.a.error("Unable to find " + string + " on the server, it may have been deleted");
            return new CompoundTag();
        }
        catch (IOException iOException) {
            try {
                if (n < 3) {
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = ++n;
                    objectArray3[2] = configProfileMode;
                    objectArray3[1] = l3;
                    objectArray3[0] = string;
                    return GETFileHelper.b(objectArray3);
                }
            }
            catch (NbtException nbtException) {
                throw ZkmStringPool.a("r", (Object)((Object)nbtException), (long)-6625504444669062870L, (long)l);
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = iOException;
            objectArray4[1] = l4;
            objectArray4[0] = "Error connecting to config server, tried several times";
            throw new RuntimeException(CollectionHolder.a(objectArray4), iOException);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static CompoundTag c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = m ^ l) ^ 0xA2FF6697845L;
        CallSite callSite = ZkmStringPool.a("r", (long)7950493911354860369L, (long)l);
        try {
            URL uRL = new URL("https://config.boze.dev/load");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)7849173125100355986L, (long)l));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"GET", (long)7782407229022411380L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)7926052731870570474L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)8018545319361249493L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)7756571161125458504L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)7756571161125458504L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"CID", (Object)string, (long)7756571161125458504L, (long)l);
            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)7783385622025927431L, (long)l);
            if (callSite == false) return null;
            {
                catch (NbtException nbtException) {
                    throw ZkmStringPool.a("r", (Object)((Object)nbtException), (long)7883863820665378894L, (long)l);
                }
            }
            try {
                if (callSite2 != 200) {
                    Bootstrap.a.warn("Unable to load " + string);
                    ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)7805869021340931064L, (long)l);
                    return null;
                }
            }
            catch (NbtException nbtException) {
                throw ZkmStringPool.a("r", (Object)((Object)nbtException), (long)7883863820665378894L, (long)l);
            }
            CompoundTag compoundTag = NbtIo.read((DataInput)new DataInputStream((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)8030963460128548271L, (long)l))), (NbtAccounter)NbtAccounter.create((long)0x2000000L));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)7805869021340931064L, (long)l);
            Bootstrap.a.info("Loaded " + string);
            return compoundTag;
        }
        catch (NbtException nbtException) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l2;
            objectArray2[0] = nbtException;
            CollectionHolder.a(objectArray2);
            Bootstrap.a.warn("Refused to parse " + string + ", it is malformed or larger than the 32 MB limit");
            return null;
        }
        catch (IOException iOException) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = iOException;
            CollectionHolder.a(objectArray3);
            Bootstrap.a.warn("Error loading " + string);
            return new CompoundTag();
        }
    }

    public static String[] a(Object[] objectArray) {
        ConfigProfileMode configProfileMode = (ConfigProfileMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        long l2 = (l = m ^ l) ^ 0x2A5B41A932D5L;
        try {
            URL uRL = new URL("https://config.boze.dev/get_" + configProfileMode.name().toLowerCase(Locale.ROOT));
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)-8970609747325636866L, (long)l));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"GET", (long)-8976647622843828968L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-9037917000899164026L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-9211065394092052551L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-8878634495382258396L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-8878634495382258396L, (long)l);
            String string = IOUtils.toString((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-9214481249387459901L, (long)l)));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-8991396881064428396L, (long)l);
            return string.split(",");
        }
        catch (IOException iOException) {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = iOException;
            objectArray2[1] = l2;
            objectArray2[0] = "Error connecting to config server";
            throw new RuntimeException(CollectionHolder.a(objectArray2), iOException);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        ConfigProfileMode configProfileMode = (ConfigProfileMode)((Object)objectArray[2]);
        long l2 = l = m ^ l;
        long l3 = l2 ^ 0x581EEC69361EL;
        long l4 = l2 ^ 0x37568849D11AL;
        CallSite callSite = ZkmStringPool.a("r", (long)-4104211444204647922L, (long)l);
        try {
            block16: {
                ConfigProfileMode configProfileMode2;
                ConfigProfileMode configProfileMode3;
                block14: {
                    block15: {
                        block12: {
                            URL uRL = new URL("https://config.boze.dev/delete_" + configProfileMode.name().toLowerCase(Locale.ROOT));
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)-4201049041590097715L, (long)l));
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"POST", (long)-4224491498933013717L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)-4277923155096875339L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)-4172403624036095606L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)-4396677453707429097L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)-4396677453707429097L, (long)l);
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Name", (Object)string, (long)-4396677453707429097L, (long)l);
                            CallSite callSite2 = ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-4225750267425172904L, (long)l);
                            if (callSite == false) break block12;
                            {
                                catch (IOException iOException) {
                                    throw ZkmStringPool.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                                }
                            }
                            try {
                                if (callSite2 != 200) {
                                    Bootstrap.a.warn("Unable to delete " + string);
                                }
                            }
                            catch (IOException iOException) {
                                throw ZkmStringPool.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                            }
                            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)-4248238060503811417L, (long)l);
                        }
                        try {
                            configProfileMode3 = configProfileMode;
                            configProfileMode2 = ConfigProfileMode.PROFILE;
                            if (callSite == false) break block14;
                            if (configProfileMode3 != configProfileMode2) break block15;
                            break block16;
                        }
                        catch (IOException iOException) {
                            throw ZkmStringPool.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                        }
                    }
                    configProfileMode3 = configProfileMode;
                    configProfileMode2 = ConfigProfileMode.CONFIG;
                }
                try {
                    if (configProfileMode3 == configProfileMode2) {
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = string;
                        objectArray2[0] = l3;
                        ArgumentTypeImpl.b(objectArray2);
                    }
                }
                catch (IOException iOException) {
                    throw ZkmStringPool.a("r", (Object)iOException, (long)-4308219543648407279L, (long)l);
                }
            }
            Bootstrap.a.info("Deleted " + string + " from " + configProfileMode.name().toLowerCase(Locale.ROOT) + "s");
            return;
        }
        catch (IOException iOException) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l4;
            objectArray3[0] = iOException;
            CollectionHolder.a(objectArray3);
            Bootstrap.a.warn("Error deleting " + string);
        }
    }

    public static void e() {
        long l = m ^ 0x217FE597539L;
        long l2 = l ^ 0x43A838705AC0L;
        try {
            URL uRL = new URL("https://boze.dev/api/discordlinked");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection)((Object)ZkmStringPool.a("\u00fd", (Object)uRL, (long)5649929392537690903L, (long)l));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"GET", (long)5658178798249130225L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)true, (long)5727373047027058031L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (boolean)false, (long)5603271766966215248L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"User-Agent", (Object)"Boze", (long)5269679785049927885L, (long)l);
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (Object)"Token", (Object)j, (long)5269679785049927885L, (long)l);
            String string = IOUtils.toString((InputStream)((Object)ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)5617958168341743402L, (long)l)));
            ZkmStringPool.a("\u00fd", (Object)httpsURLConnection, (long)5679405281618538877L, (long)l);
            k = string.contains("true");
        }
        catch (IOException iOException) {
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = iOException;
            CollectionHolder.a(objectArray);
        }
    }

    static {
        m = 24372318126058L;
        long l = m ^ 0x1CF321A283D0L;
        p = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-5009660629937331233L, (long)l);
        a = new File(Bootstrap.c, "fonts");
        b = new File(Bootstrap.c, "images");
        c = new File(Bootstrap.c, "spammer");
        d = new File(Bootstrap.c, "sounds");
        e = new File(Bootstrap.c, "kits");
        f = new File(Bootstrap.c, "capes");
        g = new File(Bootstrap.c, "addons");
        h = new File(Bootstrap.c, "news");
        i = new File(Bootstrap.c, "maps");
        j = "";
        k = false;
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

