/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.client.multiplayer.PlayerInfo
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.IrcUsernameCryptoHelper;
import dev.boze.client.utils.UserAgentFileHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;

public class OnlineCommand
extends ClientComponent4 {
    private static final long f = 115955585403679L;
    private static final Map i = new HashMap(13);

    public OnlineCommand() {
        super("online", "Online", "Shows online Boze players", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            long l2;
            block9: {
                boolean bl;
                long l3 = l2 = f ^ 0x78394699F8AAL;
                long l4 = l3 ^ 0x74950AF8F043L;
                l = l3 ^ 0x750182927091L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5209256472048664100L, (long)l2);
                
                bl = UserAgentFileHelper.a();
            
                {
                    if (bl) break block9;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l4;
                objectArray[1] = new Object[0];
                objectArray[0] = "IRC not enabled, unable to show online players";
                this.e(objectArray);
                return 1;
            }
            int n = 0;
            Iterator iterator = l.getConnection().getOnlinePlayers().iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Boze users in render distance: " + n;
                    this.d(objectArray);
                    return 1;
                }
                PlayerInfo playerInfo = (PlayerInfo)iterator.next();
                
                if (!IrcUsernameCryptoHelper.a.a(new Object[]{playerInfo.getProfile().id().toString()})) continue;
            
                ++n;
            }
        });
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

