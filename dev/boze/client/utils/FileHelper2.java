/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.PingBypass;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class FileHelper2 {
    private final FileWriter a;
    private static final long b = 68167086690065L;
    private static final Map e = new HashMap(13);

    public FileHelper2(FileWriter fileWriter) {
        this.a = fileWriter;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l2 = (l = b ^ l) ^ 0x4D0590804222L;
            int n = (int)(l2 >>> 48);
            int n2 = (int)(l2 << 16 >>> 32);
            int n3 = (int)(l2 << 48 >>> 48);
            CallSite callSite = ZkmStringPool.a("r", (long)-5410859348541380601L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new Object[0];
            objectArray2[0] = "# Features";
            this.e(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = (int)((short)n3);
            objectArray3[2] = n2;
            objectArray3[1] = HudGraphMode.Combat;
            objectArray3[0] = (int)((char)n);
            this.b(objectArray3);
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = (int)((short)n3);
            objectArray4[2] = n2;
            objectArray4[1] = HudGraphMode.Misc;
            objectArray4[0] = (int)((char)n);
            this.b(objectArray4);
            CallSite callSite2 = callSite;
            
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = (int)((short)n3);
            objectArray5[2] = n2;
            objectArray5[1] = HudGraphMode.Movement;
            objectArray5[0] = (int)((char)n);
            this.b(objectArray5);
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = (int)((short)n3);
            objectArray6[2] = n2;
            objectArray6[1] = HudGraphMode.Legit;
            objectArray6[0] = (int)((char)n);
            this.b(objectArray6);
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = (int)((short)n3);
            objectArray7[2] = n2;
            objectArray7[1] = HudGraphMode.Render;
            objectArray7[0] = (int)((char)n);
            this.b(objectArray7);
            Object[] objectArray8 = new Object[4];
            objectArray8[3] = (int)((short)n3);
            objectArray8[2] = n2;
            objectArray8[1] = HudGraphMode.Hud;
            objectArray8[0] = (int)((char)n);
            this.b(objectArray8);
            Object[] objectArray9 = new Object[4];
            objectArray9[3] = (int)((short)n3);
            objectArray9[2] = n2;
            objectArray9[1] = HudGraphMode.Graph;
            objectArray9[0] = (int)((char)n);
            this.b(objectArray9);
            Object[] objectArray10 = new Object[4];
            objectArray10[3] = (int)((short)n3);
            objectArray10[2] = n2;
            objectArray10[1] = HudGraphMode.Client;
            objectArray10[0] = (int)((char)n);
            this.b(objectArray10);
            if (callSite2 != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)-5307352629213237808L, (long)l) == false ? 1 : 0) != 0, (long)-5294048028236467194L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        block12: {
            int n = (Integer)objectArray[0];
            HudGraphMode hudGraphMode = (HudGraphMode)((Object)objectArray[1]);
            int n2 = (Integer)objectArray[2];
            int n3 = (Integer)objectArray[3];
            long l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ b;
            long l2 = l ^ 0x54D4D5D21426L;
            CallSite callSite = ZkmStringPool.a("r", (long)4169124813734569268L, (long)l);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new Object[0];
            objectArray2[0] = "<details class=\"module-category-details\">";
            this.e(objectArray2);
            CallSite callSite2 = callSite;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = new Object[]{hudGraphMode.toString()};
            objectArray3[0] = "<summary class=\"module-category\">%s</summary>";
            this.e(objectArray3);
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)4214539453871501083L, (long)l))).a) {
                
                if (callSite2 == null) break block12;
            
                {
                    if (module.g != hudGraphMode) continue;
                }
                
                if (module instanceof PingBypass) {
                    continue;
                }
            
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = module;
                objectArray4[0] = l2;
                this.c(objectArray4);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = new Object[0];
            objectArray5[0] = "\n</details>";
            this.e(objectArray5);
        }
    }

    private void c(Object[] objectArray) {
        block8: {
            CallSite callSite;
            long l;
            Module module;
            long l2;
            block6: {
                String string;
                block7: {
                    l2 = (Long)objectArray[0];
                    module = (Module)objectArray[1];
                    l = (l2 = b ^ l2) ^ 0x291A646B43DL;
                    CallSite callSite2 = ZkmStringPool.a("r", (long)-2095055882319249917L, (long)l2);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "<details class=\"module-details\">";
                    this.e(objectArray2);
                    callSite = callSite2;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = new Object[]{module.c};
                    objectArray3[0] = "<summary class=\"module\">%s</summary>";
                    this.e(objectArray3);
                    string = module.e;
                    
                    if (callSite == null) break block6;
                    if (!string.contains("\n")) break block7;
                
                    string = string.substring(0, string.indexOf("\n"));
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = new Object[]{string};
                objectArray4[0] = "\n%s\n";
                this.e(objectArray4);
            }
            Iterator iterator = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)-2150447399115687149L, (long)l2).iterator();
            while (iterator.hasNext()) {
                OptionBase optionBase = (OptionBase)iterator.next();
                
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l;
                objectArray5[0] = optionBase;
                this.d(objectArray5);
                if (callSite != null) {
                    continue;
                }
                break block8;
            
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = new Object[0];
            objectArray6[0] = "\n</details>";
            this.e(objectArray6);
        }
    }

    private void d(Object[] objectArray) {
        block10: {
            String string;
            int n;
            OptionBase optionBase;
            block11: {
                OptionBase optionBase2;
                CallSite callSite;
                long l;
                block8: {
                    block9: {
                        block6: {
                            block7: {
                                optionBase = (OptionBase)objectArray[0];
                                l = (Long)objectArray[1];
                                l = b ^ l;
                                n = 0;
                                callSite = ZkmStringPool.a("r", (long)-7367639776352090833L, (long)l);
                                
                                optionBase2 = optionBase.e;
                                if (callSite == null) break block6;
                                if (optionBase2 == null) break block7;
                            
                                ++n;
                            }
                            optionBase2 = optionBase.g;
                        }
                        
                        if (callSite == null) break block8;
                        if (optionBase2 == null) break block9;
                    
                        ++n;
                    }
                    optionBase2 = optionBase;
                }
                string = optionBase2.b;
                
                if (callSite == null) break block10;
                if (!string.contains("\n")) break block11;
            
                string = string.substring(0, string.indexOf("\n"));
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = new Object[]{optionBase.a, string};
            objectArray2[0] = "    ".repeat(n) + "- %s: %s";
            this.e(objectArray2);
        }
    }

    private void e(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        try {
            this.a.write(String.format(string, objectArray2) + "\n");
        }
        catch (IOException iOException) {
            // empty catch block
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

