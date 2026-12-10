/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.screens.DeathScreen
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.SilentAltMode;
import dev.boze.client.gui.components.ClientComponent107;
import dev.boze.client.gui.components.ClientComponent118;
import dev.boze.client.gui.components.ClientComponent140;
import dev.boze.client.gui.components.ClientComponent149;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.PacketComponent2;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.Value0Setting;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.LongState16;
import dev.boze.client.utils.state.ModuleState12;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoPilot
extends Module {
    public static final AutoPilot x;
    public final ToggleOption y;
    public final ToggleOption z;
    public final SliderOption A;
    public final Value0Setting B;
    private final LongState16 C;
    private boolean D;
    private static final long E;
    private static final Map H;

    public AutoPilot() {
        long l;
        long l2 = l = E ^ 0x109C0E43C05CL;
        long l3 = l2 ^ 0x7169C8812004L;
        long l4 = l2 ^ 0xAC03383047L;
        super("AutoPilot", "Elytra auto pilot", HudGraphMode.Movement, l4);
        this.y = new ToggleOption("Predict", false, "Predict (only use in 1.12 chunks)", BaritoneBlockHelper::a);
        this.z = new ToggleOption("Conserve", false, "Conserve fireworks", BaritoneBlockHelper::a);
        this.A = new SliderOption("BaritoneSpeed", 1.2, 0.001, 2.0, 0.001, "Firework speed for baritone", () -> {
            boolean bl;
            block6: {
                block5: {
                    CallSite callSite;
                    long l;
                    block4: {
                        l = E ^ 0x2CB326D387C4L;
                        callSite = ZkmStringPool.a("r", (long)-5729199723939766387L, (long)l);
                        
                        bl = this.z.a();
                        if (callSite == null) break block4;
                        if (!bl) break block5;
                    
                        bl = BaritoneBlockHelper.a();
                    }
                    
                    if (callSite == null) break block6;
                    if (!bl) break block5;
                
                    bl = true;
                    break block6;
                }
                bl = false;
            }
            return bl;
        }, this.z, l3);
        this.B = new Value0Setting("HeightBounds", new int[]{200, 380}, 100, 500, 10, "Y-level to stay within for overworld bound");
        this.C = new LongState16();
        this.D = false;
        this.z.f(new Object[]{bl -> {
            boolean bl2;
            long l;
            long l2;
            block7: {
                long l3 = l2 = E ^ 0x62ED397181F3L;
                long l4 = l3 ^ 0x2DAD91D89E13L;
                l = l3 ^ 0x64303FA72331L;
                CallSite callSite = ZkmStringPool.a("r", (long)-5311286117114324550L, (long)l2);
                
                bl2 = BaritoneBlockHelper.a();
                if (callSite == null) break block7;
            
                {
                    if (!bl2) return;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = (boolean)bl;
                objectArray[0] = l4;
                BaritoneBlockHelper.bf(objectArray);
                bl2 = bl;
            }
            
            if (bl2) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = 1.2;
            objectArray[0] = l;
            BaritoneBlockHelper.ca(objectArray);
            return;
        
        }});
        this.A.f(new Object[]{d -> {
            long l;
            block9: {
                boolean bl;
                CallSite callSite;
                long l2;
                block8: {
                    l2 = E ^ 0x6E942B60FFBAL;
                    l = l2 ^ 0x68492DB65D78L;
                    callSite = ZkmStringPool.a("r", (long)-4034230123627632653L, (long)l2);
                    
                    bl = BaritoneBlockHelper.a();
                    if (callSite == null) break block8;
                    if (!bl) {
                        return;
                    }
                
                    bl = this.z.a();
                }
                
                if (!bl) break block9;
            
                {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = (double)d;
                    objectArray[0] = l;
                    BaritoneBlockHelper.ca(objectArray);
                    if (callSite != null) return;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = 1.2;
            objectArray[0] = l;
            BaritoneBlockHelper.ca(objectArray);
        }});
        this.y.f(new Object[]{bl -> {
            block6: {
                boolean bl2;
                long l;
                block5: {
                    long l2 = E ^ 0x31BC9329A74BL;
                    l = l2 ^ 0x741290073A1L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-8002098038678487294L, (long)l2);
                    
                    bl2 = BaritoneBlockHelper.a();
                    if (callSite == null) break block5;
                
                    {
                        if (!bl2) break block6;
                    }
                    bl2 = bl;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = bl2;
                BaritoneBlockHelper.bk(objectArray);
            }
        }});
    }

    @Override
    public void l() {
        long l = E ^ 0x13767AB03057L;
        long l2 = l ^ 0x78922142BE42L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        ClientComponent149.a(objectArray);
        this.D = false;
    }

    @EventHandler
    public void a(SingletonHolder5 singletonHolder5) {
        boolean bl;
        long l;
        block3: {
            block4: {
                long l2;
                long l3 = l2 = E ^ 0x11C0045951ABL;
                long l4 = l3 ^ 0x2A7A5B17AC64L;
                l = l3 ^ 0x59DDDC02C54DL;
                CallSite callSite = ZkmStringPool.a("r", (long)7355211928496966114L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                bl = ClientComponent80.a(objectArray);
                if (callSite == null) break block3;
                if (bl) break block4;
            
                return;
            }
            bl = AutoPilot.l.level.dimension().identifier().getPath().equals("the_nether");
        }
        if (!bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ClientComponent149.d(objectArray);
        }
    }

    @EventHandler
    public void a(RenderHelper renderHelper) {
        boolean bl;
        long l;
        block3: {
            block4: {
                long l2;
                long l3 = l2 = E ^ 0x774B8058BBE2L;
                l = l3 ^ 0x250143B77E20L;
                long l4 = l3 ^ 0x4CF1DF16462DL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8332907479641431125L, (long)l2);
                
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                bl = ClientComponent80.a(objectArray);
                if (callSite == null) break block3;
                if (bl) break block4;
            
                return;
            }
            bl = AutoPilot.l.level.dimension().identifier().getPath().equals("the_nether");
        }
        if (!bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ClientComponent149.c(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 var1_1) {
        block43: {
            block41: {
                block40: {
                    block42: {
                        block39: {
                            v0 = var2_2 = AutoPilot.E ^ 61853613663621L;
                            v1 = v0 ^ 107508116975841L;
                            var4_3 = (int)(v1 >>> 32);
                            var5_4 = (int)(v1 << 32 >>> 48);
                            var6_5 = (int)(v1 << 48 >>> 48);
                            var7_6 = v0 ^ 10592118167150L;
                            var9_7 = v0 ^ 91977502791288L;
                            var11_8 = v0 ^ 88182505545046L;
                            var13_9 = v0 ^ 72139659962754L;
                            var15_10 = v0 ^ 70809631900215L;
                            var17_11 = v0 ^ 97934021222122L;
                            var19_12 = v0 ^ 76757393391468L;
                            var21_13 = ZkmStringPool.a("r", (long)-7909200800126730804L, (long)var2_2);
                            
                            if (var1_1.b == SequentialVanillaMode.Sequential) break block39;
                        
                            {
                                v5 = this.D;
                                if (!v5) break block39;
                            }
                            v6 = new Object[1];
                            v6[0] = var11_8;
                            
                            
                            if (ClientComponent107.b(v6)) break block39;
                        
                            v8 = new Object[2];
                            v8[1] = 500.0;
                            v8[0] = var15_10;
                            v9 = this.C.a(v8);
                        
                            if (v9) break block42;
                        }
                        return;
                    }
                    
                    v11 = AutoPilot.l.player.getMainHandItem().getItem();
                    v12 = Items.FIREWORK_ROCKET;
                
                    {
                        if (v11 != v12) ** GOTO lbl-1000
                    }
                    AutoPilot.l.gameMode.useItem((Player)AutoPilot.l.player, InteractionHand.MAIN_HAND);
                    AutoPilot.l.player.swing(InteractionHand.MAIN_HAND);
                    break block43;
lbl-1000:
                    // 1 sources

                    {
                        v17 = AutoPilot.l.player.getOffhandItem().getItem();
                    }
                    
                    if (v17 != Items.FIREWORK_ROCKET) break block40;
                    AutoPilot.l.gameMode.useItem((Player)AutoPilot.l.player, InteractionHand.OFF_HAND);
                    v18 = AutoPilot.l.player;
                
                    v18.swing(InteractionHand.OFF_HAND);
                    break block43;
                }
                v20 = new Object[4];
                v20[3] = (int)((char)var6_5);
                v20[2] = var5_4;
                v20[1] = var4_3;
                v20[0] = (Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onInteract$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/world/item/ItemStack;)Z)();
                var22_14 = ClientComponent118.c(v20);
                
                v21 = var22_14;
            
                {
                    if (v21 != -1) break block41;
                }
                v24 = new Object[2];
                v24[1] = var9_7;
                v24[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v24, (long)-7936332638723923016L, (long)var2_2);
                v25 = new Object[4];
                v25[3] = new Object[0];
                v25[2] = "No fireworks, disabling";
                v25[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-7829144321471659719L, (long)var2_2);
                v25[0] = var17_11;
                ChatImpl.g(v25);
                return;
            }
            
            v26 = new Object[5];
            v26[4] = var22_14;
            v26[3] = var13_9;
            v26[2] = SilentAltMode.Silent;
            v26[1] = 600;
            v26[0] = this;
            v27 = PacketComponent2.f(v26);
        
            
            if (!v27) {
                v29 = new Object[2];
                v29[1] = var9_7;
                v29[0] = false;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v29, (long)-7936332638723923016L, (long)var2_2);
                v30 = new Object[4];
                v30[3] = new Object[0];
                v30[2] = "Failed to swap to fireworks, disabling";
                v30[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)-7829144321471659719L, (long)var2_2);
                v30[0] = var17_11;
                ChatImpl.g(v30);
                return;
            }
        
            v32 = new Object[2];
            v32[1] = var7_6;
            v32[0] = InteractionHand.MAIN_HAND;
            ClientComponent140.a(v32);
            AutoPilot.l.player.swing(InteractionHand.MAIN_HAND);
            v33 = new Object[2];
            v33[1] = var19_12;
            v33[0] = this;
            PacketComponent2.i(v33);
        }
        this.D = false;
        this.C.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(ModuleState12 moduleState12) {
        long l;
        block5: {
            long l2 = E ^ 0x3A52E8E5AA7BL;
            l = l2 ^ 0x51B6B317246EL;
            CallSite callSite = ZkmStringPool.a("r", (long)-7078851755605495246L, (long)l2);
            
            if (callSite == null) return;
        
            if (moduleState12.d instanceof DeathScreen) break block5;
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ClientComponent149.a(objectArray);
    }

    public void a(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[0];
        this.D = bl;
    }

    private static /* synthetic */ boolean lambda$onInteract$0(ItemStack itemStack) {
        boolean bl;
        long l = E ^ 0x392D1F7844CEL;
        
        bl = itemStack.getItem() == Items.FIREWORK_ROCKET;
    
        return bl;
    }

    static {
        E = 114312161014231L;
        H = new HashMap(13);
        x = new AutoPilot();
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

