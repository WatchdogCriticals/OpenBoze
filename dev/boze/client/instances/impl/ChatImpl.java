/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.chat.GuiMessageTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.Style
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.instances.impl;

import dev.boze.api.internal.interfaces.IChat;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.mixininterfaces.IChatHud;
import dev.boze.client.systems.modules.client.Chat;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import org.jetbrains.annotations.Nullable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChatImpl
implements MinecraftAccessor,
IChat {
    private static Component a;
    public static GuiMessageTag b;
    private static final long d;
    private static final Map g;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            l = d ^ l;
            a = ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/sJ.a>", (long)5353747482426350369L, (long)l), (Object)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)0, (long)5393446774545435619L, (long)l), (long)5385704425536875696L, (long)l);
            b = new GuiMessageTag(0, null, (Component)ZkmStringPool.a("r", (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/sJ.a>", (long)5353747482426350369L, (long)l), "<UNRESOLVED_ZKM_STRING:dev/boze/client/sJ.a>");
            CallSite callSite = ZkmStringPool.a("r", (long)5214302048521113425L, (long)l);
            
            if (ZkmStringPool.a("r", (long)5377697893442228521L, (long)l) == false) break block5;
        
            {
                ZkmStringPool.a("r", (callSite == false ? 1 : 0) != 0, (long)5412283166629546560L, (long)l);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        boolean bl;
        long l;
        String string;
        block12: {
            boolean bl2;
            string = (String)objectArray[0];
            l = (Long)objectArray[1];
            l = d ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-3555447112518124361L, (long)l);
            
            bl2 = ChatImpl.l.isSameThread();
        
            {
                if (bl2) break block12;
            }
            String string2 = string;
            ChatImpl.l.execute(() -> {
                long l = d ^ 0x7E8D988344B6L;
                long l2 = l ^ 0x36E565C789F0L;
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = string2;
                ChatImpl.b(objectArray);
            });
            return;
        }
        
        ChatImpl.l.gui.hud.getChat().addRecentChat(string);
        bl = string.startsWith("/");
    
        
        if (bl) {
            ChatImpl.l.player.connection.sendCommand(string.substring(1));
            return;
        }
    
        ChatImpl.l.player.connection.sendChat(string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(Object[] objectArray) {
        int n;
        int n2;
        CallSite callSite;
        String string;
        long l;
        block14: {
            block15: {
                String string2;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        string = (String)objectArray[1];
                        l = d ^ l;
                        callSite = ZkmStringPool.a("r", (long)-8817497681331914818L, (long)l);
                        
                        string2 = string;
                        if (callSite != false) break block12;
                    
                        if (string2 != null) break block13;
                        return false;
                    }
                    string2 = string;
                }
                
                n2 = string2.startsWith("/");
                if (callSite != false) break block14;
                if (n2 == 0) break block15;
            
                n2 = 32500;
                break block14;
            }
            n2 = 256;
        }
        int n3 = n2;
        
        n = string.length();
        if (callSite != false) return n != 0;
    
        if (n > n3) return 0 != 0;
        return 1 != 0;
    }

    public static void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = (Object[])objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = (l = d ^ l) ^ 0x32E6FEEED92FL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l2;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.GRAY;
        ChatImpl.k(objectArray3);
    }

    public static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x7CB8E0BCDDD5L;
        long l4 = l2 ^ 0x252598929A34L;
        long l5 = l2 ^ 0x5E154B5089E2L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l4;
        objectArray4[0] = 255;
        ChatImpl.a(0, string, (Style)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray3).g(objectArray4), (long)7315318674727625919L, (long)l), ChatFormatting.GRAY, string2, objectArray2, l5);
    }

    public static void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        String string = (String)objectArray[2];
        String string2 = (String)objectArray[3];
        Object[] objectArray2 = (Object[])objectArray[4];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x121A1911538FL;
        long l4 = l2 ^ 0x4B87613F146EL;
        long l5 = l2 ^ 0x30B7B2FD07B8L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l4;
        objectArray4[0] = 255;
        ChatImpl.a(n, string, (Style)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray3).g(objectArray4), (long)-1450346884298806555L, (long)l), ChatFormatting.GRAY, string2, objectArray2, l5);
    }

    public static void f(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Object[] objectArray2 = (Object[])objectArray[2];
        long l2 = (l = d ^ l) ^ 0x4C73E214B42FL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l2;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.YELLOW;
        ChatImpl.k(objectArray3);
    }

    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x41BD84AD73AFL;
        long l4 = l2 ^ 0x1820FC83344EL;
        long l5 = l2 ^ 0x63102F412798L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l4;
        objectArray4[0] = 255;
        ChatImpl.a(0, string, (Style)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray3).g(objectArray4), (long)-3747269119507281211L, (long)l), ChatFormatting.YELLOW, string2, objectArray2, l5);
    }

    public static void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Object[] objectArray2 = (Object[])objectArray[2];
        long l2 = (l = d ^ l) ^ 0x448D9B052CBCL;
        Object[] objectArray3 = new Object[4];
        objectArray3[3] = objectArray2;
        objectArray3[2] = l2;
        objectArray3[1] = string;
        objectArray3[0] = ChatFormatting.RED;
        ChatImpl.k(objectArray3);
    }

    public static void i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        String string2 = (String)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x1A31C9528A24L;
        long l4 = l2 ^ 0x43ACB17CCDC5L;
        long l5 = l2 ^ 0x389C62BEDE13L;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l4;
        objectArray4[0] = 255;
        ChatImpl.a(0, string, (Style)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray3).g(objectArray4), (long)3635633168532747086L, (long)l), ChatFormatting.RED, string2, objectArray2, l5);
    }

    public static void j(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Component component = (Component)objectArray[2];
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x641C55633A43L;
        long l4 = l2 ^ 0x3D812D4D7DA2L;
        long l5 = l2 ^ 0x2941D5338F26L;
        int n = (int)(l5 >>> 56);
        int n2 = (int)(l5 << 8 >>> 32);
        int n3 = (int)(l5 << 40 >>> 40);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l4;
        objectArray3[0] = 255;
        ChatImpl.a(0, string, (byte)n, (Style)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray2).g(objectArray3), (long)-9073870104483855575L, (long)l), n2, n3, component);
    }

    public static void k(Object[] objectArray) {
        ChatFormatting chatFormatting = (ChatFormatting)objectArray[0];
        String string = (String)objectArray[1];
        long l = (Long)objectArray[2];
        Object[] objectArray2 = (Object[])objectArray[3];
        long l2 = (l = d ^ l) ^ 0x2DBA09E5D367L;
        ChatImpl.a(0, null, null, chatFormatting, string, objectArray2, l2);
    }

    public static void a(int n, @Nullable String string, @Nullable Style style, ChatFormatting chatFormatting, String string2, Object[] objectArray, long l) {
        long l2 = l = d ^ l;
        long l3 = l2 ^ 0x3AEF754B98ACL;
        long l4 = l2 ^ 0x6A7338403AC9L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l3;
        objectArray2[2] = objectArray;
        objectArray2[1] = chatFormatting;
        objectArray2[0] = string2;
        ChatImpl.a(n, string, l4, style, ChatImpl.a(objectArray2), chatFormatting);
    }

    public static void a(int n, @Nullable String string, @Nullable long l, @Nullable Style style, String string2, ChatFormatting chatFormatting) {
        long l2 = (l = d ^ l) ^ 0x58313FCDB9BL;
        int n2 = (int)(l2 >>> 56);
        int n3 = (int)(l2 << 8 >>> 32);
        int n4 = (int)(l2 << 40 >>> 40);
        CallSite callSite = ZkmStringPool.a("r", (Object)string2, (long)-3009807211467602090L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-2894750175750286608L, (long)l), (Object)chatFormatting, (long)-2892533793480583047L, (long)l), (long)-2969405895707627321L, (long)l);
        ChatImpl.a(n, string, (byte)n2, style, n3, n4, (Component)callSite);
    }

    public static void a(int n, @Nullable String string, @Nullable byte by, @Nullable Style style, int n2, int n3, Component component) {
        long l = ((long)by << 56 | (long)n2 << 32 >>> 8 | (long)n3 << 40 >>> 40) ^ d;
        long l2 = l ^ 0x3F1862DED660L;
        
        if (!ChatImpl.l.isSameThread()) {
            Component component2 = component;
            Style style2 = style;
            String string2 = string;
            int n4 = n;
            ChatImpl.l.execute(() -> {
                long l = d ^ 0x58A5F29794E8L;
                long l2 = l ^ 0x52E1C98A189AL;
                int n2 = (int)(l2 >>> 56);
                int n3 = (int)(l2 << 8 >>> 32);
                int n4 = (int)(l2 << 40 >>> 40);
                ChatImpl.a(n4, string2, (byte)n2, style2, n3, n4, component2);
            });
            return;
        }
    
        
        if (ChatImpl.l.level == null) {
            return;
        }
    
        CallSite callSite = ZkmStringPool.a("r", (Object)"", (long)-8602869197368010255L, (long)l);
        
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.a(new Object[0]), (long)-8457486799045117714L, (long)l);
        if (string != null) {
            Object[] objectArray = new Object[3];
            objectArray[2] = style;
            objectArray[1] = l2;
            objectArray[0] = string;
            ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.c(objectArray), (long)-8457486799045117714L, (long)l);
        }
    
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)component, (long)-8457486799045117714L, (long)l);
        ((IChatHud)ChatImpl.l.gui.hud.getChat()).boze$addMessage((Component)callSite, n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(long l, @Nullable int n, @Nullable String string, @Nullable Style style, String string2) {
        block15: {
            CallSite callSite;
            CallSite callSite2;
            block16: {
                Minecraft minecraft;
                CallSite callSite3;
                long l2;
                long l3;
                block13: {
                    block14: {
                        long l4 = l = d ^ l;
                        l3 = l4 ^ 0x171F7B5A25EDL;
                        l2 = l4 ^ 0x66C9E993084FL;
                        callSite3 = ZkmStringPool.a("r", (long)-131182413918893006L, (long)l);
                        
                        minecraft = ChatImpl.l;
                        if (callSite3 != false) break block13;
                    
                        {
                            if (minecraft.isSameThread()) break block14;
                        }
                        String string3 = string2;
                        Style style2 = style;
                        String string4 = string;
                        int n2 = n;
                        ChatImpl.l.execute(() -> {
                            long l = d ^ 0x4A4359121885L;
                            long l2 = l ^ 0x73D1D56BE546L;
                            ChatImpl.a(l2, n2, string4, style2, string3);
                        });
                        return;
                    }
                    minecraft = ChatImpl.l;
                }
                
                if (minecraft.level == null) {
                    return;
                }
            
                Object[] objectArray = new Object[4];
                objectArray[3] = l2;
                objectArray[2] = new Object[0];
                objectArray[1] = ChatFormatting.GRAY;
                objectArray[0] = string2;
                callSite2 = ZkmStringPool.a("r", (Object)ChatImpl.a(objectArray), (long)-491653370833098688L, (long)l);
                callSite = ZkmStringPool.a("r", (Object)"", (long)-491653370833098688L, (long)l);
                
                ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.a(new Object[0]), (long)-355279392647657121L, (long)l);
                if (callSite3 != false) break block15;
            
                {
                    if (string == null) break block16;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = style;
                objectArray2[1] = string;
                objectArray2[0] = l3;
                ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.a(objectArray2), (long)-355279392647657121L, (long)l);
            }
            ZkmStringPool.a("\u00fd", (Object)callSite, (Object)callSite2, (long)-355279392647657121L, (long)l);
            ((IChatHud)ChatImpl.l.gui.hud.getChat()).boze$addMessage((Component)callSite, n);
        }
    }

    private static MutableComponent a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        Style style = (Style)objectArray[2];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("r", (Object)"", (long)6484098260231391377L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite, (long)6346954268224068919L, (long)l), (Object)ChatFormatting.GRAY, (long)6349097586993158078L, (long)l), (long)6416974541648035584L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("r", (Object)string, (long)6484098260231391377L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite2, (Object)style, (long)6416974541648035584L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)callSite2, (long)6611466325538957710L, (long)l);
        return callSite;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(int n, String string, int n2, @Nullable String string2, ChatFormatting chatFormatting, long l, String string3, Object[] objectArray) {
        block12: {
            CallSite callSite;
            CallSite callSite2;
            block13: {
                Minecraft minecraft;
                CallSite callSite3;
                long l2;
                long l3;
                long l4;
                long l5;
                long l6;
                block10: {
                    block11: {
                        long l7 = l = d ^ l;
                        l6 = l7 ^ 0x3DF13143713DL;
                        l5 = l7 ^ 0x5C72D3B2389AL;
                        l4 = l7 ^ 0x6FC84AE1EFAFL;
                        l3 = l7 ^ 0x5EFAB9C7F7BL;
                        l2 = l7 ^ 0x57F60D6ADEA3L;
                        callSite3 = ZkmStringPool.a("r", (long)-8692042444528257728L, (long)l);
                        
                        minecraft = ChatImpl.l;
                        if (callSite3 != false) break block10;
                    
                        {
                            if (minecraft.isSameThread()) break block11;
                        }
                        Object[] objectArray2 = objectArray;
                        String string4 = string3;
                        ChatFormatting chatFormatting2 = chatFormatting;
                        String string5 = string2;
                        int n3 = n2;
                        String string6 = string;
                        int n4 = n;
                        ChatImpl.l.execute(() -> {
                            long l = d ^ 0x7B869F0F7CAEL;
                            long l2 = l ^ 0x192CCBA6F81FL;
                            ChatImpl.a(n4, string6, n3, string5, chatFormatting2, l2, string4, objectArray2);
                        });
                        return;
                    }
                    minecraft = ChatImpl.l;
                }
                
                if (minecraft.level == null) {
                    return;
                }
            
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l6;
                objectArray3[2] = objectArray;
                objectArray3[1] = chatFormatting;
                objectArray3[0] = string3;
                callSite2 = ZkmStringPool.a("r", (Object)ChatImpl.a(objectArray3), (long)-9196613334339759822L, (long)l);
                ZkmStringPool.a("\u00fd", (Object)callSite2, (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite2, (long)-9099561937544821612L, (long)l), (Object)chatFormatting, (long)-9097355380012839395L, (long)l), (long)-9174226348368255325L, (long)l);
                callSite = ZkmStringPool.a("r", (Object)"", (long)-9196613334339759822L, (long)l);
                
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = n2;
                objectArray4[1] = l4;
                objectArray4[0] = string;
                ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.b(objectArray4), (long)-9051231952863481811L, (long)l);
                if (callSite3 != false) break block12;
                if (string2 == null) break block13;
            
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l5;
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l3;
                objectArray6[0] = 255;
                CallSite callSite4 = ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)ISO88591CryptoHelper3.j.b.a(objectArray5).g(objectArray6), (long)-9166484019760266768L, (long)l);
                Object[] objectArray7 = new Object[3];
                objectArray7[2] = callSite4;
                objectArray7[1] = l2;
                objectArray7[0] = string2;
                ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ChatImpl.c(objectArray7), (long)-9051231952863481811L, (long)l);
            }
            ZkmStringPool.a("\u00fd", (Object)callSite, (Object)callSite2, (long)-9051231952863481811L, (long)l);
            ((IChatHud)ChatImpl.l.gui.hud.getChat()).boze$addMessage((Component)callSite, n);
        }
    }

    private static MutableComponent b(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        l = d ^ l;
        return ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("r", (Object)("[" + string + "] "), (long)-1527838560341083231L, (long)l), (Object)ZkmStringPool.a("\u00fd", (Object)Style.EMPTY, (int)n, (long)-1560201155096450205L, (long)l), (long)-1567939078059701200L, (long)l);
    }

    private static MutableComponent c(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        Style style = (Style)objectArray[2];
        l = d ^ l;
        CallSite callSite = ZkmStringPool.a("r", (Object)"", (long)-2612018708466201939L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)ZkmStringPool.a("\u00fd", (Object)ZkmStringPool.a("\u00fd", (Object)callSite, (long)-2726662847545893109L, (long)l), (Object)ChatFormatting.GRAY, (long)-2729008422767503998L, (long)l), (long)-2652136904471380676L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)"[", (long)-2711877938266118260L, (long)l);
        CallSite callSite2 = ZkmStringPool.a("r", (Object)string, (long)-2612018708466201939L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite2, (Object)style, (long)-2652136904471380676L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)callSite2, (long)-2739105249438176334L, (long)l);
        ZkmStringPool.a("\u00fd", (Object)callSite, (Object)"] ", (long)-2711877938266118260L, (long)l);
        return callSite;
    }

    private static Component a(Object[] objectArray) {
        return a;
    }

    private static String a(Object[] objectArray) {
        String string;
        ChatFormatting chatFormatting;
        block4: {
            String string2 = (String)objectArray[0];
            chatFormatting = (ChatFormatting)objectArray[1];
            Object[] objectArray2 = (Object[])objectArray[2];
            long l = (Long)objectArray[3];
            l = d ^ l;
            string = string2;
            try {
                if (objectArray2 == null || objectArray2.length <= 0) break block4;
            }
            catch (Exception exception) {
                throw ZkmStringPool.a("r", (Object)exception, (long)8546041430281035375L, (long)l);
            }
            try {
                string = String.format(string2, objectArray2);
            }
            catch (Exception exception) {
                string = string2;
            }
        }
        string = string.replaceAll("\\(default\\)", chatFormatting.toString());
        string = string.replaceAll("\\(highlight\\)", ChatFormatting.WHITE.toString());
        string = string.replaceAll("\\(underline\\)", ChatFormatting.UNDERLINE.toString());
        string = string.replaceAll("\\(green\\)", ChatFormatting.GREEN.toString());
        string = string.replaceAll("\\(red\\)", ChatFormatting.RED.toString());
        return string;
    }

    @Override
    public void sendMsg(String string, String string2) {
        long l = d ^ 0x3090E43EA0FDL;
        long l2 = l ^ 0x72F08399C103L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l2;
        ChatImpl.d(objectArray);
    }

    @Override
    public void sendWarning(String string, String string2) {
        long l = d ^ 0x635B77119461L;
        long l2 = l ^ 0x1C3E74A75BE5L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l2;
        ChatImpl.g(objectArray);
    }

    @Override
    public void sendError(String string, String string2) {
        long l = d ^ 0x5E4C74860097L;
        long l2 = l ^ 0x7AA53ACF3698L;
        Object[] objectArray = new Object[4];
        objectArray[3] = new Object[0];
        objectArray[2] = string2;
        objectArray[1] = string;
        objectArray[0] = l2;
        ChatImpl.i(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendMsg(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n2;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l2 = d ^ 0x6303A6D1AB6AL;
                    l = l2 ^ 0x1A9F2782FDBL;
                    CallSite callSite = ZkmStringPool.a("r", (long)3294613037950492583L, (long)l2);
                    
                    n2 = 0;
                    string4 = string;
                    clientColor2 = clientColor;
                    if (callSite != false) break block5;
                
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatImpl.a(n2, string4, n, string2, ChatFormatting.GRAY, l, string3, new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendWarning(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n2;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l2 = d ^ 0x22A12E9A1F6FL;
                    l = l2 ^ 0x400B7A339BDEL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7156903971302368352L, (long)l2);
                    
                    n2 = 0;
                    string4 = string;
                    clientColor2 = clientColor;
                    if (callSite == false) break block5;
                
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatImpl.a(n2, string4, n, string2, ChatFormatting.YELLOW, l, string3, new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void sendError(String string, ClientColor clientColor, String string2, String string3) {
        int n;
        String string4;
        int n2;
        long l;
        block7: {
            ClientColor clientColor2;
            block5: {
                block6: {
                    long l2 = d ^ 0x68A81807F721L;
                    l = l2 ^ 0xA024CAE7390L;
                    CallSite callSite = ZkmStringPool.a("r", (long)8211147001681576940L, (long)l2);
                    
                    n2 = 0;
                    string4 = string;
                    clientColor2 = clientColor;
                    if (callSite != false) break block5;
                
                    {
                        if (clientColor2 != null) break block6;
                    }
                    n = -7046189;
                    break block7;
                }
                clientColor2 = clientColor;
            }
            n = clientColor2.getPacked();
        }
        ChatImpl.a(n2, string4, n, string2, ChatFormatting.RED, l, string3, new Object[0]);
    }

    @Override
    public String getCommandPrefix() {
        return Chat.x.y.b(new Object[0]);
    }

    public static void l(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = d ^ l) ^ 0x4019C9F50E8EL;
        long l3 = l2 >>> 16;
        int n = (int)(l2 << 48 >>> 48);
        ChatImpl.a(l3, null, list, (short)n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(@Nullable long l, @Nullable String string, List list, short s) {
        String string2;
        long l2;
        block42: {
            String string3;
            long l3;
            long l4 = l3 = (l << 16 | (long)s << 48 >>> 48) ^ d;
            l2 = l4 ^ 0x5DF0098F406BL;
            long l5 = l4 ^ 0x6578898246FDL;
            int n = 40;
            StringBuilder stringBuilder = new StringBuilder();
            CallSite callSite = ZkmStringPool.a("r", (long)-6574810737694235700L, (long)l3);
            int n2 = 0;
            for (String string4 : list) {
                int n3;
                block44: {
                    block41: {
                        block40: {
                            block38: {
                                block43: {
                                    String string5;
                                    block39: {
                                        String string6;
                                        int n4;
                                        int n5;
                                        int n6;
                                        
                                        
                                        n6 = n2;
                                    
                                    
                                        {
                                            n5 = n6 > 0 ? string4.length() + 2 : string4.length();
                                        }
                                        
                                        n4 = n2;
                                    
                                        {
                                            if (n4 <= 0 || n2 + n5 <= n) break block38;
                                        }
                                        string5 = " - " + String.valueOf(stringBuilder);
                                        
                                        string6 = string;
                                    
                                        {
                                            if (string6 == null) break block39;
                                        }
                                        Object[] objectArray = new Object[4];
                                        objectArray[3] = new Object[0];
                                        objectArray[2] = string5;
                                        objectArray[1] = string;
                                        objectArray[0] = l5;
                                        ChatImpl.d(objectArray);
                                        break block43;
                                    }
                                    Object[] objectArray = new Object[3];
                                    objectArray[2] = l2;
                                    objectArray[1] = new Object[0];
                                    objectArray[0] = string5;
                                    ChatImpl.c(objectArray);
                                }
                                stringBuilder = new StringBuilder();
                                n2 = 0;
                            }
                            
                            
                            if (n2 <= 0) break block40;
                        
                            stringBuilder.append("(default), ");
                        
                        }
                        stringBuilder.append("(highlight)").append(string4);
                        
                        if (n2 <= 0) break block41;
                    
                        n3 = 2;
                        break block44;
                    }
                    n3 = 0;
                }
                n2 += n3 + string4.length();
            }
            if (n2 <= 0) return;
            string2 = " - " + String.valueOf(stringBuilder);
            
            string3 = string;
        
            {
                if (string3 == null) break block42;
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[0];
            objectArray[2] = string2;
            objectArray[1] = string;
            objectArray[0] = l5;
            ChatImpl.d(objectArray);
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = new Object[0];
        objectArray[0] = string2;
        ChatImpl.c(objectArray);
    }

    static {
        d = 133870847952188L;
        long l = d ^ 0x3518DA43E10L;
        g = new HashMap(13);
        ZkmStringPool.a("r", (boolean)true, (long)-4714680596591788082L, (long)l);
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

