/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.commands.arguments.coordinates.BlockPosArgument
 *  net.minecraft.commands.arguments.coordinates.Coordinates
 *  net.minecraft.commands.arguments.coordinates.LocalCoordinates
 *  net.minecraft.commands.arguments.coordinates.WorldCoordinates
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.command.arguments.ArgumentTypeImpl4;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
import net.minecraft.commands.arguments.coordinates.LocalCoordinates;
import net.minecraft.commands.arguments.coordinates.WorldCoordinates;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class DesyncBlockCommand
extends ClientComponent4 {
    private static final long f = 112010909016468L;
    private static final Map i = new HashMap(13);

    public DesyncBlockCommand() {
        super("desyncblock", "DesyncBlock", "Updates a block client-side to desync it from the server", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BlockPosArgument.blockPos();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eG.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eG.c>";
        literalArgumentBuilder.then(DesyncBlockCommand.a(objectArray2).then(DesyncBlockCommand.a(objectArray3).executes(this::lambda$build$0)));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static BlockPos a(Object[] var0) {
        var1_1 = (Long)var0[0];
        var3_2 = (Coordinates)var0[1];
        var1_1 = DesyncBlockCommand.f ^ var1_1;
        var5_3 = DesyncBlockCommand.l.player.position();
        var4_4 = ZkmStringPool.a("r", (long)-5603302288634182572L, (long)var1_1);
        
        if (var3_2 instanceof WorldCoordinates) {
        }
        ** GOTO lbl-1000
    
        var7_5 = (WorldCoordinates)var3_2;
        var6_6 = new Vec3(var7_5.x().get(var5_3.x), var7_5.y().get(var5_3.y), var7_5.z().get(var5_3.z));
        
        return BlockPos.containing((Position)var6_6);
    
lbl-1000:
        // 1 sources

        {
            v3 = var3_2 instanceof LocalCoordinates;
        }
        if (v3) {
            var8_7 = (LocalCoordinates)var3_2;
            var9_8 = new Vec2(DesyncBlockCommand.l.player.getXRot(), DesyncBlockCommand.l.player.getYRot());
            var10_9 = Vec3.applyLocalCoordinatesToRotation((Vec2)var9_8, (Vec3)new Vec3(var8_7.left(), var8_7.up(), var8_7.forwards()));
            var6_6 = var5_3.add(var10_9);
            return BlockPos.containing((Position)var6_6);
        }
        var6_6 = var5_3;
        return BlockPos.containing((Position)var6_6);
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block17: {
            block14: {
                block16: {
                    block15: {
                        v0 = var2_2 = DesyncBlockCommand.f ^ 109526874225567L;
                        var4_3 = v0 ^ 105850961972642L;
                        var6_4 = v0 ^ 106719208345333L;
                        var8_5 = v0 ^ 107805347338543L;
                        var10_6 = ZkmStringPool.a("r", (long)2164850276427507810L, (long)var2_2);
                        if (var10_6 == false) break block14;
                        {
                            catch (Exception v1) {
                                throw ZkmStringPool.a("r", (Object)v1, (long)2112064024982469797L, (long)var2_2);
                            }
                        }
                        if (DesyncBlockCommand.l.level != null) {
                            break block15;
                        }
                        ** GOTO lbl27
                    }
                    v2 = DesyncBlockCommand.l.player;
                    break block16;
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)2112064024982469797L, (long)var2_2);
                    }
                }
                try {
                    block18: {
                        if (v2 != null) break block17;
                        break block18;
                        catch (Exception v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)2112064024982469797L, (long)var2_2);
                        }
                    }
                    v5 = new Object[3];
                    v5[2] = var6_4;
                    v5[1] = new Object[0];
                    v5[0] = "World is not loaded";
                    this.f(v5);
                }
                catch (Exception v6) {
                    throw ZkmStringPool.a("r", (Object)v6, (long)2112064024982469797L, (long)var2_2);
                }
            }
            return 0;
        }
        var11_7 = (Coordinates)var1_1.getArgument("pos", Coordinates.class);
        v7 = new Object[2];
        v7[1] = var11_7;
        v7[0] = var4_3;
        var12_8 = DesyncBlockCommand.a(v7);
        try {
            v8 = new Object[2];
            v8[1] = "block";
            v8[0] = var1_1;
            var13_9 = ArgumentTypeImpl4.b(v8);
        }
        catch (Exception var14_10) {
            v9 = new Object[3];
            v9[2] = var6_4;
            v9[1] = new Object[0];
            v9[0] = "Block not found";
            this.f(v9);
            return 0;
        }
        try {
            if (var13_9 == null) {
                v10 = new Object[3];
                v10[2] = var6_4;
                v10[1] = new Object[0];
                v10[0] = "Block not found";
                this.f(v10);
                return 0;
            }
        }
        catch (Exception v11) {
            throw ZkmStringPool.a("r", (Object)v11, (long)2112064024982469797L, (long)var2_2);
        }
        DesyncBlockCommand.l.level.setBlock(var12_8, var13_9.defaultBlockState(), 3);
        var15_11 = ZkmStringPool.a("\u00fd", (Object)var13_9.getName(), (long)1864563677511357011L, (long)var2_2);
        var16_12 = var12_8.getZ();
        var17_13 = var12_8.getY();
        var18_14 = var12_8.getX();
        v12 = new Object[3];
        v12[2] = var8_5;
        v12[1] = new Object[0];
        v12[0] = "Desynced block at " + var18_14 + ", " + var17_13 + ", " + var16_12 + " to " + (String)var15_11;
        this.d(v12);
        return 1;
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

