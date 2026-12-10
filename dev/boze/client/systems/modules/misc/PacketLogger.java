/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AllWhitelistMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.IncomingOutgoingMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.PacketListOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.TeamS2CPacketPacketHelper;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class PacketLogger
extends Module {
    public static final PacketLogger x;
    private static final DateTimeFormatter y;
    public final ModeOption z;
    public final PacketListOption A;
    public final ModeOption B;
    public final PacketListOption C;
    private static final long D;

    private PacketLogger() {
        long l = D ^ 0x683549A585B4L;
        long l2 = l ^ 0x92510CE073EL;
        super("PacketLogger", "Logs packets to the game log.", HudGraphMode.Misc, l2);
        this.z = new ModeOption("Incoming", AllWhitelistMode.All, "Logging mode for incoming packets.\n - Off: Don't log incoming packets\n - All: Log all incoming packets\n - Whitelist: Log only packets in the list\n - Blacklist: Log all packets except those in the list\nUse '.set packetlogger inpackets add <packet>' to add packets\nUse '.set packetlogger inpackets del <packet>' to remove packets\nUse '.set packetlogger inpackets list' to list all packets\n");
        this.A = new PacketListOption("InPackets", "Incoming packets to log/ignore.", IncomingOutgoingMode.INCOMING, () -> {
            AllWhitelistMode allWhitelistMode;
            Enum enum_;
            long l;
            block7: {
                l = D ^ 0x538B0964651FL;
                CallSite callSite = ZkmStringPool.a("r", (long)2407378253854958407L, (long)l);
                
                enum_ = this.z.a();
                allWhitelistMode = AllWhitelistMode.Whitelist;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == allWhitelistMode) return true;
                }
                enum_ = this.z.a();
                allWhitelistMode = AllWhitelistMode.Blacklist;
            }
            
            if (enum_ != allWhitelistMode) return false;
            return true;
        
        });
        this.B = new ModeOption("Outgoing", AllWhitelistMode.All, "Logging mode for outgoing packets.\n - Off: Don't log outgoing packets\n - All: Log all outgoing packets\n - Whitelist: Log only packets in the list\n - Blacklist: Log all packets except those in the list\nUse '.set packetlogger outpackets add <packet>' to add packets\nUse '.set packetlogger outpackets del <packet>' to remove packets\nUse '.set packetlogger outpackets list' to list all packets\n");
        this.C = new PacketListOption("OutPackets", "Outgoing packets to log/ignore.", IncomingOutgoingMode.OUTGOING, () -> {
            AllWhitelistMode allWhitelistMode;
            Enum enum_;
            long l;
            block7: {
                l = D ^ 0x1222D98F7CB6L;
                CallSite callSite = ZkmStringPool.a("r", (long)4089823086045395694L, (long)l);
                
                enum_ = this.B.a();
                allWhitelistMode = AllWhitelistMode.Whitelist;
                if (callSite == null) break block7;
            
                {
                    if (enum_ == allWhitelistMode) return true;
                }
                enum_ = this.B.a();
                allWhitelistMode = AllWhitelistMode.Blacklist;
            }
            
            if (enum_ != allWhitelistMode) return false;
            return true;
        
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        block6: {
            PacketLogger packetLogger;
            long l;
            long l2;
            block5: {
                long l3 = l2 = D ^ 0x6B9A5B2077F1L;
                l = l3 ^ 0x273A15C29C00L;
                long l4 = l3 ^ 0x32B89FEBDD79L;
                CallSite callSite = ZkmStringPool.a("r", (long)3712797694897582505L, (long)l2);
                
                packetLogger = this;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l4;
                    objectArray[2] = moduleState11.c.getClass();
                    objectArray[1] = this.C;
                    objectArray[0] = (AllWhitelistMode)this.B.a();
                    if (ZkmStringPool.a("\u00fd", (Object)packetLogger, (Object)objectArray, (long)3514480293560453107L, (long)l2) == false) break block6;
                }
                packetLogger = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = "Outgoing";
            objectArray[0] = moduleState11.c;
            ZkmStringPool.a("\u00fd", (Object)packetLogger, (Object)objectArray, (long)3610813055441449690L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState10 moduleState10) {
        block6: {
            PacketLogger packetLogger;
            long l;
            long l2;
            block5: {
                long l3 = l2 = D ^ 0x5B0D413DB4CEL;
                l = l3 ^ 0x17AD0FDF5F3FL;
                long l4 = l3 ^ 0x22F85F61E46L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1100653736530824554L, (long)l2);
                
                packetLogger = this;
                if (callSite == null) break block5;
            
                {
                    Object[] objectArray = new Object[4];
                    objectArray[3] = l4;
                    objectArray[2] = moduleState10.c.getClass();
                    objectArray[1] = this.A;
                    objectArray[0] = (AllWhitelistMode)this.z.a();
                    if (ZkmStringPool.a("\u00fd", (Object)packetLogger, (Object)objectArray, (long)-866167069239556916L, (long)l2) == false) break block6;
                }
                packetLogger = this;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = "Incoming";
            objectArray[0] = moduleState10.c;
            ZkmStringPool.a("\u00fd", (Object)packetLogger, (Object)objectArray, (long)-1070977373300330011L, (long)l2);
        }
    }

    /*
     * Exception decompiling
     */
    private boolean a(Object[] var1_1) {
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] var1_1) {
        block21: {
            var3_2 = (Packet)var1_1[0];
            var2_3 = (String)var1_1[1];
            var4_4 = (Long)var1_1[2];
            var4_4 = PacketLogger.D ^ var4_4;
            var8_6 = var7_5 = var3_2.getClass();
            var6_7 = ZkmStringPool.a("r", (long)-1386914930374955281L, (long)var4_4);
            var9_8 = TeamS2CPacketPacketHelper.a(var8_6);
            v0 = var9_8;
            {
                catch (IllegalAccessException v1) {
                    throw ZkmStringPool.a("r", (Object)v1, (long)-1289426891143504256L, (long)var4_4);
                }
                ** try [egrp 1[TRYBLOCK] [3 : 68->93)] { 
lbl15:
                // 1 sources

                if (v0 != null) break block21;
                v2 = var7_5.getSimpleName();
            }
lbl18:
            // 1 sources

            catch (IllegalAccessException v3) {
                throw ZkmStringPool.a("r", (Object)v3, (long)-1289426891143504256L, (long)var4_4);
            }
            var9_8 = v2;
        }
        var10_9 = new StringBuilder();
        var10_9.append("[").append(LocalDateTime.now().format(PacketLogger.y)).append("<UNRESOLVED_ZKM_STRING:dev/boze/client/mM.a>");
        var10_9.append("[").append(var2_3).append("<UNRESOLVED_ZKM_STRING:dev/boze/client/mM.a>");
        var10_9.append(var9_8);
        var11_10 = true;
        block16: for (var12_11 = var7_5; var12_11 != Object.class; var12_11 = var12_11.getSuperclass()) {
            var13_12 = var12_11.getDeclaredFields();
            var14_13 = var13_12.length;
            try {
                v4 = 0;
            }
            catch (IllegalAccessException v5) {
                throw ZkmStringPool.a("r", (Object)v5, (long)-1289426891143504256L, (long)var4_4);
            }
            var15_14 = v4;
            block17: while (true) {
                v6 = ++var15_14;
                while (v6 < var14_13) {
                    var16_15 = var13_12[var15_14];
                    try {
                        v6 = (int)Modifier.isStatic(var16_15.getModifiers());
                        if (var4_4 <= 0L) continue;
                    }
                    catch (IllegalAccessException v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-1289426891143504256L, (long)var4_4);
                    }
                    if (v6 != 0) continue block17;
                    var16_15.setAccessible(true);
                    try {
                        block23: {
                            block22: {
                                var17_16 = var16_15.get(var3_2);
                                if (var4_4 < 0L) break block22;
                                v8 = var11_10;
                                {
                                    catch (IllegalAccessException v9) {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)-1289426891143504256L, (long)var4_4);
                                    }
                                    ** try [egrp 6[TRYBLOCK] [12 : 282->312)] { 
lbl60:
                                    // 1 sources

                                    if (v8) {
                                        var10_9.append(" ");
                                        v10 = false;
                                    }
                                    ** GOTO lbl73
                                }
lbl66:
                                // 1 sources

                                catch (IllegalAccessException v11) {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)-1289426891143504256L, (long)var4_4);
                                }
                                var11_10 = v10;
                            }
                            try {
                                if (var4_4 <= 0L) continue block17;
                                break block23;
lbl73:
                                // 1 sources

                                var10_9.append("<UNRESOLVED_ZKM_STRING:dev/boze/client/mM.a>");
                            }
                            catch (IllegalAccessException v12) {
                                throw ZkmStringPool.a("r", (Object)v12, (long)-1289426891143504256L, (long)var4_4);
                            }
                        }
                        var10_9.append(var16_15.getName()).append("=").append(var17_16);
                    }
                    catch (IllegalAccessException var17_17) {
                        // empty catch block
                    }
                    continue block17;
                }
                if (var4_4 >= 0L) continue block16;
            }
        }
        System.out.println(var10_9.toString());
        if (var4_4 >= 0L) {
            // empty if block
        }
    }

    static {
        D = 25112871977798L;
        x = new PacketLogger();
        y = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    }

    private static String b(byte[] byArray) {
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

