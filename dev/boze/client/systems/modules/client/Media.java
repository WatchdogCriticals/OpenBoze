/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.MediaSetting;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Media
extends Module {
    public static final Media x;
    private final ToggleOption y;
    public final ToggleOption z;
    public final MediaSetting A;
    private static final long B;
    private static final Map E;

    private Media() {
        long l = B ^ 0x219B2E15488AL;
        long l2 = l ^ 0x7AE3E86BDECBL;
        super("Media", "Hide players' names/skins", HudGraphMode.Client, l2);
        this.y = new ToggleOption("NameProtect", true, "Hide player's names in nametags");
        this.z = new ToggleOption("SkinProtect", true, "Hide player's skins");
        this.A = new MediaSetting("Usernames", "Protected names/skins");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Object[] objectArray) {
        String string;
        block21: {
            String string2;
            block19: {
                Object object;
                CallSite callSite;
                long l;
                block20: {
                    block18: {
                        string2 = (String)objectArray[0];
                        l = (Long)objectArray[1];
                        l = B ^ l;
                        callSite = ZkmStringPool.a("r", (long)-8281680568525000373L, (long)l);
                        
                        object = ZkmStringPool.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8107141247816718624L, (long)l);
                        if (callSite == false) break block18;
                    
                        {
                            if (object == false) break block19;
                        }
                        object = Media.x.y.a();
                    }
                    
                    if (callSite == false) break block20;
                
                    {
                        if (object == false) break block19;
                    }
                    object = Media.x.A.a(new Object[0]).isEmpty();
                }
                if (object == false) {
                    String string3 = string2.toLowerCase(Locale.ROOT);
                    for (Map.Entry entry : Media.x.A.a(new Object[0]).entrySet()) {
                        int n;
                        String string4 = (String)entry.getKey();
                        string = string3;
                        if (callSite == false) break block21;
                        Object object2 = n = string.indexOf(string4);
                        if (l > 0L) {
                            if (object2 != -1) {
                                String string5;
                                block22: {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    int n2 = 0;
                                    while (n != -1) {
                                        stringBuilder.append(string2, n2, n);
                                        stringBuilder.append((String)entry.getValue());
                                        n2 = n + string4.length();
                                        string5 = string3;
                                        if (l > 0L) {
                                            n = string5.indexOf(string4, n2);
                                            
                                            continue;
                                        
                                        }
                                        break block22;
                                    }
                                    stringBuilder.append(string2, n2, string2.length());
                                    string2 = stringBuilder.toString();
                                    string5 = string2.toLowerCase(Locale.ROOT);
                                }
                                string3 = string5;
                            }
                            object2 = callSite;
                        }
                        if (object2 != 0) continue;
                    }
                }
            }
            string = string2;
        }
        return string;
    }

    static {
        B = 49201346336653L;
        E = new HashMap(13);
        x = new Media();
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

