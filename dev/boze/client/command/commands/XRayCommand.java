/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  net.minecraft.commands.SharedSuggestionProvider
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.boze.client.command.arguments.ArgumentTypeImpl4;
import dev.boze.client.command.arguments.ArgumentTypeImpl5;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.systems.modules.render.XRay;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class XRayCommand
extends ClientComponent4 {
    private static final Map f;
    private static final long g;

    public XRayCommand() {
        super("xray", "XRay", "Manage XRay blocks", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = ArgumentTypeImpl4.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(XRayCommand.a(objectArray2).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x6E78D6A5178AL;
            long l3 = l2 ^ 0x21C961462AF2L;
            long l4 = l2 ^ 0x30C51820FE11L;
            long l5 = l2 ^ 0x62F09A347993L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl4.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l4;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)4530075868716283245L, (long)l));
                this.d(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l5;
                objectArray3[0] = ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)4530075868716283245L, (long)l);
                XRay.x.y.h(objectArray3);
                XRay.x.y.a();
                XRayCommand.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l3;
                objectArray[0] = "Block not found!";
                ChatImpl.h(objectArray);
                return 0;
            }
        })));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ArgumentTypeImpl5.a(new Object[]{XRay.x.y});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(XRayCommand.a(objectArray3).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x3BEE714CD75CL;
            long l3 = l2 ^ 0x6553BFC93EC7L;
            long l4 = l2 ^ 0x66505C26E91DL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "block";
                objectArray[0] = commandContext;
                Block block = ArgumentTypeImpl5.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l3;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + (String)((Object)ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-141786873561418309L, (long)l));
                this.d(objectArray2);
                XRay.x.y.i(new Object[]{ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)-141786873561418309L, (long)l)});
                XRay.x.y.a();
                XRayCommand.l.levelExtractor.allChanged();
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "Block not found!";
                this.f(objectArray);
                return 0;
            }
        })));
        literalArgumentBuilder.then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).executes(commandContext -> {
            long l;
            long l2 = l = g ^ 0x23FF3DF76BF2L;
            long l3 = l2 ^ 0x7D42F3728269L;
            long l4 = l2 ^ 0x7CC2F85EDFCL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l3;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + XRay.x.y.a(new Object[0]).size();
            this.d(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = XRay.x.y.a(new Object[0]).stream().map(block -> {
                long l = g ^ 0x6857AAD47032L;
                return ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)6441860708859007701L, (long)l);
            }).toList();
            ChatImpl.l(objectArray2);
            return 1;
        }));
        literalArgumentBuilder.then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).executes(commandContext -> {
            long l = g ^ 0x330B6A91D8F2L;
            long l2 = l ^ 0x6DB6A4143169L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            this.d(objectArray);
            XRay.x.y.b(new Object[0]);
            XRayCommand.l.levelExtractor.allChanged();
            return 1;
        }));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = StringArgumentType.word();
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.word();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(XRayCommand.a(objectArray4).suggests(XRayCommand::a).executes(commandContext -> {
            long l = g ^ 0x35D3172376A8L;
            long l2 = l ^ 0x15B853794383L;
            Object[] objectArray = new Object[3];
            objectArray[2] = true;
            objectArray[1] = l2;
            objectArray[0] = StringArgumentType.getString((CommandContext)commandContext, (String)"name");
            return this.a(objectArray);
        })))).then(XRayCommand.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fA.c>"}).then(XRayCommand.a(objectArray5).suggests(XRayCommand::a).executes(commandContext -> {
            long l = g ^ 0x7A7A1CDB0F3FL;
            long l2 = l ^ 0x5A1158813A14L;
            Object[] objectArray = new Object[3];
            objectArray[2] = false;
            objectArray[1] = l2;
            objectArray[0] = StringArgumentType.getString((CommandContext)commandContext, (String)"name");
            return this.a(objectArray);
        }))));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        String string;
        XRayCommand xRayCommand;
        Block[] blockArray;
        long l;
        long l2;
        boolean bl;
        long l3;
        String string2;
        block17: {
            string2 = (String)objectArray[0];
            l3 = (Long)objectArray[1];
            bl = (Boolean)objectArray[2];
            long l4 = l3 = g ^ l3;
            long l5 = l4 ^ 0x472660C421D5L;
            l2 = l4 ^ 0x4425832BF60FL;
            l = l4 ^ 0x1610013F718DL;
            blockArray = (Block[])f.get(string2.toLowerCase(Locale.ROOT));
            CallSite callSite = ZkmStringPool.a("r", (long)3542980450095662914L, (long)l3);
            
            
            if (blockArray != null) break block17;
        
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l5;
            objectArray2[1] = new Object[0];
            objectArray2[0] = "Unknown category: " + string2 + " (try " + String.join((CharSequence)", ", f.keySet()) + ")";
            this.f(objectArray2);
            return 0;
        
        }
        int n = 0;
        for (Block block : blockArray) {
            block19: {
                CallSite callSite;
                block18: {
                    boolean bl2;
                    callSite = ZkmStringPool.a("\u00fd", (Object)block.getName(), (long)3945264190224874867L, (long)l3);
                    
                    
                    bl2 = bl;
                
                
                    {
                        if (!bl2) break block18;
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l;
                        objectArray3[0] = callSite;
                        if (!XRay.x.y.h(objectArray3)) continue;
                        break block19;
                    }
                }
                if (!XRay.x.y.i(new Object[]{callSite})) continue;
            }
            ++n;
        }
        
        XRay.x.y.a();
        XRayCommand.l.levelExtractor.allChanged();
        xRayCommand = this;
        string = bl ? "Added " : "Removed ";
    
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = l2;
        objectArray4[1] = new Object[0];
        objectArray4[0] = string + n + " block(s) from category " + string2.toLowerCase(Locale.ROOT);
        xRayCommand.d(objectArray4);
        return 1;
    }

    private static CompletableFuture a(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
        return SharedSuggestionProvider.suggest(f.keySet(), (SuggestionsBuilder)suggestionsBuilder);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                XRayCommand.g = 64815518460607L;
                var20 = XRayCommand.g ^ 78206256938673L;
                var1_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var20 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var20 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new long[17];
                var4_4 = 0;
                var5_5 = "\u00c4n\u00be\u00d2\u00ac\u008b\u009b\u00cd\u00df*\u00d3\u001d\u00bbR\u00bd7Z\u008d9\u00fe@Z\u0098\u00b5uX7rr\u00d2\\k\"\u0083\u00cf@\u0096\u00f1F\u00042:Z6xZ\u00ba9\u000fYM\u00e8qH\u00e2\u008dKf\u00fa\u0000Hm\u0094\u0004\u00b6Np\u007f\u00b9\u0012\u00ff\u00dc,\u00d3\n\u00ecf2\u00e52I\u000e\u00c4<\u001ei\u0018A\u00a1/\u009a\u00a7k\u00d6\u00f3Q\u00d9\u00ad\u00180\u0014\u0005\t\u00c1*\u0002\u0015X\u00a80\u001e\u00d4?\u00c0\u00176\u00d8b\u00ea\u00df";
                var6_6 = "\u00c4n\u00be\u00d2\u00ac\u008b\u009b\u00cd\u00df*\u00d3\u001d\u00bbR\u00bd7Z\u008d9\u00fe@Z\u0098\u00b5uX7rr\u00d2\\k\"\u0083\u00cf@\u0096\u00f1F\u00042:Z6xZ\u00ba9\u000fYM\u00e8qH\u00e2\u008dKf\u00fa\u0000Hm\u0094\u0004\u00b6Np\u007f\u00b9\u0012\u00ff\u00dc,\u00d3\n\u00ecf2\u00e52I\u000e\u00c4<\u001ei\u0018A\u00a1/\u009a\u00a7k\u00d6\u00f3Q\u00d9\u00ad\u00180\u0014\u0005\t\u00c1*\u0002\u0015X\u00a80\u001e\u00d4?\u00c0\u00176\u00d8b\u00ea\u00df".length();
                var3_7 = 0;
                while (true) {
                    var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                    v3 = var0_3;
                    v4 = var4_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) ** continue;
                    var5_5 = "\u00bb\u00f3Q<\u00dd\u001e!\u001a\u00e8\u0089t\u00eeC.Q\u0005";
                    var6_6 = "\u00bb\u00f3Q<\u00dd\u001e!\u001a\u00e8\u0089t\u00eeC.Q\u0005".length();
                    var3_7 = 0;
                    while (true) {
                        var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                        v3 = var0_3;
                        v4 = var4_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl38:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var1_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl51:
                // 1 sources

                ** continue;
            }
        }
        XRayCommand.f = new LinkedHashMap<K, V>();
        v8 = new Block[(int)var0_3[5]];
        v8[0] = Blocks.COAL_ORE;
        v8[1] = Blocks.DEEPSLATE_COAL_ORE;
        v8[2] = Blocks.COPPER_ORE;
        v8[3] = Blocks.DEEPSLATE_COPPER_ORE;
        v8[4] = Blocks.IRON_ORE;
        v8[5] = Blocks.DEEPSLATE_IRON_ORE;
        v8[(int)var0_3[3]] = Blocks.GOLD_ORE;
        v8[(int)var0_3[16]] = Blocks.DEEPSLATE_GOLD_ORE;
        v8[(int)var0_3[8]] = Blocks.REDSTONE_ORE;
        v8[(int)var0_3[1]] = Blocks.DEEPSLATE_REDSTONE_ORE;
        v8[(int)var0_3[11]] = Blocks.LAPIS_ORE;
        v8[(int)var0_3[6]] = Blocks.DEEPSLATE_LAPIS_ORE;
        v8[(int)var0_3[10]] = Blocks.DIAMOND_ORE;
        v8[(int)var0_3[12]] = Blocks.DEEPSLATE_DIAMOND_ORE;
        v8[(int)var0_3[7]] = Blocks.EMERALD_ORE;
        v8[(int)var0_3[0]] = Blocks.DEEPSLATE_EMERALD_ORE;
        v8[(int)var0_3[9]] = Blocks.NETHER_GOLD_ORE;
        v8[(int)var0_3[4]] = Blocks.NETHER_QUARTZ_ORE;
        v8[(int)var0_3[14]] = Blocks.ANCIENT_DEBRIS;
        XRayCommand.f.put("ores", v8);
        v9 = new Block[(int)var0_3[15]];
        v9[0] = Blocks.DIAMOND_ORE;
        v9[1] = Blocks.DEEPSLATE_DIAMOND_ORE;
        v9[2] = Blocks.EMERALD_ORE;
        v9[3] = Blocks.DEEPSLATE_EMERALD_ORE;
        v9[4] = Blocks.GOLD_ORE;
        v9[5] = Blocks.DEEPSLATE_GOLD_ORE;
        v9[(int)var0_3[2]] = Blocks.NETHER_GOLD_ORE;
        v9[(int)var0_3[13]] = Blocks.ANCIENT_DEBRIS;
        XRayCommand.f.put("valuables", v9);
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

