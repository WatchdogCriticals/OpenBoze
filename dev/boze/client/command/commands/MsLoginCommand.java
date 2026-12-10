/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.command.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.AccountsUuidHelper;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.XstsTokenNetworkHelper;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public class MsLoginCommand
extends ClientComponent4 {
    private static final long f = 29882304823629L;
    private static final Map i = new HashMap(13);

    public MsLoginCommand() {
        super("mslogin", "MsLogin", "Copy a Microsoft login URL to clipboard (for when Java can't open a browser) and add the account on completion", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            block5: {
                String string2;
                long l;
                block6: {
                    long l2;
                    long l3 = l2 = f ^ 0x2B7F38496E75L;
                    long l4 = l3 ^ 0x4FB5BC376F3EL;
                    int n = (int)(l4 >>> 48);
                    int n2 = (int)(l4 << 16 >>> 48);
                    int n3 = (int)(l4 << 32 >>> 32);
                    long l5 = l3 ^ 0x571F98FD7BC6L;
                    l = l3 ^ 0x541C7B12AC1CL;
                    Object[] objectArray = new Object[4];
                    objectArray[3] = string -> {
                        AccountsUuidHelper accountsUuidHelper;
                        block5: {
                            long l = f ^ 0x683102A5CDE9L;
                            long l2 = l ^ 0x1451A211D85AL;
                            CallSite callSite = ZkmStringPool.a("r", (long)-3869199897331035393L, (long)l);
                            
                            if (callSite != false) return;
                        
                            {
                                if (string != null) break block5;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = l2;
                            objectArray[1] = new Object[0];
                            objectArray[0] = "Microsoft login failed.";
                            this.f(objectArray);
                            return;
                        }
                        AccountsUuidHelper accountsUuidHelper2 = accountsUuidHelper = new AccountsUuidHelper((String)string);
                        MsLoginCommand msLoginCommand = this;
                        BozeTaskHelper.b(new Object[]{() -> msLoginCommand.lambda$build$2(accountsUuidHelper2)});
                    };
                    objectArray[2] = n3;
                    objectArray[1] = (int)((char)n2);
                    objectArray[0] = (int)((char)n);
                    string2 = XstsTokenNetworkHelper.b(objectArray);
                    CallSite callSite = ZkmStringPool.a("r", (long)7725962318095474001L, (long)l2);
                    
                    if (callSite == false) break block5;
                
                    {
                        if (string2 != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l5;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Unable to start Microsoft login. Another login may already be active; check the log.";
                    this.f(objectArray2);
                    return 1;
                }
                GLFW.glfwSetClipboardString((long)l.getWindow().handle(), (CharSequence)string2);
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Microsoft login URL copied to clipboard. Open it in your browser to continue.";
                this.d(objectArray);
            }
            return 1;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$build$2(AccountsUuidHelper var1_1) {
        block7: {
            v0 = var2_2 = MsLoginCommand.f ^ 134285459877655L;
            var4_3 = v0 ^ 102451901679807L;
            var6_4 = v0 ^ 45808568323584L;
            var8_5 = v0 ^ 5783282101630L;
            var10_6 = v0 ^ 6877947001508L;
            var12_7 = v0 ^ 92158593999830L;
            var14_8 = ZkmStringPool.a("r", (long)7544590549473079297L, (long)var2_2);
            
            if (var14_8 != false) break block7;
        
            {
                v3 = new Object[1];
                v3[0] = var6_4;
                if (!var1_1.b(v3)) ** GOTO lbl41
            }
            ZkmStringPool.a("r", (Object)new Object[0], (long)7754860907546130073L, (long)var2_2).b(new Object[]{var1_1});
            v4 = new Object[1];
            v4[0] = var12_7;
            v5 = new Object[4];
            v5[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)7754860907546130073L, (long)var2_2).a(v4);
            v5[2] = "accounts";
            v5[1] = Bootstrap.c;
            v5[0] = var4_3;
            GETFileHelper.e(v5);
            v6 = new Object[3];
            v6[2] = var8_5;
            v6[1] = new Object[]{var1_1.a()};
            v6[0] = "Account (highlight)%s(default) added.";
            this.d(v6);
        }
        
        if (var14_8 == false) return;
lbl41:
        // 2 sources

        v7 = new Object[3];
        v7[2] = var10_6;
        v7[1] = new Object[0];
        v7[0] = "Failed to fetch account info.";
        this.f(v7);
        return;
    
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

