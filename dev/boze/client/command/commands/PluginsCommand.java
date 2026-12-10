/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.data.SingletonHolder7;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState10;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;

public class PluginsCommand
extends ClientComponent4 {
    private final LongState16 f = new LongState16();
    private static final long g = 122466926045639L;
    private static final Map k = new HashMap(13);

    public PluginsCommand() {
        super("plugins", "Plugins", "Reveals server plugins by requesting command suggestions\nSome servers may block/flag this\n", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l = g ^ 0x31A863FA6ECDL;
            long l2 = l ^ 0x3A84A914042EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = new Object[0];
            objectArray[0] = "Requesting suggestions...";
            this.d(objectArray);
            Bootstrap.d.subscribe(this);
            PluginsCommand.l.player.connection.send((Packet)new ServerboundCommandSuggestionPacket(0, "/"));
            this.f.a(new Object[0]);
            return 1;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder7 singletonHolder7) {
        block6: {
            PluginsCommand pluginsCommand;
            long l;
            block5: {
                long l2;
                long l3 = l2 = g ^ 0x159B98E078C3L;
                l = l3 ^ 0x1DB4B1E1C5FAL;
                long l4 = l3 ^ 0x652906E08761L;
                CallSite callSite = ZkmStringPool.a("r", (long)-2887406782191562913L, (long)l2);
                
                pluginsCommand = this;
                if (callSite != false) break block5;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 5000.0;
                    objectArray[0] = l4;
                    if (!pluginsCommand.f.a(objectArray)) break block6;
                }
                pluginsCommand = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Request timed out";
            pluginsCommand.f(objectArray);
            Bootstrap.d.unsubscribe(this);
        }
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(ModuleState10 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private /* synthetic */ void lambda$onReadPacket$0(String string) {
        long l = g ^ 0x28ABA9605794L;
        long l2 = l ^ 0x2387638E3D77L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l2;
        objectArray[1] = new Object[]{string};
        objectArray[0] = " - (highlight)%s";
        this.d(objectArray);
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

