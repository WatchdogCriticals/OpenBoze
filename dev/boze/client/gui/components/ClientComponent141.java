/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.advancements.AdvancementsScreen
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket
 *  net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket$Action
 *  net.minecraft.resources.Identifier
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent88;
import dev.boze.client.systems.modules.misc.FastLatency;
import dev.boze.client.utils.PlayerHelper2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.ModuleState10;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket;
import net.minecraft.resources.Identifier;

public class ClientComponent141
implements MinecraftAccessor {
    public static final ClientComponent141 a;
    public int b;
    public final Identifier[] c = new Identifier[]{Identifier.parse((String)"minecraft:story/root"), Identifier.parse((String)"minecraft:recipes/root"), Identifier.parse((String)"minecraft:nether/root"), Identifier.parse((String)"minecraft:adventure/root"), Identifier.parse((String)"minecraft:end/root"), Identifier.parse((String)"minecraft:husbandry/root")};
    public final long[] d = new long[6];
    public int e = 0;
    public boolean f = false;
    private static final long g;
    private static final Map j;

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(ModuleState10 var1_1) {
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PlayerHelper2 var1_1) {
        block37: {
            block36: {
                var2_2 = ClientComponent141.g ^ 30447230823449L;
                var4_3 = var2_2 ^ 24910965795474L;
                var6_4 = ZkmStringPool.a("r", (long)6450429622788151530L, (long)var2_2);
                
                v0 = ZkmStringPool.a("\u00fd", (Object)FastLatency.x, (Object)new Object[0], (long)6452129399927828503L, (long)var2_2);
            
                {
                    if (v0 == false) ** GOTO lbl50
                    v4 = ClientComponent141.l.gui.screen() instanceof AdvancementsScreen;
                }
                
                if (!v4) {
                }
                ** GOTO lbl50
            
                {
                    if (this.f) break block36;
                }
                ClientComponent141.l.player.connection.send((Packet)new ServerboundSeenAdvancementsPacket(ServerboundSeenAdvancementsPacket.Action.OPENED_TAB, Identifier.parse((String)"minecraft:abc")));
                this.f = true;
            }
            
            ClientComponent141.l.player.connection.send((Packet)new ServerboundSeenAdvancementsPacket(ServerboundSeenAdvancementsPacket.Action.OPENED_TAB, this.c[this.e]));
            this.d[this.e] = System.currentTimeMillis();
            v8 = ++this.e;
        
            
            if (v8 != 6) return;
            v10 = this;
        
            
            v10.e = 0;
            return;
lbl50:
            // 2 sources

            v12 = ClientComponent141.l;
        
            
            v14 = v12.getCurrentServer();
        
            {
                if (v14 == null) break block37;
            }
            
            v17 = ClientComponent141.l.getCurrentServer().ip;
        
            {
                if (v17 == null) break block37;
            }
            v20 = ClientComponent141.l.getCurrentServer().ip;
            
            if (v20.contains("2b2t.org")) {
                return;
            }
        
        }
        v22 = new Object[2];
        v22[1] = var4_3;
        v22[0] = ClientComponent141.l.player;
        this.b = ClientComponent88.b(v22);
    }

    static {
        g = 122137553793804L;
        j = new HashMap(13);
        a = new ClientComponent141();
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

