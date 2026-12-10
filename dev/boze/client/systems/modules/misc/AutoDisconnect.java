/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.common.ClientboundDisconnectPacket
 *  net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ArmorCrystalMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.LogOutMacroMode;
import dev.boze.client.gui.components.ClientComponent103;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting3;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.misc.AutoReconnect;
import dev.boze.client.utils.PlayerHelper2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AutoDisconnect
extends Module {
    public static final AutoDisconnect x;
    private final ToggleOption y;
    private final ToggleOption z;
    private final SliderOption A;
    private final ModeOption B;
    private final ToggleOption C;
    private final ValueSetting3 D;
    private final ValueSetting9 E;
    private final ToggleOption F;
    private final ToggleOption G;
    private final ToggleOption H;
    private final ToggleOption I;
    private final ValueSetting2 J;
    private final ToggleOption K;
    private final ModeOption L;
    private final ToggleOption M;
    private final ValueSetting2 N;
    private final ToggleOption O;
    private final ValueSetting2 P;
    private static final long Q;
    private static final Map T;

    public AutoDisconnect() {
        long l;
        long l2 = l = Q ^ 0x615C9EB5026AL;
        long l3 = l2 ^ 0x10170F9FD2FCL;
        long l4 = l2 ^ 0x22A620A547D3L;
        long l5 = l2 ^ 0x994F85B46DEL;
        int n = (int)(l5 >>> 32);
        int n2 = (int)(l5 << 32 >>> 48);
        int n3 = (int)(l5 << 48 >>> 48);
        super("AutoDisconnect", "Automatically log out when at risk of dying", HudGraphMode.Misc, l4);
        this.y = new ToggleOption("AutoDisable", true, "Auto disable after disconnecting");
        this.z = new ToggleOption("DisableReconnect", false, "Disable AutoReconnect when auto-disconnecting\nWon't reconnect back into danger\n");
        this.A = new SliderOption("ReconnectDelay", 0.0, 0.0, 600.0, 1.0, "Extra delay (seconds) added on top of AutoReconnect's delay\nApplied when auto-disconnecting\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = Q ^ 0x3F9578EC951BL;
                    CallSite callSite = ZkmStringPool.a("r", (long)1612278980574270576L, (long)l);
                    
                    bl = this.z.a();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.B = new ModeOption("Mode", LogOutMacroMode.LogOut, "Mode of disconnection\n - LogOut: Disconnect normally\n - Macro: Run a macro\n - Both: Run a macro, then disconnect normally\n");
        this.C = new ToggleOption("Exploit", true, "Disconnect quicker using exploit", () -> {
            boolean bl;
            long l = Q ^ 0x27FD8AB0AAF3L;
            
            bl = this.B.a() != LogOutMacroMode.Macro;
        
            return bl;
        });
        this.D = new ValueSetting3("Macro", "Macro to run before disconnecting", () -> {
            boolean bl;
            long l = Q ^ 0x162A8C9D572DL;
            
            bl = this.B.a() != LogOutMacroMode.LogOut;
        
            return bl;
        });
        this.E = new ValueSetting9("Health", 10.0f, -0.5f, 22.0f, 0.1f, "Health at which to disconnect");
        this.F = new ToggleOption("Crystals", false, "Disconnect when lethal crystals are nearby");
        this.G = new ToggleOption("Beds", false, "Disconnect when lethal beds are nearby\nOnly scans in dimensions where beds explode (non-overworld)\n");
        this.H = new ToggleOption("Anchors", false, "Disconnect when lethal charged respawn anchors are nearby\nOnly scans in dimensions where anchors explode (non-nether)\n");
        this.I = new ToggleOption("Creepers", false, "Disconnect when creepers are nearby");
        this.J = new ValueSetting2(n, (short)n2, "Range", 6, (char)n3, 1, 32, 1, "Range for creepers", this.I);
        this.K = new ToggleOption("Players", false, "Disconnect when un-friended players are nearby");
        this.L = new ModeOption("Filter", ArmorCrystalMode.Off, "Filter players by armor/crystals\n - Off: No filter\n - Armor: Only players with armor\n - Crystal: Only players holding crystals\n - Or: Players with armor OR holding crystals\n - Both: Players with armor AND holding crystals\n", l3, (OptionBase)this.K);
        this.M = new ToggleOption("Totems", false, "Disconnect when at or below a totem count\n(Doesn't apply to Waypoints)\n");
        this.N = new ValueSetting2("TotemCount", 1, 0, 10, 1, "Totem count threshold", this.M::a);
        this.O = new ToggleOption("Waypoints", false, "Disconnect when waypoints are nearby");
        this.P = new ValueSetting2(n, (short)n2, "Range", 10, (char)n3, 5, 250, 5, "Range for waypoints", this.O);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(PlayerHelper2 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [106[CATCHBLOCK]], but top level block is 8[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        Item item;
        Item item2;
        int n;
        block12: {
            ItemStack itemStack;
            long l = (Long)objectArray[0];
            l = Q ^ l;
            n = 0;
            CallSite callSite = ZkmStringPool.a("r", (long)8671362264837667449L, (long)l);
            int n2 = 0;
            block5: while (n2 < 0) {
                itemStack = AutoDisconnect.l.player.getInventory().getItem(n2);
                do {
                    CallSite callSite2;
                    block10: {
                        block11: {
                            ItemStack itemStack2 = itemStack;
                            
                            callSite2 = callSite;
                            if (l < 0L) break block10;
                            if (callSite2 == null) break block11;
                        
                            {
                                item2 = itemStack2.getItem();
                                item = Items.TOTEM_OF_UNDYING;
                                if (callSite == null) break block12;
                            }
                            if (item2 == item) {
                                n += itemStack2.getCount();
                            }
                            ++n2;
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block5;
                    itemStack = AutoDisconnect.l.player.getOffhandItem();
                } while (l <= 0L);
            }
            item2 = itemStack.getItem();
            item = Items.TOTEM_OF_UNDYING;
        }
        if (item2 == item) {
            n += AutoDisconnect.l.player.getOffhandItem().getCount();
        }
        return n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block40: {
            long l;
            String string;
            block39: {
                block38: {
                    boolean bl;
                    LogOutMacroMode logOutMacroMode;
                    Enum enum_;
                    long l2;
                    block37: {
                        AutoDisconnect autoDisconnect;
                        LogOutMacroMode logOutMacroMode2;
                        Enum enum_2;
                        long l3;
                        long l4;
                        long l5;
                        block36: {
                            AutoDisconnect autoDisconnect2;
                            string = (String)objectArray[0];
                            l = (Long)objectArray[1];
                            long l6 = l = Q ^ l;
                            l2 = l6 ^ 0x5E45F6330352L;
                            l5 = l6 ^ 0x5DDF6027F31AL;
                            l4 = l6 ^ 0x24CC2DDA04B0L;
                            l3 = l6 ^ 0x728CEDEE589AL;
                            CallSite callSite = ZkmStringPool.a("r", (long)453085431719478374L, (long)l);
                            
                            autoDisconnect2 = this;
                        
                            {
                                if (!autoDisconnect2.y.a().booleanValue()) break block36;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l2;
                            objectArray2[0] = false;
                            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)357603382121674386L, (long)l);
                        }
                        
                        enum_2 = this.B.a();
                        logOutMacroMode2 = LogOutMacroMode.LogOut;
                    
                        {
                            if (enum_2 == logOutMacroMode2) break block37;
                            autoDisconnect = this;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l5;
                        if (!autoDisconnect.D.b(objectArray3).isEmpty()) {
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l4;
                            ClientComponent103 clientComponent103 = this.D.a(objectArray4);
                            
                            if (clientComponent103 != null) {
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l3;
                                clientComponent103.a(objectArray5);
                            }
                        
                        }
                    }
                    
                    enum_ = this.B.a();
                    logOutMacroMode = LogOutMacroMode.Macro;
                
                    if (enum_ == logOutMacroMode) break block40;
                    
                    bl = this.z.a();
                
                    {
                        if (!bl) break block38;
                    }
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l2;
                    objectArray6[0] = false;
                    ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)objectArray6, (long)357603382121674386L, (long)l);
                    break block39;
                }
                
                
                if (ZkmStringPool.a("\u00fd", (Object)AutoReconnect.x, (Object)new Object[0], (long)569625576585113210L, (long)l) == false) break block39;
            
                AutoReconnect.A = AutoReconnect.x.y.a(new Object[0]) + this.A.a(new Object[0]);
            
            }
            
            if (this.C.a().booleanValue()) {
                AutoDisconnect.l.player.connection.send((Packet)new ServerboundSetCarriedItemPacket(1000));
            }
        
            AutoDisconnect.l.player.connection.handleDisconnect(new ClientboundDisconnectPacket((Component)ZkmStringPool.a("r", (Object)string, (long)402544518502438139L, (long)l)));
        }
    }

    static {
        Q = 57440568312949L;
        T = new HashMap(13);
        x = new AutoDisconnect();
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

