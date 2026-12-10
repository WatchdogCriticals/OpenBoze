/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import java.io.File;
import java.lang.invoke.CallSite;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BozeFileHelper {
    private static final long a = 34960973420067L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static File a(Object[] objectArray) {
        long l;
        long l2;
        block49: {
            String string;
            block47: {
                block48: {
                    String string2;
                    CallSite callSite;
                    block46: {
                        long l3;
                        block45: {
                            boolean bl;
                            String string3;
                            block43: {
                                block44: {
                                    block40: {
                                        block41: {
                                            String string4;
                                            String string5;
                                            block42: {
                                                String string6;
                                                l2 = (Long)objectArray[0];
                                                long l4 = l2 = a ^ l2;
                                                l3 = l4 ^ 0x2140C2BC0626L;
                                                l = l4 ^ 0x3F2C50C1D353L;
                                                string3 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
                                                callSite = ZkmStringPool.a("r", (long)6177047261660040772L, (long)l2);
                                                
                                                bl = string3.contains("win");
                                                if (callSite != null) break block40;
                                                if (!bl) break block41;
                                            
                                                Object[] objectArray2 = new Object[2];
                                                objectArray2[1] = "APPDATA";
                                                objectArray2[0] = l3;
                                                String string7 = BozeFileHelper.b(objectArray2);
                                                
                                                string6 = string7;
                                            
                                                {
                                                    if (string6.isEmpty()) break block42;
                                                }
                                                return Paths.get(string7, "Boze").toFile();
                                            }
                                            Object[] objectArray3 = new Object[2];
                                            objectArray3[1] = "USERPROFILE";
                                            objectArray3[0] = l3;
                                            String string8 = BozeFileHelper.b(objectArray3);
                                            
                                            string5 = string8;
                                        
                                            {
                                                string4 = !string5.isEmpty() ? string8 : System.getProperty("user.home", "");
                                            }
                                            return Paths.get(string4, "AppData", "Boze").toFile();
                                        }
                                        bl = string3.contains("mac");
                                    }
                                    
                                    if (callSite != null) break block43;
                                    if (!bl) break block44;
                                
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l;
                                    String string9 = BozeFileHelper.a(objectArray4);
                                    return Paths.get(string9, "Library", "Application Support", "Boze").toFile();
                                }
                                
                                bl = string3.contains("nix");
                            
                            }
                            
                            if (bl) break block45;
                        
                            {
                                string2 = string3;
                                if (callSite != null) break block46;
                            }
                            if (!string2.contains("nux") && !string3.contains("aix")) break block49;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = "XDG_DATA_HOME";
                        objectArray5[0] = l3;
                        string2 = BozeFileHelper.b(objectArray5);
                    }
                    String string10 = string2;
                    
                    string = string10;
                    if (callSite != null) break block47;
                
                    {
                        if (string.isEmpty()) break block48;
                    }
                    return Paths.get(string10, "boze").toFile();
                }
                Object[] objectArray6 = new Object[1];
                objectArray6[0] = l;
                string = BozeFileHelper.a(objectArray6);
            }
            String string11 = string;
            return Paths.get(string11, ".local", "share", "boze").toFile();
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        String string = BozeFileHelper.a(objectArray7);
        
        return Paths.get(string, ".boze").toFile();
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        String string;
        String string2;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                long l2 = (l = a ^ l) ^ 0x1A76E1B0356L;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "HOME";
                objectArray2[0] = l2;
                String string3 = BozeFileHelper.b(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)5821297408351193908L, (long)l);
                
                string2 = string3;
                if (callSite != null) break block5;
            
                {
                    if (string2.isEmpty()) break block6;
                }
                string = string3;
                return string;
            }
            string2 = "user.home";
        }
        string = System.getProperty(string2, "");
        return string;
    }

    private static String b(Object[] objectArray) {
        String string;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                String string2 = (String)objectArray[1];
                l = a ^ l;
                String string3 = System.getenv(string2);
                CallSite callSite = ZkmStringPool.a("r", (long)-8810033408302309823L, (long)l);
                
                string = string3;
                if (callSite != null) break block2;
                if (string == null) break block3;
            
                string = string3;
                break block2;
            }
            string = "";
        }
        return string;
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

