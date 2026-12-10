/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package dev.boze.client.instances.impl;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.boze.api.addon.Addon;
import dev.boze.api.internal.interfaces.IJson;
import dev.boze.api.utility.config.Serializable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

public class JsonImpl
implements IJson {
    private static final Map d = new HashMap(13);

    @Override
    public boolean saveObject(Addon addon, String string, Serializable serializable) {
        FileWriter fileWriter;
        GsonBuilder gsonBuilder = new GsonBuilder();
        Gson gson = gsonBuilder.setPrettyPrinting().create();
        try {
            fileWriter = new FileWriter(new File(addon.getDir(), string + ".json"));
        }
        catch (IOException iOException) {
            return false;
        }
        try {
            JsonParser jsonParser = new JsonParser();
            JsonElement jsonElement = jsonParser.parse(serializable.toJson().toString());
            String string2 = gson.toJson(jsonElement);
            fileWriter.write(string2);
        }
        catch (IOException iOException) {
            try {
                fileWriter.flush();
                fileWriter.close();
            }
            catch (IOException iOException2) {
                // empty catch block
            }
            return false;
        }
        try {
            fileWriter.flush();
            fileWriter.close();
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }

    @Override
    public Serializable loadObject(Addon addon, String string, Serializable serializable) {
        try {
            JsonParser jsonParser = new JsonParser();
            FileReader fileReader = new FileReader(new File(addon.getDir(), string + ".json"));
            JsonObject jsonObject = (JsonObject)jsonParser.parse((Reader)fileReader);
            serializable.fromJson(jsonObject);
            return serializable;
        }
        catch (Exception exception) {
            return null;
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

