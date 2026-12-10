/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 */
package dev.boze.client.utils;

import dev.boze.api.internal.Instances;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.instances.impl.AutoCrystalImpl;
import dev.boze.client.instances.impl.AutoMineImpl;
import dev.boze.client.instances.impl.BillboardImpl;
import dev.boze.client.instances.impl.CapesImpl;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.instances.impl.ColorsImpl;
import dev.boze.client.instances.impl.EntitiesImpl;
import dev.boze.client.instances.impl.FriendsImpl;
import dev.boze.client.instances.impl.HudRenderImpl;
import dev.boze.client.instances.impl.InputImpl;
import dev.boze.client.instances.impl.InteractionImpl;
import dev.boze.client.instances.impl.InventoryImpl;
import dev.boze.client.instances.impl.JsonImpl;
import dev.boze.client.instances.impl.MathImpl;
import dev.boze.client.instances.impl.ModulesImpl;
import dev.boze.client.instances.impl.ProfilesImpl;
import dev.boze.client.instances.impl.RayCastingImpl;
import dev.boze.client.instances.impl.TextRenderImpl;
import dev.boze.client.instances.impl.WorldImpl;
import dev.boze.client.instances.impl.WorldRenderImpl;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class AutoMineModuleHelper {
    private static final long a = 41196313701782L;
    private static final Map d = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l2 = (l = a ^ l) ^ 0xA6E399F7FD3L;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l2;
            objectArray2[1] = new CapesImpl();
            objectArray2[0] = "capes";
            AutoMineModuleHelper.b(objectArray2);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l2;
            objectArray3[1] = new ChatImpl();
            objectArray3[0] = "chat";
            AutoMineModuleHelper.b(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l2;
            objectArray4[1] = new EntitiesImpl();
            objectArray4[0] = "entities";
            AutoMineModuleHelper.b(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l2;
            objectArray5[1] = new FriendsImpl();
            objectArray5[0] = "friends";
            AutoMineModuleHelper.b(objectArray5);
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l2;
            objectArray6[1] = new MathImpl();
            objectArray6[0] = "math";
            AutoMineModuleHelper.b(objectArray6);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l2;
            objectArray7[1] = new WorldImpl();
            objectArray7[0] = "world";
            AutoMineModuleHelper.b(objectArray7);
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l2;
            objectArray8[1] = new WorldRenderImpl();
            objectArray8[0] = "worldRender";
            AutoMineModuleHelper.b(objectArray8);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = l2;
            objectArray9[1] = new HudRenderImpl();
            objectArray9[0] = "hudRender";
            AutoMineModuleHelper.b(objectArray9);
            CallSite callSite = ZkmStringPool.a("r", (long)656967815004122248L, (long)l);
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = l2;
            objectArray10[1] = new TextRenderImpl();
            objectArray10[0] = "textRender";
            AutoMineModuleHelper.b(objectArray10);
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = l2;
            objectArray11[1] = new BillboardImpl();
            objectArray11[0] = "billboard";
            AutoMineModuleHelper.b(objectArray11);
            Object[] objectArray12 = new Object[3];
            objectArray12[2] = l2;
            objectArray12[1] = new InputImpl();
            objectArray12[0] = "input";
            AutoMineModuleHelper.b(objectArray12);
            Object[] objectArray13 = new Object[3];
            objectArray13[2] = l2;
            objectArray13[1] = new InteractionImpl();
            objectArray13[0] = "interaction";
            AutoMineModuleHelper.b(objectArray13);
            Object[] objectArray14 = new Object[3];
            objectArray14[2] = l2;
            objectArray14[1] = new InventoryImpl();
            objectArray14[0] = "inventory";
            AutoMineModuleHelper.b(objectArray14);
            Object[] objectArray15 = new Object[3];
            objectArray15[2] = l2;
            objectArray15[1] = new JsonImpl();
            objectArray15[0] = "json";
            AutoMineModuleHelper.b(objectArray15);
            Object[] objectArray16 = new Object[3];
            objectArray16[2] = l2;
            objectArray16[1] = ModulesImpl.a;
            objectArray16[0] = "modules";
            AutoMineModuleHelper.b(objectArray16);
            Object[] objectArray17 = new Object[3];
            objectArray17[2] = l2;
            objectArray17[1] = new RayCastingImpl();
            objectArray17[0] = "rayCasting";
            AutoMineModuleHelper.b(objectArray17);
            CallSite callSite2 = callSite;
            
            Object[] objectArray18 = new Object[3];
            objectArray18[2] = l2;
            objectArray18[1] = new AutoMineImpl();
            objectArray18[0] = "autoMine";
            AutoMineModuleHelper.b(objectArray18);
            Object[] objectArray19 = new Object[3];
            objectArray19[2] = l2;
            objectArray19[1] = new AutoCrystalImpl();
            objectArray19[0] = "autoCrystal";
            AutoMineModuleHelper.b(objectArray19);
            Object[] objectArray20 = new Object[3];
            objectArray20[2] = l2;
            objectArray20[1] = new ProfilesImpl();
            objectArray20[0] = "profiles";
            AutoMineModuleHelper.b(objectArray20);
            Object[] objectArray21 = new Object[3];
            objectArray21[2] = l2;
            objectArray21[1] = new ColorsImpl();
            objectArray21[0] = "colors";
            AutoMineModuleHelper.b(objectArray21);
            if (callSite2 != null) break block5;
        
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)698652138542977594L, (long)l) == false ? 1 : 0) != 0, (long)679377042796579820L, (long)l);
            }
        }
    }

    private static void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object object = objectArray[1];
        ((Long)objectArray[2]).longValue();
        try {
            Field field = Instances.class.getDeclaredField(string);
            field.setAccessible(true);
            field.set(null, object);
        }
        catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
            Bootstrap.a.error("Failed to initialize Boze instances, exiting");
            Minecraft.getInstance().exitWorldAndClose();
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

