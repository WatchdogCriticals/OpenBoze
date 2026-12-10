/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.ConnectScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.TitleScreen
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.multiplayer.ServerData$Type
 *  net.minecraft.client.multiplayer.resolver.ServerAddress
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent6;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.state.LongState3;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class StateGuiHelper {
    private static final Minecraft a;
    private static final Map b;
    private static final Map c;
    private static long d;
    private static Object e;
    private static final long f;
    private static final Map i;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] objectArray) {
        block5: {
            long l = (Long)objectArray[0];
            long l2 = (l = f ^ l) ^ 0x26BD5D37209EL;
            Object[] objectArray2 = new Object[7];
            objectArray2[6] = new String[0];
            objectArray2[5] = jsonObject -> {
                long l = f ^ 0x4E1390DF1B38L;
                long l2 = l ^ 0x2180A5074268L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                return StateGuiHelper.a(objectArray);
            };
            objectArray2[4] = l2;
            objectArray2[3] = "{}";
            objectArray2[2] = true;
            objectArray2[1] = "Read player, screen, world, crosshair and mixin tick counter.";
            objectArray2[0] = "game_state";
            LongState3.b(objectArray2);
            Object[] objectArray3 = new Object[7];
            objectArray3[6] = new String[0];
            objectArray3[5] = jsonObject -> {
                StateGuiHelper.c(new Object[0]);
                a.stop();
                return new JsonPrimitive("client shutdown requested");
            };
            objectArray3[4] = l2;
            objectArray3[3] = "{}";
            objectArray3[2] = false;
            objectArray3[1] = "Close the client through its normal shutdown, saving settings and disconnecting. Available from menus too.";
            objectArray3[0] = "shutdown";
            LongState3.b(objectArray3);
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = new String[]{"address"};
            objectArray4[5] = jsonObject -> {
                long l = f ^ 0x2896CA238136L;
                long l2 = l ^ 0x538263B72CEAL;
                try {
                    if (!Boolean.getBoolean("boze.hardness.multiplayer")) {
                        throw new IllegalStateException("Multiplayer mutations are disabled");
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)5806061280256235458L, (long)l);
                }
                try {
                    if (StateGuiHelper.a.level != null) {
                        throw new IllegalStateException("Disconnect from the current world first");
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)5806061280256235458L, (long)l);
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = 255;
                objectArray[2] = l2;
                objectArray[1] = "address";
                objectArray[0] = jsonObject;
                String string = StateGuiHelper.b(objectArray);
                ConnectScreen.startConnecting((Screen)new TitleScreen(), (Minecraft)a, (ServerAddress)ServerAddress.parseString((String)string), (ServerData)new ServerData("Hardness", string, ServerData.Type.OTHER), (boolean)false, null);
                return new JsonPrimitive("connecting; inspect game_state for result");
            };
            objectArray4[4] = l2;
            objectArray4[3] = "{\"address\":{\"type\":\"string\",\"maxLength\":255}}";
            objectArray4[2] = false;
            objectArray4[1] = "Join a server directly from the menu. Requires multiplayer mutations to be enabled and no loaded world.";
            objectArray4[0] = "connect";
            LongState3.b(objectArray4);
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = new String[0];
            objectArray5[5] = jsonObject -> {
                long l = f ^ 0x499A5518CC9CL;
                long l2 = l ^ 0x511744E7C7AL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                return StateGuiHelper.b(objectArray);
            };
            objectArray5[4] = l2;
            objectArray5[3] = "{}";
            objectArray5[2] = true;
            objectArray5[1] = "Read inventory indices and menu slot indices separately, including both hands.";
            objectArray5[0] = "inventory";
            LongState3.b(objectArray5);
            Object[] objectArray6 = new Object[7];
            objectArray6[6] = new String[0];
            objectArray6[5] = jsonObject -> {
                long l;
                long l2 = l = f ^ 0x34A1B56AC6FAL;
                long l3 = l2 ^ 0x429802BDBFADL;
                long l4 = l2 ^ 0x6DCD9C1D973EL;
                long l5 = l2 ^ 0x349782D92809L;
                long l6 = l2 ^ 0x33B2FCC6D181L;
                Object[] objectArray = new Object[1];
                objectArray[0] = l5;
                StateGuiHelper.e(objectArray);
                Object[] objectArray2 = new Object[6];
                objectArray2[5] = 128.0;
                objectArray2[4] = 1.0;
                objectArray2[3] = 16.0;
                objectArray2[2] = "radius";
                objectArray2[1] = jsonObject;
                objectArray2[0] = l4;
                double d = StateGuiHelper.a(objectArray2);
                CallSite callSite = ZkmStringPool.a("r", (long)1547859403275498676L, (long)l);
                Object[] objectArray3 = new Object[6];
                objectArray3[5] = 256;
                objectArray3[4] = l3;
                objectArray3[3] = 1;
                objectArray3[2] = 64;
                objectArray3[1] = "limit";
                objectArray3[0] = jsonObject;
                int n = StateGuiHelper.a(objectArray3);
                JsonArray jsonArray = new JsonArray();
                for (Entity entity : StateGuiHelper.a.level.entitiesForRendering()) {
                    double d2;
                    block7: {
                        try {
                            double d3 = entity.distanceToSqr((Entity)StateGuiHelper.a.player) - d * d;
                            d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                            if (callSite != false) break block7;
                            if (d2 > 0) {
                                continue;
                            }
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1684163533511315470L, (long)l);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = entity;
                        objectArray4[0] = l6;
                        jsonArray.add((JsonElement)StateGuiHelper.c(objectArray4));
                        d2 = jsonArray.size();
                    }
                    try {
                        if (d2 >= n) {
                            break;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1684163533511315470L, (long)l);
                    }
                    if (callSite == false) continue;
                }
                return jsonArray;
            };
            objectArray6[4] = l2;
            objectArray6[3] = "{\"radius\":{\"type\":\"number\",\"minimum\":1,\"maximum\":128},\"limit\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":256}}";
            objectArray6[2] = true;
            objectArray6[1] = "Read nearby entities, with IDs, positions and health.";
            objectArray6[0] = "entities";
            LongState3.b(objectArray6);
            Object[] objectArray7 = new Object[7];
            objectArray7[6] = new String[]{"x", "y", "z"};
            objectArray7[5] = var0 -> {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * java.lang.UnsupportedOperationException
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.NewAnonymousArray.getDimSize(NewAnonymousArray.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.isNewArrayLambda(LambdaRewriter.java:455)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:409)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:167)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:105)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.rewriteExpressions(StructuredExpressionStatement.java:70)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewrite(LambdaRewriter.java:88)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.rewriteLambdas(Op04StructuredStatement.java:1137)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:912)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            };
            objectArray7[4] = l2;
            objectArray7[3] = "{\"x\":{\"type\":\"integer\"},\"y\":{\"type\":\"integer\"},\"z\":{\"type\":\"integer\"}}";
            objectArray7[2] = true;
            objectArray7[1] = "Read a loaded block, state, and collision boxes at world coordinates.";
            objectArray7[0] = "block";
            LongState3.b(objectArray7);
            Object[] objectArray8 = new Object[7];
            objectArray8[6] = new String[0];
            objectArray8[5] = jsonObject -> {
                JsonArray jsonArray;
                long l;
                block6: {
                    String string;
                    JsonObject jsonObject2;
                    long l2;
                    long l3;
                    block5: {
                        long l4 = l = f ^ 0x23786395D5ADL;
                        l3 = l4 ^ 0x7939BD7885A9L;
                        l2 = l4 ^ 0x2A85860FC823L;
                        CallSite callSite = ZkmStringPool.a("r", (long)290846493626874130L, (long)l);
                        try {
                            jsonObject2 = jsonObject;
                            string = "module";
                            if (callSite == false) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)290568033710424921L, (long)l);
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)290568033710424921L, (long)l);
                            }
                        }
                        {
                            if (!jsonObject2.has(string)) break block6;
                        }
                        jsonObject2 = jsonObject;
                        string = "module";
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = jsonObject2.get(string).getAsString();
                    objectArray[0] = l2;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = true;
                    objectArray2[1] = l3;
                    objectArray2[0] = StateGuiHelper.a(objectArray);
                    return StateGuiHelper.e(objectArray2);
                }
                JsonArray jsonArray2 = jsonArray = new JsonArray();
                ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)533409044779635201L, (long)l))).a.forEach(module -> {
                    long l = f ^ 0x2EA107F05652L;
                    long l2 = l ^ 0x74E0D91D0656L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = false;
                    objectArray[1] = l2;
                    objectArray[0] = module;
                    jsonArray2.add((JsonElement)StateGuiHelper.e(objectArray));
                });
                return jsonArray;
            };
            objectArray8[4] = l2;
            objectArray8[3] = "{\"module\":{\"type\":\"string\"}}";
            objectArray8[2] = true;
            objectArray8[1] = "List Boze modules, or inspect all settings of one module (including hidden settings).";
            objectArray8[0] = "modules";
            LongState3.b(objectArray8);
            Object[] objectArray9 = new Object[7];
            objectArray9[6] = new String[]{"module", "enabled"};
            objectArray9[5] = jsonObject -> {
                long l;
                long l2 = l = f ^ 0x33564C892A7CL;
                long l3 = l2 ^ 0x691792647A78L;
                long l4 = l2 ^ 0x5ED66BEBFF89L;
                long l5 = l2 ^ 0x3AABA91337F2L;
                Object[] objectArray = new Object[2];
                objectArray[1] = jsonObject.get("module").getAsString();
                objectArray[0] = l5;
                Module module = StateGuiHelper.a(objectArray);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = jsonObject.get("enabled").getAsBoolean();
                ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray2, (long)-563663595589612983L, (long)l);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = false;
                objectArray3[1] = l3;
                objectArray3[0] = module;
                return StateGuiHelper.e(objectArray3);
            };
            objectArray9[4] = l2;
            objectArray9[3] = "{\"module\":{\"type\":\"string\"},\"enabled\":{\"type\":\"boolean\"}}";
            objectArray9[2] = false;
            objectArray9[1] = "Enable or disable a Boze module through its normal lifecycle.";
            objectArray9[0] = "module_set";
            LongState3.b(objectArray9);
            CallSite callSite = ZkmStringPool.a("r", (long)2752590909843228668L, (long)l);
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = new String[]{"module", "path", "value"};
            objectArray10[5] = jsonObject -> {
                Module module;
                long l;
                block5: {
                    String string;
                    long l2;
                    block6: {
                        long l3;
                        long l4 = l3 = f ^ 0x67AE5453C220L;
                        l = l4 ^ 0x3DEF8ABE9224L;
                        l2 = l4 ^ 0x2CAF4A081BDCL;
                        long l5 = l4 ^ 0x6E53B1C9DFAEL;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = jsonObject.get("module").getAsString();
                        objectArray[0] = l5;
                        module = StateGuiHelper.a(objectArray);
                        string = jsonObject.get("path").getAsString();
                        CallSite callSite = ZkmStringPool.a("r", (long)1406266087934930591L, (long)l3);
                        String string2 = string;
                        boolean bl = ZkmStringPool.a("\u00fd", (Object)module, (Object)new Object[0], (long)1407444672184322739L, (long)l3).stream().anyMatch(optionBase -> {
                            long l = f ^ 0x57F93E5A31F8L;
                            long l2 = l ^ 0x37EBBD2ED2CFL;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = optionBase;
                            objectArray[0] = l2;
                            return StateGuiHelper.a(objectArray).equalsIgnoreCase(string2);
                        });
                        try {
                            if (callSite == false) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1406542280111871188L, (long)l3);
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)1406542280111871188L, (long)l3);
                            }
                        }
                        if (bl) break block6;
                        throw new IllegalArgumentException("Unknown setting path");
                    }
                    String string3 = jsonObject.get("value").getAsString();
                    String string4 = string.toLowerCase(Locale.ROOT);
                    String string5 = module.c.toLowerCase(Locale.ROOT);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "set " + string5 + " " + string4 + " " + string3;
                    objectArray[0] = l2;
                    StateGuiHelper.d(objectArray);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = true;
                objectArray[1] = l;
                objectArray[0] = module;
                return StateGuiHelper.e(objectArray);
            };
            objectArray10[4] = l2;
            objectArray10[3] = "{\"module\":{\"type\":\"string\"},\"path\":{\"type\":\"string\"},\"value\":{\"type\":\"string\"}}";
            objectArray10[2] = false;
            objectArray10[1] = "Set a setting using its normal Brigadier parser and callbacks. Use the path from modules; value is command syntax.";
            objectArray10[0] = "setting_set";
            LongState3.b(objectArray10);
            Object[] objectArray11 = new Object[7];
            objectArray11[6] = new String[]{"command"};
            objectArray11[5] = jsonObject -> {
                long l;
                long l2 = l = f ^ 0x5BB4EC7AC9DEL;
                long l3 = l2 ^ 0x20A045EE6402L;
                long l4 = l2 ^ 0x10B5F2211022L;
                Object[] objectArray = new Object[4];
                objectArray[3] = 2048;
                objectArray[2] = l3;
                objectArray[1] = "command";
                objectArray[0] = jsonObject;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = StateGuiHelper.b(objectArray);
                objectArray2[0] = l4;
                StateGuiHelper.d(objectArray2);
                return new JsonPrimitive("executed");
            };
            objectArray11[4] = l2;
            objectArray11[3] = "{\"command\":{\"type\":\"string\",\"maxLength\":2048}}";
            objectArray11[2] = false;
            objectArray11[1] = "Execute a Boze command without its chat prefix. May change modules or test state.";
            objectArray11[0] = "client_command";
            LongState3.b(objectArray11);
            CallSite callSite2 = callSite;
            try {
                Object[] objectArray12 = new Object[7];
                objectArray12[6] = new String[]{"command"};
                objectArray12[5] = jsonObject -> {
                    long l;
                    long l2 = l = f ^ 0x620F7EE66598L;
                    long l3 = l2 ^ 0x191BD772C844L;
                    long l4 = l2 ^ 0x623949558B6BL;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    StateGuiHelper.e(objectArray);
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = 2048;
                    objectArray2[2] = l3;
                    objectArray2[1] = "command";
                    objectArray2[0] = jsonObject;
                    StateGuiHelper.a.player.connection.sendCommand(StateGuiHelper.b(objectArray2));
                    return new JsonPrimitive("sent; inspect game state/events for result");
                };
                objectArray12[4] = l2;
                objectArray12[3] = "{\"command\":{\"type\":\"string\",\"maxLength\":2048}}";
                objectArray12[2] = false;
                objectArray12[1] = "Send a Minecraft command in singleplayer (or explicitly enabled multiplayer). No slash prefix.";
                objectArray12[0] = "server_command";
                LongState3.b(objectArray12);
                Object[] objectArray13 = new Object[7];
                objectArray13[6] = new String[]{"yaw", "pitch"};
                objectArray13[5] = jsonObject -> {
                    long l;
                    long l2 = l = f ^ 0x4E35D44BCC90L;
                    long l3 = l2 ^ 0x21A6E19395C0L;
                    long l4 = l2 ^ 0x1759FD3C9D54L;
                    long l5 = l2 ^ 0x4E03E3F82263L;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    StateGuiHelper.e(objectArray);
                    Object[] objectArray2 = new Object[6];
                    objectArray2[5] = 360000.0;
                    objectArray2[4] = -360000.0;
                    objectArray2[3] = 0.0;
                    objectArray2[2] = "yaw";
                    objectArray2[1] = jsonObject;
                    objectArray2[0] = l4;
                    StateGuiHelper.a.player.setYRot((float)StateGuiHelper.a(objectArray2));
                    Object[] objectArray3 = new Object[6];
                    objectArray3[5] = 90.0;
                    objectArray3[4] = -90.0;
                    objectArray3[3] = 0.0;
                    objectArray3[2] = "pitch";
                    objectArray3[1] = jsonObject;
                    objectArray3[0] = l4;
                    StateGuiHelper.a.player.setXRot((float)StateGuiHelper.a(objectArray3));
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l3;
                    return StateGuiHelper.a(objectArray4);
                };
                objectArray13[4] = l2;
                objectArray13[3] = "{\"yaw\":{\"type\":\"number\"},\"pitch\":{\"type\":\"number\",\"minimum\":-90,\"maximum\":90}}";
                objectArray13[2] = false;
                objectArray13[1] = "Set the player's view for a controlled test.";
                objectArray13[0] = "look";
                LongState3.b(objectArray13);
                Object[] objectArray14 = new Object[7];
                objectArray14[6] = new String[]{"key"};
                objectArray14[5] = var0 -> {
                    /*
                     * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                     * 
                     * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [54[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                     *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                     *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                     *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                     *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                     *     at org.benf.cfr.reader.Main.main(Main.java:54)
                     */
                    throw new IllegalStateException("Decompilation failed");
                };
                objectArray14[4] = l2;
                objectArray14[3] = "{\"key\":{\"type\":\"string\",\"enum\":[\"forward\",\"back\",\"left\",\"right\",\"jump\",\"sneak\",\"sprint\",\"use\",\"attack\",\"release_all\"]},\"ticks\":{\"type\":\"integer\",\"minimum\":1,\"maximum\":200}}";
                objectArray14[2] = false;
                objectArray14[1] = "Hold a named movement/use/attack key for 1-200 ticks, then release automatically. release_all clears harness holds.";
                objectArray14[0] = "input";
                LongState3.b(objectArray14);
                Object[] objectArray15 = new Object[7];
                objectArray15[6] = new String[]{"action"};
                objectArray15[5] = var0 -> {
                    /*
                     * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                     * 
                     * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [31[CATCHBLOCK], 32[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                     *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                     *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                     *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                     *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                     *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                     *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                     *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                     *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                     *     at org.benf.cfr.reader.Main.main(Main.java:54)
                     */
                    throw new IllegalStateException("Decompilation failed");
                };
                objectArray15[4] = l2;
                objectArray15[3] = "{\"action\":{\"type\":\"string\",\"enum\":[\"attack\",\"use\",\"select_slot\",\"close_screen\"]},\"slot\":{\"type\":\"integer\",\"minimum\":0,\"maximum\":8}}";
                objectArray15[2] = false;
                objectArray15[1] = "Perform a vanilla attack/use through Minecraft mixin invokers, select a hotbar slot, or close the screen.";
                objectArray15[0] = "action";
                LongState3.b(objectArray15);
                Object[] objectArray16 = new Object[7];
                objectArray16[6] = new String[]{"name"};
                objectArray16[5] = StateGuiHelper::lambda$register$17;
                objectArray16[4] = l2;
                objectArray16[3] = "{\"name\":{\"type\":\"string\"},\"restore\":{\"type\":\"boolean\"}}";
                objectArray16[2] = false;
                objectArray16[1] = "Save or restore an in-memory snapshot of all module settings and enabled states. At most 8 snapshots.";
                objectArray16[0] = "checkpoint";
                LongState3.b(objectArray16);
                if (callSite2 == false) break block5;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)2600664939887387462L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)2600664939887387462L, (long)l);
                }
            }
            {
                ZkmStringPool.a("r", (ZkmStringPool.a("r", (long)2833200650067105253L, (long)l) == false ? 1 : 0) != 0, (long)2788175360451945520L, (long)l);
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
        block19: {
            block17: {
                block18: {
                    long l = (Long)objectArray[0];
                    l = f ^ l;
                    CallSite callSite = ZkmStringPool.a("r", (long)8883667682417547910L, (long)l);
                    try {
                        if (!LongState3.a(new Object[0])) {
                            return;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8749755831802510908L, (long)l);
                    }
                    try {
                        ++d;
                        if (callSite != false) break block17;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)8749755831802510908L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)8749755831802510908L, (long)l);
                            }
                            catch (IllegalArgumentException illegalArgumentException3) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)8749755831802510908L, (long)l);
                                }
                                catch (IllegalArgumentException illegalArgumentException4) {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)8749755831802510908L, (long)l);
                                }
                            }
                        }
                    }
                    {
                        if (e != StateGuiHelper.a.level) break block18;
                        if (StateGuiHelper.a.player != null) break block19;
                    }
                }
                StateGuiHelper.c(new Object[0]);
            }
            e = StateGuiHelper.a.level;
        }
        b.entrySet().removeIf(entry -> {
            long l;
            block5: {
                block6: {
                    long l2 = f ^ 0x5EE3F83F5506L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8889482499916908103L, (long)l2);
                    try {
                        long l3 = (Long)entry.getValue() - d;
                        l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                        if (callSite == false) break block5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-8889204555396529166L, (long)l2);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-8889204555396529166L, (long)l2);
                        }
                    }
                    {
                        if (l > 0) break block6;
                    }
                    ((KeyMapping)entry.getKey()).setDown(false);
                    return true;
                }
                ((KeyMapping)entry.getKey()).setDown(true);
                l = 0;
            }
            return (boolean)l;
        });
    }

    private static void c(Object[] objectArray) {
        b.keySet().forEach(keyMapping -> keyMapping.setDown(false));
        b.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JsonObject a(Object[] objectArray) {
        Minecraft minecraft;
        CallSite callSite;
        JsonObject jsonObject;
        long l;
        block25: {
            block26: {
                long l2;
                long l3;
                block23: {
                    block24: {
                        String string;
                        String string2;
                        JsonObject jsonObject2;
                        block29: {
                            Screen screen;
                            block21: {
                                block22: {
                                    l = (Long)objectArray[0];
                                    long l4 = l = f ^ l;
                                    l3 = l4 ^ 0x3872A508A76L;
                                    l2 = l4 ^ 0x911401C99F4L;
                                    CallSite callSite2 = ZkmStringPool.a("r", (long)6705335715709959361L, (long)l);
                                    jsonObject = new JsonObject();
                                    jsonObject.addProperty("ticks", (Number)d);
                                    jsonObject.addProperty("build", Bootstrap.b);
                                    jsonObject.addProperty("singleplayer", Boolean.valueOf(a.hasSingleplayerServer()));
                                    callSite = callSite2;
                                    try {
                                        jsonObject2 = jsonObject;
                                        string2 = "screen";
                                        screen = StateGuiHelper.a.gui.screen();
                                        if (callSite != false) break block21;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        try {
                                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6857402699109996667L, (long)l);
                                        }
                                        catch (IllegalArgumentException illegalArgumentException2) {
                                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)6857402699109996667L, (long)l);
                                        }
                                    }
                                    {
                                        if (screen != null) break block22;
                                    }
                                    string = null;
                                    break block29;
                                }
                                screen = StateGuiHelper.a.gui.screen();
                            }
                            string = screen.getClass().getSimpleName();
                        }
                        try {
                            jsonObject2.addProperty(string2, string);
                            minecraft = a;
                            if (callSite != false) break block23;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            try {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6857402699109996667L, (long)l);
                            }
                            catch (IllegalArgumentException illegalArgumentException3) {
                                throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)6857402699109996667L, (long)l);
                            }
                        }
                        {
                            if (minecraft.level == null) break block24;
                        }
                        jsonObject.addProperty("dimension", StateGuiHelper.a.level.dimension().identifier().toString());
                    }
                    minecraft = a;
                }
                try {
                    if (callSite != false) break block25;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6857402699109996667L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException4) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)6857402699109996667L, (long)l);
                    }
                }
                {
                    if (minecraft.player == null) break block26;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = StateGuiHelper.a.player;
                objectArray2[0] = l2;
                jsonObject.add("player", (JsonElement)StateGuiHelper.c(objectArray2));
                jsonObject.addProperty("usingItem", Boolean.valueOf(StateGuiHelper.a.player.isUsingItem()));
                jsonObject.addProperty("fallFlying", Boolean.valueOf(StateGuiHelper.a.player.isFallFlying()));
                jsonObject.addProperty("onGround", Boolean.valueOf(StateGuiHelper.a.player.onGround()));
                jsonObject.addProperty("shiftKeyDown", Boolean.valueOf(StateGuiHelper.a.player.isShiftKeyDown()));
                jsonObject.addProperty("crouching", Boolean.valueOf(StateGuiHelper.a.player.isCrouching()));
                jsonObject.addProperty("pose", StateGuiHelper.a.player.getPose().name());
                jsonObject.add("input", LongState3.a.toJsonTree((Object)StateGuiHelper.a.player.input.keyPresses));
                jsonObject.add("lastSentInput", LongState3.a.toJsonTree((Object)StateGuiHelper.a.player.getLastSentInput()));
                jsonObject.addProperty("selectedSlot", (Number)StateGuiHelper.a.player.getInventory().getSelectedSlot());
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = StateGuiHelper.a.player.getMainHandItem();
                jsonObject.add("mainHand", (JsonElement)StateGuiHelper.d(objectArray3));
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l3;
                objectArray4[0] = StateGuiHelper.a.player.getOffhandItem();
                jsonObject.add("offHand", (JsonElement)StateGuiHelper.d(objectArray4));
            }
            minecraft = a;
        }
        if (minecraft.hitResult != null) {
            EntityHitResult entityHitResult;
            boolean bl;
            HitResult hitResult;
            JsonObject jsonObject3;
            block27: {
                block28: {
                    jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("type", StateGuiHelper.a.hitResult.getType().name());
                    jsonObject3.add("position", StateGuiHelper.a(new Object[]{StateGuiHelper.a.hitResult.getLocation()}));
                    hitResult = StateGuiHelper.a.hitResult;
                    try {
                        bl = hitResult instanceof BlockHitResult;
                        if (callSite != false) break block27;
                        if (!bl) break block28;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6857402699109996667L, (long)l);
                    }
                    entityHitResult = (BlockHitResult)hitResult;
                    jsonObject3.addProperty("block", entityHitResult.getBlockPos().toShortString());
                    jsonObject3.addProperty("face", entityHitResult.getDirection().name());
                }
                hitResult = StateGuiHelper.a.hitResult;
                try {
                    bl = hitResult instanceof EntityHitResult;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6857402699109996667L, (long)l);
                }
            }
            if (bl) {
                entityHitResult = (EntityHitResult)hitResult;
                jsonObject3.addProperty("entityId", (Number)entityHitResult.getEntity().getId());
            }
            jsonObject.add("crosshair", (JsonElement)jsonObject3);
        }
        return jsonObject;
    }

    private static JsonObject b(Object[] objectArray) {
        JsonArray jsonArray;
        JsonArray jsonArray2;
        JsonArray jsonArray3;
        JsonObject jsonObject;
        block4: {
            long l = (Long)objectArray[0];
            long l2 = l = f ^ l;
            long l3 = l2 ^ 0x209F3EDE63C0L;
            long l4 = l2 ^ 0x2D2C2A8D89CAL;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            StateGuiHelper.e(objectArray2);
            jsonObject = new JsonObject();
            jsonArray3 = new JsonArray();
            CallSite callSite = ZkmStringPool.a("r", (long)-5424585379415108233L, (long)l);
            for (int i = 0; i < StateGuiHelper.a.player.getInventory().getContainerSize(); ++i) {
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = StateGuiHelper.a.player.getInventory().getItem(i);
                JsonObject jsonObject2 = StateGuiHelper.d(objectArray3);
                try {
                    jsonObject2.addProperty("inventoryIndex", (Number)i);
                    jsonArray2 = jsonArray3;
                    if (callSite == false) {
                        jsonArray2.add((JsonElement)jsonObject2);
                        continue;
                    }
                    break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-5288280994694073907L, (long)l);
                }
            }
            jsonArray2 = new JsonArray();
        }
        JsonArray jsonArray4 = jsonArray = jsonArray2;
        StateGuiHelper.a.player.containerMenu.slots.forEach(slot -> {
            long l = f ^ 0x714B9A1D2B90L;
            long l2 = l ^ 0x7CCEB9FD2F69L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l2;
            objectArray[0] = slot.getItem();
            JsonObject jsonObject = StateGuiHelper.d(objectArray);
            jsonObject.addProperty("menuIndex", (Number)slot.index);
            jsonArray4.add((JsonElement)jsonObject);
        });
        jsonObject.add("inventory", (JsonElement)jsonArray3);
        jsonObject.add("menuSlots", (JsonElement)jsonArray);
        jsonObject.addProperty("menuId", (Number)StateGuiHelper.a.player.containerMenu.containerId);
        jsonObject.addProperty("revision", (Number)StateGuiHelper.a.player.containerMenu.getStateId());
        return jsonObject;
    }

    public static JsonObject c(Object[] objectArray) {
        JsonObject jsonObject;
        block2: {
            JsonObject jsonObject2;
            block3: {
                long l = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                l = f ^ l;
                jsonObject2 = new JsonObject();
                jsonObject2.addProperty("id", (Number)entity.getId());
                jsonObject2.addProperty("type", BuiltInRegistries.ENTITY_TYPE.getKey((Object)entity.getType()).toString());
                jsonObject2.addProperty("name", (String)((Object)ZkmStringPool.a("\u00fd", (Object)entity.getName(), (long)1430414513966290670L, (long)l)));
                jsonObject2.add("position", StateGuiHelper.a(new Object[]{entity.position()}));
                jsonObject2.add("velocity", StateGuiHelper.a(new Object[]{entity.getDeltaMovement()}));
                CallSite callSite = ZkmStringPool.a("r", (long)1224995188776971291L, (long)l);
                jsonObject2.addProperty("yaw", (Number)Float.valueOf(entity.getYRot()));
                CallSite callSite2 = callSite;
                try {
                    jsonObject = jsonObject2;
                    if (callSite2 == false) break block2;
                    jsonObject.addProperty("pitch", (Number)Float.valueOf(entity.getXRot()));
                    if (!(entity instanceof LivingEntity)) break block3;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)1225273683039606352L, (long)l);
                }
                LivingEntity livingEntity = (LivingEntity)entity;
                jsonObject2.addProperty("health", (Number)Float.valueOf(livingEntity.getHealth()));
            }
            jsonObject = jsonObject2;
        }
        return jsonObject;
    }

    public static JsonObject d(Object[] objectArray) {
        ItemStack itemStack = (ItemStack)objectArray[0];
        ((Long)objectArray[1]).longValue();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("item", BuiltInRegistries.ITEM.getKey((Object)itemStack.getItem()).toString());
        jsonObject.addProperty("count", (Number)itemStack.getCount());
        return jsonObject;
    }

    private static JsonElement a(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        return LongState3.a.toJsonTree((Object)new double[]{vec3.x, vec3.y, vec3.z});
    }

    public static Module a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = f ^ l;
        String string2 = string;
        String string3 = string;
        return ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)1773089663040687613L, (long)l))).a.stream().filter(module -> module.c.equalsIgnoreCase(string2)).findFirst().orElseThrow(() -> new IllegalArgumentException("Unknown module: " + string3));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject e(Object[] var0) {
        block39: {
            var1_1 = (Module)var0[0];
            var2_2 = (Long)var0[1];
            var4_3 = (Boolean)var0[2];
            v0 = var2_2 = StateGuiHelper.f ^ var2_2;
            var5_4 = v0 ^ 100890424993004L;
            var7_5 = v0 ^ 134215842425773L;
            var9_6 = v0 ^ 108266296586333L;
            var12_7 = new JsonObject();
            var11_8 = ZkmStringPool.a("r", (long)6232792703082195812L, (long)var2_2);
            try {
                var12_7.addProperty("name", var1_1.c);
                var12_7.addProperty("enabled", Boolean.valueOf((boolean)ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)6240792147293994758L, (long)var2_2)));
                if (!var4_3) break block39;
            }
            catch (IllegalArgumentException v1) {
                throw ZkmStringPool.a("r", (Object)v1, (long)6232514311885197615L, (long)var2_2);
            }
            var13_9 = new JsonArray();
            var14_10 = ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)6229431588485484360L, (long)var2_2).iterator();
            while (var14_10.hasNext()) {
                block42: {
                    block41: {
                        block40: {
                            var15_11 = (OptionBase)var14_10.next();
                            var16_12 = new JsonObject();
                            v2 = new Object[2];
                            v2[1] = var15_11;
                            v2[0] = var5_4;
                            var16_12.addProperty("path", StateGuiHelper.a(v2));
                            var16_12.addProperty("type", var15_11.getClass().getSimpleName());
                            var16_12.addProperty("description", var15_11.b);
                            var16_12.addProperty("visible", Boolean.valueOf(var15_11.e(new Object[0])));
                            v3 = new Object[1];
                            v3[0] = var7_5;
                            var16_12.addProperty("nbt", var15_11.e(v3).toString());
                            v4 = new Object[1];
                            v4[0] = var9_6;
                            var17_13 = var15_11.a(v4);
                            try {
                                try {
                                    v5 = var17_13;
                                }
                                catch (IllegalArgumentException v6) {
                                    throw ZkmStringPool.a("r", (Object)v6, (long)6232514311885197615L, (long)var2_2);
                                }
                                if (!(v5 instanceof Enum)) break block40;
                            }
                            catch (IllegalArgumentException v7) {
                                throw ZkmStringPool.a("r", (Object)v7, (long)6232514311885197615L, (long)var2_2);
                            }
                            var18_14 = (Enum)var17_13;
                            var16_12.add("choices", LongState3.a.toJsonTree(var18_14.getDeclaringClass().getEnumConstants()));
                        }
                        try {
                            if (var17_13 != null) {
                            }
                            ** GOTO lbl114
                        }
                        catch (IllegalArgumentException v8) {
                            throw ZkmStringPool.a("r", (Object)v8, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            v9 = var17_13 instanceof Number;
                        }
                        catch (IllegalArgumentException v10) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v10, (long)6232514311885197615L, (long)var2_2);
                            }
                            catch (IllegalArgumentException v11) {
                                throw ZkmStringPool.a("r", (Object)v11, (long)6232514311885197615L, (long)var2_2);
                            }
                        }
                        {
                            if (v9) ** GOTO lbl114
                        }
                        try {
                            try {
                                if (!(var17_13 instanceof Boolean)) {
                                }
                                ** GOTO lbl114
                            }
                            catch (IllegalArgumentException v12) {
                                throw ZkmStringPool.a("r", (Object)v12, (long)6232514311885197615L, (long)var2_2);
                            }
                            v13 = var17_13 instanceof String;
                        }
                        catch (IllegalArgumentException v14) {
                            throw ZkmStringPool.a("r", (Object)v14, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v13) {
                                }
                                ** GOTO lbl114
                            }
                            catch (IllegalArgumentException v15) {
                                throw ZkmStringPool.a("r", (Object)v15, (long)6232514311885197615L, (long)var2_2);
                            }
                            v16 = var17_13 instanceof Enum;
                        }
                        catch (IllegalArgumentException v17) {
                            throw ZkmStringPool.a("r", (Object)v17, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v16) {
                                }
                                ** GOTO lbl114
                            }
                            catch (IllegalArgumentException v18) {
                                throw ZkmStringPool.a("r", (Object)v18, (long)6232514311885197615L, (long)var2_2);
                            }
                            v19 = var17_13 instanceof double[];
                        }
                        catch (IllegalArgumentException v20) {
                            throw ZkmStringPool.a("r", (Object)v20, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            try {
                                if (!v19) {
                                }
                                ** GOTO lbl114
                            }
                            catch (IllegalArgumentException v21) {
                                throw ZkmStringPool.a("r", (Object)v21, (long)6232514311885197615L, (long)var2_2);
                            }
                            v22 = var17_13 instanceof int[];
                        }
                        catch (IllegalArgumentException v23) {
                            throw ZkmStringPool.a("r", (Object)v23, (long)6232514311885197615L, (long)var2_2);
                        }
                        try {
                            if (!v22) break block41;
lbl114:
                            // 7 sources

                            var16_12.add("value", LongState3.a.toJsonTree(var17_13));
                            break block42;
                        }
                        catch (IllegalArgumentException v24) {
                            try {
                                throw ZkmStringPool.a("r", (Object)v24, (long)6232514311885197615L, (long)var2_2);
                            }
                            catch (IllegalArgumentException v25) {
                                throw ZkmStringPool.a("r", (Object)v25, (long)6232514311885197615L, (long)var2_2);
                            }
                        }
                    }
                    var16_12.addProperty("value", String.valueOf(var17_13));
                }
                var13_9.add((JsonElement)var16_12);
            }
            var12_7.add("settings", (JsonElement)var13_9);
        }
        return var12_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(Object[] objectArray) {
        String string;
        OptionBase optionBase;
        long l;
        OptionBase optionBase2;
        block8: {
            block9: {
                long l2 = (Long)objectArray[0];
                optionBase2 = (OptionBase)objectArray[1];
                l = (l2 = f ^ l2) ^ 0x61913C68D7DFL;
                CallSite callSite = ZkmStringPool.a("r", (long)-1771835710084675930L, (long)l2);
                try {
                    optionBase = optionBase2.g;
                    if (callSite != false) break block8;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1923761698289933796L, (long)l2);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-1923761698289933796L, (long)l2);
                        }
                        catch (IllegalArgumentException illegalArgumentException3) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-1923761698289933796L, (long)l2);
                        }
                    }
                }
                {
                    if (optionBase != null) break block9;
                    string = (optionBase2.f(new Object[0]) ? "Ghost." : "") + optionBase2.a;
                }
                return string;
            }
            optionBase = optionBase2.g;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = optionBase;
        objectArray2[0] = l;
        string = StateGuiHelper.a(objectArray2) + "." + optionBase2.a;
        return string;
    }

    private static void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = f ^ l;
        try {
            ((ClientComponent6)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)-2361242768673757763L, (long)l))).b(new Object[]{string});
        }
        catch (Exception exception) {
            throw new IllegalArgumentException(exception.getMessage(), exception);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void e(Object[] objectArray) {
        Minecraft minecraft;
        long l;
        block7: {
            l = (Long)objectArray[0];
            l = f ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)-1691091183704287853L, (long)l);
            try {
                minecraft = a;
                if (callSite == false) break block7;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1690806126730661928L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-1690806126730661928L, (long)l);
                }
            }
            {
                if (minecraft.player == null) throw new IllegalStateException("No world loaded");
            }
            minecraft = a;
        }
        try {
            if (minecraft.level != null) return;
            throw new IllegalStateException("No world loaded");
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-1690806126730661928L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(Object[] objectArray) {
        int n;
        double d;
        block5: {
            JsonObject jsonObject = (JsonObject)objectArray[0];
            String string = (String)objectArray[1];
            int n2 = (Integer)objectArray[2];
            int n3 = (Integer)objectArray[3];
            long l = (Long)objectArray[4];
            int n4 = (Integer)objectArray[5];
            long l2 = (l = f ^ l) ^ 0x4EC4A2C8FF4CL;
            Object[] objectArray2 = new Object[6];
            objectArray2[5] = (double)n4;
            objectArray2[4] = (double)n3;
            objectArray2[3] = (double)n2;
            objectArray2[2] = string;
            objectArray2[1] = jsonObject;
            objectArray2[0] = l2;
            d = StateGuiHelper.a(objectArray2);
            CallSite callSite = ZkmStringPool.a("r", (long)9163839566986494519L, (long)l);
            try {
                double d2 = d - Math.rint(d);
                n = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                if (callSite == false) return n;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)9164115810683107452L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException2) {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)9164115810683107452L, (long)l);
                }
            }
            if (n == false) break block5;
            throw new IllegalArgumentException(string + " must be an integer");
        }
        n = (int)d;
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        int n;
        double d;
        String string;
        long l;
        block23: {
            CallSite callSite;
            double d2;
            block22: {
                double d3;
                double d4;
                block24: {
                    double d5;
                    block21: {
                        String string2;
                        JsonObject jsonObject;
                        block20: {
                            l = (Long)objectArray[0];
                            JsonObject jsonObject2 = (JsonObject)objectArray[1];
                            string = (String)objectArray[2];
                            d5 = (Double)objectArray[3];
                            d4 = (Double)objectArray[4];
                            d2 = (Double)objectArray[5];
                            l = f ^ l;
                            callSite = ZkmStringPool.a("r", (long)6322861312611609252L, (long)l);
                            try {
                                jsonObject = jsonObject2;
                                string2 = string;
                                if (callSite == false) break block20;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                try {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6322585017376477423L, (long)l);
                                }
                                catch (IllegalArgumentException illegalArgumentException2) {
                                    throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)6322585017376477423L, (long)l);
                                }
                            }
                            {
                                if (!jsonObject.has(string2)) break block21;
                            }
                            jsonObject = jsonObject2;
                            string2 = string;
                        }
                        d3 = jsonObject.get(string2).getAsDouble();
                        break block24;
                    }
                    d3 = d5;
                }
                d = d3;
                try {
                    n = Double.isFinite(d);
                    if (callSite == false) break block22;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6322585017376477423L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException3) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)6322585017376477423L, (long)l);
                    }
                }
                {
                    if (n == 0) throw new IllegalArgumentException(string + " out of range");
                }
                n = d == d4 ? 0 : (d < d4 ? -1 : 1);
            }
            try {
                if (callSite == false) break block23;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6322585017376477423L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)6322585017376477423L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException5) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException5, (long)6322585017376477423L, (long)l);
                    }
                }
            }
            {
                if (n < 0) throw new IllegalArgumentException(string + " out of range");
                double d6 = d - d2;
                n = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
            }
        }
        try {
            if (n <= 0) return d;
            throw new IllegalArgumentException(string + " out of range");
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)6322585017376477423L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String b(Object[] objectArray) {
        int n;
        String string;
        long l;
        String string2;
        block22: {
            CallSite callSite;
            block21: {
                int n2;
                block20: {
                    JsonObject jsonObject = (JsonObject)objectArray[0];
                    string2 = (String)objectArray[1];
                    l = (Long)objectArray[2];
                    n2 = (Integer)objectArray[3];
                    l = f ^ l;
                    string = jsonObject.get(string2).getAsString();
                    callSite = ZkmStringPool.a("r", (long)-6232357597783177139L, (long)l);
                    try {
                        n = string.isBlank();
                        if (callSite != false) break block20;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6078038793102988041L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw ZkmStringPool.a("r", (Object)illegalArgumentException2, (long)-6078038793102988041L, (long)l);
                        }
                    }
                    {
                        if (n != 0) throw new IllegalArgumentException("Invalid " + string2);
                    }
                    n = string.length();
                }
                try {
                    if (callSite != false) break block21;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6078038793102988041L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException3) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException3, (long)-6078038793102988041L, (long)l);
                    }
                }
                {
                    if (n > n2) throw new IllegalArgumentException("Invalid " + string2);
                }
                n = string.contains("\n") ? 1 : 0;
            }
            try {
                if (callSite != false) break block22;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6078038793102988041L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException4) {
                    try {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException4, (long)-6078038793102988041L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException5) {
                        throw ZkmStringPool.a("r", (Object)illegalArgumentException5, (long)-6078038793102988041L, (long)l);
                    }
                }
            }
            {
                if (n != 0) throw new IllegalArgumentException("Invalid " + string2);
                n = string.contains("\r") ? 1 : 0;
            }
        }
        try {
            if (n == 0) return string;
            throw new IllegalArgumentException("Invalid " + string2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ZkmStringPool.a("r", (Object)illegalArgumentException, (long)-6078038793102988041L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ JsonElement lambda$register$17(JsonObject var0) {
        block23: {
            block22: {
                var1_1 = StateGuiHelper.f ^ 1186235479421L;
                var3_2 = var1_1 ^ 134142980282529L;
                v0 = new Object[4];
                v0[3] = 80;
                v0[2] = var3_2;
                v0[1] = "name";
                v0[0] = var0;
                var6_3 = StateGuiHelper.b(v0);
                var5_4 = ZkmStringPool.a("r", (long)2809169026762524467L, (long)var1_1);
                try {
                    v1 = var0.has("restore");
                }
                catch (IllegalArgumentException v2) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v2, (long)2654991251624289161L, (long)var1_1);
                    }
                    catch (IllegalArgumentException v3) {
                        try {
                            throw ZkmStringPool.a("r", (Object)v3, (long)2654991251624289161L, (long)var1_1);
                        }
                        catch (IllegalArgumentException v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)2654991251624289161L, (long)var1_1);
                        }
                    }
                }
                {
                    if (!v1) ** GOTO lbl43
                    v5 = var0.get("restore").getAsBoolean();
                }
                if (!v5) ** GOTO lbl43
                var7_5 = (Map)StateGuiHelper.c.get(var6_3);
                try {
                    v6 = var7_5;
                }
                catch (IllegalArgumentException v7) {
                    try {
                        throw ZkmStringPool.a("r", (Object)v7, (long)2654991251624289161L, (long)var1_1);
                    }
                    catch (IllegalArgumentException v8) {
                        throw ZkmStringPool.a("r", (Object)v8, (long)2654991251624289161L, (long)var1_1);
                    }
                }
                {
                    if (v6 != null) break block22;
                    throw new IllegalArgumentException("Unknown checkpoint");
                }
            }
            var7_5.keySet().forEach((Consumer<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$register$18(dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)V)());
            var7_5.forEach((BiConsumer<Module, CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$register$19(dev.boze.client.systems.modules.Module net.minecraft.nbt.CompoundTag ), (Ldev/boze/client/systems/modules/Module;Lnet/minecraft/nbt/CompoundTag;)V)());
            try {
                var7_5.forEach((BiConsumer<Module, CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$register$20(dev.boze.client.systems.modules.Module net.minecraft.nbt.CompoundTag ), (Ldev/boze/client/systems/modules/Module;Lnet/minecraft/nbt/CompoundTag;)V)());
                return new JsonPrimitive(var6_3);
lbl43:
                // 2 sources

                v9 = StateGuiHelper.c.size();
            }
            catch (IllegalArgumentException v10) {
                throw ZkmStringPool.a("r", (Object)v10, (long)2654991251624289161L, (long)var1_1);
            }
            try {
                try {
                    if (v9 < 8) break block23;
                }
                catch (IllegalArgumentException v11) {
                    throw ZkmStringPool.a("r", (Object)v11, (long)2654991251624289161L, (long)var1_1);
                }
                v12 = StateGuiHelper.c.containsKey(var6_3);
            }
            catch (IllegalArgumentException v13) {
                throw ZkmStringPool.a("r", (Object)v13, (long)2654991251624289161L, (long)var1_1);
            }
            try {
                if (!v12) {
                    throw new IllegalStateException("Checkpoint limit reached");
                }
            }
            catch (IllegalArgumentException v14) {
                throw ZkmStringPool.a("r", (Object)v14, (long)2654991251624289161L, (long)var1_1);
            }
        }
        var8_7 = var7_6 = new IdentityHashMap<K, V>();
        ZkmStringPool.a("r", (Object)new Object[0], (long)2861807625285350097L, (long)var1_1).a.forEach((Consumer<Module>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$register$21(java.util.Map dev.boze.client.systems.modules.Module ), (Ldev/boze/client/systems/modules/Module;)V)(var8_7));
        StateGuiHelper.c.put(var6_3, var7_6);
        return new JsonPrimitive(var6_3);
    }

    private static /* synthetic */ void lambda$register$21(Map map, Module module) {
        long l = f ^ 0x4969B54A54C5L;
        long l2 = l ^ 0x8A8D853B8B3L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        map.put(module, ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray, (long)-8720873388966391353L, (long)l).copy());
    }

    private static /* synthetic */ void lambda$register$20(Module module, CompoundTag compoundTag) {
        long l = f ^ 0x6CF2E8099B2L;
        long l2 = l ^ 0x76251A820950L;
        Object[] objectArray = new Object[2];
        objectArray[1] = compoundTag.getBooleanOr("State", false);
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray, (long)5282957401443200189L, (long)l);
    }

    private static /* synthetic */ void lambda$register$19(Module module, CompoundTag compoundTag) {
        long l = f ^ 0x9D7EA315847L;
        CompoundTag compoundTag2 = compoundTag.copy();
        compoundTag2.putBoolean("State", false);
        ZkmStringPool.a("\u00fd", (Object)module, (Object)compoundTag2, (long)-8472042421429783656L, (long)l);
    }

    private static /* synthetic */ void lambda$register$18(Module module) {
        long l = f ^ 0x278714D3F1B0L;
        long l2 = l ^ 0x576D20D16152L;
        Object[] objectArray = new Object[2];
        objectArray[1] = false;
        objectArray[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)module, (Object)objectArray, (long)2401250433857848511L, (long)l);
    }

    static {
        f = 107276411656159L;
        i = new HashMap(13);
        a = Minecraft.getInstance();
        b = new IdentityHashMap();
        c = new HashMap();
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

