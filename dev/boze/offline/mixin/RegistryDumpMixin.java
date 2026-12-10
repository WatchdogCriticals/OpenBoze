/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.offline.mixin;

import java.io.File;
import java.io.FileWriter;
import java.lang.invoke.CallSite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
public class RegistryDumpMixin {
    private static volatile boolean boze$dumped = false;

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void boze$dumpRegistry(CallbackInfo callbackInfo) {
        if (boze$dumped) {
            return;
        }
        try {
            Class<?> clazz = Class.forName("dev.boze.api.client.ModuleManager");
            Field field = clazz.getDeclaredField("b");
            field.setAccessible(true);
            Object object = field.get(null);
            if (!(object instanceof Object[])) {
                return;
            }
            Object[] objectArray = (Object[])object;
            if (objectArray.length == 0) {
                return;
            }
            boze$dumped = true;
            ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
            for (Object object2 : objectArray) {
                if (object2 == null) continue;
                String string = RegistryDumpMixin.boze$name(object2);
                arrayList.add((CallSite)((Object)(string + "\t" + object2.getClass().getName())));
            }
            File file = new File(Minecraft.getInstance().gameDirectory, "module-map.tsv");
            try (FileWriter fileWriter = new FileWriter(file);){
                for (String string : arrayList) {
                    fileWriter.write(string);
                    fileWriter.write(10);
                }
            }
            System.out.println("[boze-offline] dumped " + arrayList.size() + " module names -> " + String.valueOf(file));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static String boze$name(Object object) {
        try {
            Field field = object.getClass().getField("c");
            Object object2 = field.get(object);
            if (object2 instanceof String) {
                return (String)object2;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "?";
    }
}

