/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.GhostAnarchyMode2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Options;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeModuleHelper {
    private static boolean a;
    private static final long b;
    private static final Map e;

    public static void a(Object[] objectArray) {
        a = true;
    }

    public static void b(Object[] objectArray) {
        a = false;
    }

    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Enum enum_ = (Enum)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        long l2 = (l = b ^ l) ^ 0x41A993203442L;
        
        if (a) {
            return true;
        }
    
        
        if (ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-9211176956547517126L, (long)l) == false) {
            return true;
        }
    
        String string = ((Enum)((Object)ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-9138915272500248294L, (long)l))).name();
        
        if (enum_.name().equals(string)) {
            return true;
        }
    
        
        if (bl) {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Client mode is locked to (highlight)" + string + "(default). Use (highlight).unlock(default) before changing mode.";
            objectArray2[1] = "Mode Lock";
            objectArray2[0] = l2;
            ChatImpl.i(objectArray2);
        }
    
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Object object;
        block12: {
            CallSite callSite;
            long l;
            long l2;
            block10: {
                boolean bl;
                block11: {
                    bl = (Boolean)objectArray[0];
                    l2 = (Long)objectArray[1];
                    l = (l2 = b ^ l2) ^ 0x521F40EE0F42L;
                    callSite = ZkmStringPool.a("r", (long)-5011795434447128714L, (long)l2);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-4959799187790721478L, (long)l2);
                    if (callSite == false) break block10;
                
                    {
                        if (object != false) break block11;
                        return true;
                    }
                }
                object = bl;
            }
            
            if (callSite == false) return (boolean)object;
        
            {
                if (object == false) break block12;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Mode is locked to (highlight)" + ((Enum)((Object)ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-5031612271899100646L, (long)l2))).name() + "(default). Use (highlight).unlock(default) to turn the lock off.";
            objectArray2[1] = "Mode Lock";
            objectArray2[0] = l;
            ChatImpl.i(objectArray2);
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l;
        long l2;
        CompoundTag compoundTag;
        String string;
        block11: {
            Object object;
            block9: {
                block10: {
                    string = (String)objectArray[0];
                    compoundTag = (CompoundTag)objectArray[1];
                    long l3 = (Long)objectArray[2];
                    long l4 = l3 = b ^ l3;
                    l2 = l4 ^ 0x205B459E3354L;
                    l = l4 ^ 0x7FFF6C2A50A3L;
                    CallSite callSite = ZkmStringPool.a("r", (long)194697096799981495L, (long)l3);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)282167169901147899L, (long)l3);
                    if (callSite == false) break block9;
                
                    {
                        if (object == false) break block10;
                        if (compoundTag != null) break block11;
                    }
                }
                object = true;
            }
            return (boolean)object;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l;
        String string2 = ModeModuleHelper.b(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string2;
        objectArray3[1] = l2;
        objectArray3[0] = string;
        return ModeModuleHelper.f(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        long l;
        long l2;
        CompoundTag compoundTag;
        String string;
        block11: {
            Object object;
            block9: {
                block10: {
                    long l3 = (Long)objectArray[0];
                    string = (String)objectArray[1];
                    compoundTag = (CompoundTag)objectArray[2];
                    long l4 = l3 = b ^ l3;
                    l2 = l4 ^ 0x7C50F934AC10L;
                    l = l4 ^ 0x55752BBD5310L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7106669982550844617L, (long)l3);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-7156737126139778625L, (long)l3);
                    if (callSite != false) break block9;
                
                    {
                        if (object == false) break block10;
                        if (compoundTag != null) break block11;
                    }
                }
                object = true;
            }
            return (boolean)object;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = compoundTag;
        String string2 = ModeModuleHelper.a(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string2;
        objectArray3[1] = l2;
        objectArray3[0] = string;
        return ModeModuleHelper.f(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean e(Object[] objectArray) {
        Object object;
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        CompoundTag compoundTag = (CompoundTag)objectArray[3];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0x684F44FBA3DBL;
        long l4 = l2 ^ 0x430A9AA6C8EFL;
        int n = (int)(l4 >>> 32);
        long l5 = l4 << 32 >>> 32;
        CallSite callSite = ZkmStringPool.a("r", (long)-7878170884996918020L, (long)l);
        
        object = ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)-7825781021015955852L, (long)l);
        if (callSite != false) return (boolean)object;
    
        if (object == false || compoundTag == null || module != Options.x) {
            object = true;
            return (boolean)object;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l5;
        objectArray2[1] = n;
        objectArray2[0] = compoundTag;
        String string2 = ModeModuleHelper.c(objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = string2;
        objectArray3[1] = l3;
        objectArray3[0] = string;
        return ModeModuleHelper.f(objectArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean f(Object[] objectArray) {
        String string;
        long l;
        String string2;
        String string3;
        block12: {
            boolean bl;
            String string4;
            CallSite callSite;
            long l2;
            block10: {
                block11: {
                    string3 = (String)objectArray[0];
                    l2 = (Long)objectArray[1];
                    string2 = (String)objectArray[2];
                    l = (l2 = b ^ l2) ^ 0x61834C72D458L;
                    callSite = ZkmStringPool.a("r", (long)7019059061702683756L, (long)l2);
                    
                    string4 = string2;
                    if (callSite == false) break block10;
                
                    if (string4 != null) break block11;
                    return true;
                }
                string4 = ((Enum)((Object)ZkmStringPool.a("\u00fd", (Object)Options.x, (Object)new Object[0], (long)7004835542578356480L, (long)l2))).name();
            }
            string = string4;
            
            bl = string2.equalsIgnoreCase(string);
            if (callSite == false) return bl;
        
            if (!bl) break block12;
            return true;
        }
        String string5 = string;
        String string6 = string2;
        String string7 = string3;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = "Refused to load (highlight)" + string7 + "(default): it selects mode (highlight)" + string6 + "(default), but mode is locked to (highlight)" + string5 + "(default). Use (highlight).unlock(default) first.";
        objectArray2[1] = "Mode Lock";
        objectArray2[0] = l;
        ChatImpl.i(objectArray2);
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        boolean bl;
        long l;
        int n;
        long l2;
        long l3;
        CompoundTag compoundTag;
        block14: {
            block15: {
                CallSite callSite;
                block12: {
                    block13: {
                        compoundTag = (CompoundTag)objectArray[0];
                        l3 = (Long)objectArray[1];
                        long l4 = l3 = b ^ l3;
                        l2 = l4 ^ 0x39AB1E447058L;
                        long l5 = l4 ^ 0x5027CD75CC78L;
                        long l6 = l4 ^ 0x24C63A9CC4BBL;
                        n = (int)(l6 >>> 32);
                        l = l6 << 32 >>> 32;
                        callSite = ZkmStringPool.a("r", (long)-6989733274816538456L, (long)l3);
                        
                        bl = compoundTag.getCompound("v2.profile").isPresent();
                        if (callSite != false) break block12;
                    
                        {
                            if (!bl) break block13;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = compoundTag.getCompoundOrEmpty("v2.profile");
                        objectArray2[0] = l5;
                        return ModeModuleHelper.b(objectArray2);
                    }
                    bl = compoundTag.getCompound("v2.modules").isPresent();
                }
                
                if (callSite != false) break block14;
                if (!bl) break block15;
            
                CompoundTag compoundTag2 = compoundTag.getCompoundOrEmpty("v2.modules");
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = l;
                objectArray3[1] = n;
                objectArray3[0] = compoundTag2.getCompoundOrEmpty(Options.x.c);
                return ModeModuleHelper.c(objectArray3);
            }
            
            bl = compoundTag.contains(Options.x.c);
        
        }
        
        if (bl) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = compoundTag.getCompoundOrEmpty(Options.x.c);
            objectArray4[0] = l2;
            return ModeModuleHelper.e(objectArray4);
        }
    
        Object[] objectArray5 = new Object[3];
        objectArray5[2] = l;
        objectArray5[1] = n;
        objectArray5[0] = compoundTag;
        return ModeModuleHelper.c(objectArray5);
    }

    private static String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x31C77839D1C2L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag.getCompoundOrEmpty(Options.x.c);
        objectArray2[0] = l2;
        return ModeModuleHelper.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String c(Object[] objectArray) {
        boolean bl;
        long l;
        long l2;
        long l3;
        CompoundTag compoundTag;
        block10: {
            block11: {
                compoundTag = (CompoundTag)objectArray[0];
                int n = (Integer)objectArray[1];
                long l4 = (Long)objectArray[2];
                long l5 = l3 = ((long)n << 32 | l4 << 32 >>> 32) ^ b;
                l2 = l5 ^ 0x45268FD0D901L;
                l = l5 ^ 0x3BCB1290E46CL;
                long l6 = l5 ^ 0x26A63648508FL;
                int n2 = (int)(l6 >>> 32);
                long l7 = l6 << 32 >>> 32;
                CallSite callSite = ZkmStringPool.a("r", (long)746645648569993048L, (long)l3);
                
                bl = compoundTag.getCompound("v2.data").isPresent();
                if (callSite == false) break block10;
            
                {
                    if (!bl) break block11;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l7;
                objectArray2[1] = n2;
                objectArray2[0] = compoundTag.getCompoundOrEmpty("v2.data");
                return ModeModuleHelper.c(objectArray2);
            }
            
            bl = compoundTag.getCompound("main").isPresent();
        
        }
        
        if (bl) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = compoundTag.getCompoundOrEmpty("main");
            objectArray3[0] = l2;
            return ModeModuleHelper.d(objectArray3);
        }
    
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = compoundTag;
        objectArray4[0] = l;
        return ModeModuleHelper.e(objectArray4);
    }

    private static String d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x3BE7346C39F0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag.getCompoundOrEmpty("settings");
        return ModeModuleHelper.f(objectArray2);
    }

    private static String e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l2 = (l = b ^ l) ^ 0x450AA92C049DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = compoundTag;
        return ModeModuleHelper.f(objectArray2);
    }

    private static String f(Object[] objectArray) {
        long l;
        CompoundTag compoundTag;
        block6: {
            String string;
            block5: {
                compoundTag = (CompoundTag)objectArray[0];
                l = (Long)objectArray[1];
                l = b ^ l;
                String string2 = compoundTag.getCompoundOrEmpty("Mode").getString("Value").orElse(null);
                CallSite callSite = ZkmStringPool.a("r", (long)-1536325043348838487L, (long)l);
                
                string = string2;
                if (callSite == false) break block5;
                if (string == null) break block6;
            
                string = string2;
            }
            return string;
        }
        
        if (compoundTag.getCompoundOrEmpty("GhostMode").getBooleanOr("Value", false)) {
            return GhostAnarchyMode2.Ghost.name();
        }
    
        return null;
    }

    static {
        b = 42495317135503L;
        e = new HashMap(13);
        a = false;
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

