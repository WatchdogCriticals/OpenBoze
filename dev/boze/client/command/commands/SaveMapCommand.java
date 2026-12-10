/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.server.IntegratedServer
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MapItem
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.material.MapColor
 *  net.minecraft.world.level.saveddata.maps.MapId
 *  net.minecraft.world.level.saveddata.maps.MapItemSavedData
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.WinFileHelper;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SaveMapCommand
extends ClientComponent4 {
    private static final long f = 1164538111472L;
    private static final Map i = new HashMap(13);

    public SaveMapCommand() {
        super("savemap", "SaveMap", "Save the map you're holding to boze/maps", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = f ^ 0x6E0394753A5EL;
            long l2 = l ^ 0x39F04303229AL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            this.g(objectArray);
            return 1;
        });
        literalArgumentBuilder.then(SaveMapCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fj.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = f ^ 0x2867B9D8EF78L;
            long l3 = l2 ^ 0x77CA714E5871L;
            long l4 = l2 ^ 0x5068753FC7A1L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            File file = SaveMapCommand.a(objectArray);
            file.mkdirs();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = file;
            objectArray2[0] = l4;
            WinFileHelper.a(objectArray2);
            return 1;
        }));
    }

    /*
     * Unable to fully structure code
     */
    private void g(Object[] var1_1) {
        block39: {
            block41: {
                block38: {
                    block37: {
                        block36: {
                            block35: {
                                block32: {
                                    block34: {
                                        block33: {
                                            var2_2 = (Long)var1_1[0];
                                            v0 = var2_2 = SaveMapCommand.f ^ var2_2;
                                            var4_3 = v0 ^ 10244503751229L;
                                            var6_4 = v0 ^ 111328579662861L;
                                            var8_5 = v0 ^ 53596693990458L;
                                            var10_6 = v0 ^ 56887110786016L;
                                            var12_7 = ZkmStringPool.a("r", (long)2072859150470556333L, (long)var2_2);
                                            if (var12_7 == false) break block32;
                                            {
                                                catch (Exception v1) {
                                                    throw ZkmStringPool.a("r", (Object)v1, (long)2162200192460467614L, (long)var2_2);
                                                }
                                            }
                                            if (SaveMapCommand.l.player != null) {
                                                break block33;
                                            }
                                            ** GOTO lbl30
                                        }
                                        v2 = SaveMapCommand.l;
                                        break block34;
                                        catch (Exception v3) {
                                            throw ZkmStringPool.a("r", (Object)v3, (long)2162200192460467614L, (long)var2_2);
                                        }
                                    }
                                    try {
                                        block42: {
                                            if (v2.level != null) break block35;
                                            break block42;
                                            catch (Exception v4) {
                                                throw ZkmStringPool.a("r", (Object)v4, (long)2162200192460467614L, (long)var2_2);
                                            }
                                        }
                                        v5 = new Object[3];
                                        v5[2] = var8_5;
                                        v5[1] = new Object[0];
                                        v5[0] = "You're not in a world";
                                        this.f(v5);
                                    }
                                    catch (Exception v6) {
                                        throw ZkmStringPool.a("r", (Object)v6, (long)2162200192460467614L, (long)var2_2);
                                    }
                                }
                                return;
                            }
                            var13_8 = SaveMapCommand.l.player.getItemInHand(InteractionHand.MAIN_HAND);
                            try {
                                if (var13_8.getItem() == Items.FILLED_MAP) break block36;
                            }
                            catch (Exception v7) {
                                throw ZkmStringPool.a("r", (Object)v7, (long)2162200192460467614L, (long)var2_2);
                            }
                            var13_8 = SaveMapCommand.l.player.getItemInHand(InteractionHand.OFF_HAND);
                        }
                        try {
                            v8 = var13_8.getItem();
                            v9 = Items.FILLED_MAP;
                        }
                        catch (Exception v10) {
                            throw ZkmStringPool.a("r", (Object)v10, (long)2162200192460467614L, (long)var2_2);
                        }
                        try {
                            if (v8 != v9) {
                                v11 = new Object[3];
                                v11[2] = var8_5;
                                v11[1] = new Object[0];
                                v11[0] = "Hold a filled map in either hand";
                                this.f(v11);
                                return;
                            }
                        }
                        catch (Exception v12) {
                            throw ZkmStringPool.a("r", (Object)v12, (long)2162200192460467614L, (long)var2_2);
                        }
                        var14_9 = (MapId)var13_8.get(DataComponents.MAP_ID);
                        v13 = var14_9;
                        {
                            catch (Exception v14) {
                                throw ZkmStringPool.a("r", (Object)v14, (long)2162200192460467614L, (long)var2_2);
                            }
                        }
                        try {
                            if (v13 != null) break block37;
                            v15 = new Object[3];
                            v15[2] = var8_5;
                            v15[1] = new Object[0];
                            v15[0] = "That map has no id";
                            this.f(v15);
                            return;
                        }
                        catch (Exception v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)2162200192460467614L, (long)var2_2);
                        }
                    }
                    var15_10 = MapItem.getSavedData((MapId)var14_9, (Level)SaveMapCommand.l.level);
                    try {
                        if (var15_10 != null) break block38;
                        v17 = new Object[3];
                        v17[2] = var8_5;
                        v17[1] = new Object[0];
                        v17[0] = "No map data received yet, try again in a moment";
                        this.f(v17);
                    }
                    catch (Exception v18) {
                        throw ZkmStringPool.a("r", (Object)v18, (long)2162200192460467614L, (long)var2_2);
                    }
                    return;
                }
                v19 = new Object[1];
                v19[0] = var4_3;
                var16_11 = SaveMapCommand.a(v19);
                v20 = var16_11;
                {
                    catch (Exception v21) {
                        throw ZkmStringPool.a("r", (Object)v21, (long)2162200192460467614L, (long)var2_2);
                    }
                }
                if (v20.exists()) break block39;
                v22 = var16_11;
                break block41;
                catch (Exception v23) {
                    throw ZkmStringPool.a("r", (Object)v23, (long)2162200192460467614L, (long)var2_2);
                }
            }
            try {
                block43: {
                    if (v22.mkdirs()) break block39;
                    break block43;
                    catch (Exception v24) {
                        throw ZkmStringPool.a("r", (Object)v24, (long)2162200192460467614L, (long)var2_2);
                    }
                }
                v25 = new Object[3];
                v25[2] = var8_5;
                v25[1] = new Object[0];
                v25[0] = "Couldn't create " + var16_11.getAbsolutePath();
                this.f(v25);
                return;
            }
            catch (Exception v26) {
                throw ZkmStringPool.a("r", (Object)v26, (long)2162200192460467614L, (long)var2_2);
            }
        }
        var17_12 = new File(var16_11, var14_9.id() + ".png");
        try {
            v27 = new Object[2];
            v27[1] = var6_4;
            v27[0] = var15_10;
            ImageIO.write((RenderedImage)SaveMapCommand.a(v27), "png", var17_12);
        }
        catch (Exception var18_13) {
            v28 = new Object[3];
            v28[2] = var8_5;
            v28[1] = new Object[0];
            v28[0] = "Failed to save: " + var18_13.getMessage();
            this.f(v28);
            return;
        }
        v29 = new Object[3];
        v29[2] = var10_6;
        v29[1] = new Object[0];
        v29[0] = "Saved map " + var14_9.id() + " to " + var17_12.getAbsolutePath();
        this.d(v29);
    }

    private static BufferedImage a(Object[] objectArray) {
        MapItemSavedData mapItemSavedData = (MapItemSavedData)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        BufferedImage bufferedImage = new BufferedImage(128, 128, 2);
        int n = 0;
        CallSite callSite = ZkmStringPool.a("r", (long)-3658855677223765168L, (long)l);
        while (n < 128) {
            block5: {
                for (int i = 0; i < 128; ++i) {
                    
                    bufferedImage.setRGB(n, i, MapColor.getColorFromPackedId((int)mapItemSavedData.colors[n + i * 128]));
                    if (callSite != false) {
                        continue;
                    }
                    break block5;
                
                }
                ++n;
            }
            if (callSite != false) continue;
        }
        return bufferedImage;
    }

    private static File a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = f ^ l;
        long l3 = l2 ^ 0x6D10B535EFF6L;
        long l4 = l2 ^ 0x45269D73FED3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l4;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = SaveMapCommand.b(objectArray2);
        return new File(GETFileHelper.i, SaveMapCommand.a(objectArray3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        String string;
        long l;
        block15: {
            IntegratedServer integratedServer;
            l = (Long)objectArray[0];
            l = f ^ l;
            IntegratedServer integratedServer2 = SaveMapCommand.l.getSingleplayerServer();
            CallSite callSite = ZkmStringPool.a("r", (long)2894136832696852035L, (long)l);
            
            integratedServer = integratedServer2;
            if (callSite == false) return integratedServer.getWorldData().getLevelName();
            if (integratedServer == null) break block15;
        
            integratedServer = integratedServer2;
            return integratedServer.getWorldData().getLevelName();
        }
        ServerData serverData = SaveMapCommand.l.getCurrentServer();
        
        if (serverData == null) return "unknown";
    
        
        string = serverData.ip;
    
        {
            if (string == null) return "unknown";
            if (serverData.ip.isBlank()) return "unknown";
        }
        return serverData.ip;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String a(Object[] objectArray) {
        String string;
        String string2;
        block5: {
            String string3 = (String)objectArray[0];
            long l = (Long)objectArray[1];
            l = f ^ l;
            string2 = string3.replaceAll("[^A-Za-z0-9._-]", "_");
            CallSite callSite = ZkmStringPool.a("r", (long)4111542556045807462L, (long)l);
            
            string = string2;
            if (callSite == false) return string;
        
            if (!string.isBlank()) break block5;
            return "unknown";
        }
        string = string2;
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

