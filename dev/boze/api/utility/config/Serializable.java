/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package dev.boze.api.utility.config;

import com.google.gson.JsonObject;

public interface Serializable {
    public JsonObject toJson();

    public Object fromJson(JsonObject var1);
}

