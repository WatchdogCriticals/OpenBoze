/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundAttackPacket
 *  net.minecraft.network.protocol.game.ServerboundInteractPacket
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$Pos
 *  net.minecraft.network.protocol.game.ServerboundMovePlayerPacket$PosRot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.MaceItem
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.DoubleMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPStrictMode;
import dev.boze.client.gui.components.ClientComponent110;
import dev.boze.client.gui.components.ClientComponent139;
import dev.boze.client.gui.components.ClientComponent94;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.combat.Aura;
import dev.boze.client.utils.state.ModuleState11;
import dev.boze.client.utils.state.YC2wNbState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class Criticals
extends Module {
    public static Criticals x;
    private final ModeOption y;
    private final ToggleOption z;
    private final ToggleOption A;
    private final ToggleOption B;
    private final ModeOption C;
    private final ToggleOption D;
    private final SliderOption E;
    private final ToggleOption F;
    private boolean G;
    private static final long H;
    private static final Map K;

    public Criticals() {
        long l;
        long l2 = l = H ^ 0x3259BC6C87CCL;
        long l3 = l2 ^ 0x14DB27D81CA2L;
        long l4 = l2 ^ 0x642F2AD1529DL;
        long l5 = l2 ^ 0x64A57E3BA622L;
        long l6 = l2 ^ 0x266A08E2898DL;
        super("Criticals", "Always crit enemies", HudGraphMode.Combat, l6);
        this.y = new ModeOption("Hits", NCPStrictMode.NCP, "Criticals mode\n - Off: Don't crit, this is if you only want to use mace damage\n - NCP: NCP criticals\n - NCPStrict: Strict NCP criticals for NCP Updated\n - Grim: Grim criticals - won't work on all servers\n");
        this.z = new ToggleOption("OnlyStill", true, l4, "Only crit when you're still", (OptionBase)this.y);
        this.A = new ToggleOption("OnlyGround", true, l4, "Only crit when you're on ground\nThis is highly recommended\nIn-air crits won't work on most servers\n", (OptionBase)this.y);
        this.B = new ToggleOption("OnlyAura", false, l4, "Only crit when aura is enabled", (OptionBase)this.y);
        this.C = new ModeOption("OnlyPhased", DoubleMode.Off, "Only crit when phased\n - Off: Don't care about phase\n - On: Only crit when phased\n - Double: Only crit when double phased\n", l3, (OptionBase)this.y);
        this.D = new ToggleOption("Mace", false, "Do mace damage exploit for mace hits");
        this.E = new SliderOption("Height", 0.0, 0.0, 250.0, 0.25, "Height in addition to spoofed jump", l5, this.y);
        this.F = new ToggleOption("PaperClip", false, "Use PaperClip exploit for teleports");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ModuleState11 var1_1) {
        block96: {
            block95: {
                block94: {
                    block93: {
                        block92: {
                            v0 = var2_2 = Criticals.H ^ 117785971175186L;
                            var4_3 = v0 ^ 52845437087301L;
                            var6_4 = v0 ^ 30985425617697L;
                            var8_5 = v0 ^ 134901673787287L;
                            v1 = v0 ^ 7002376000492L;
                            var10_6 = (int)(v1 >>> 32);
                            var11_7 = (int)(v1 << 32 >>> 48);
                            var12_8 = (int)(v1 << 48 >>> 48);
                            var15_9 = var1_1.c;
                            var13_10 = ZkmStringPool.a("r", (long)7346366655371235235L, (long)var2_2);
                            
                            v2 = var15_9;
                        
                            {
                                if (v2 instanceof ServerboundAttackPacket == false) return;
                            }
                            var14_11 = (ServerboundAttackPacket)var15_9;
                            
                            v5 = this.D.a();
                        
                            {
                                if (!v5) ** GOTO lbl71
                                v9 = Criticals.l.player.getMainHandItem().getItem() instanceof MaceItem;
                            }
                            
                            if (v9) {
                            }
                            ** GOTO lbl71
                        
                            {
                                if (!Criticals.l.player.isFallFlying()) break block92;
                                return;
                            }
                        }
                        
                        v12 = new Object[4];
                        v12[3] = (int)((short)var12_8);
                        v12[2] = var11_7;
                        v12[1] = var10_6;
                        v12[0] = 0.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v12, (long)7329183424788010494L, (long)var2_2);
                        v13 = new Object[4];
                        v13[3] = (int)((short)var12_8);
                        v13[2] = var11_7;
                        v13[1] = var10_6;
                        v13[0] = 1.501 + this.E.a(new Object[0]);
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v13, (long)7329183424788010494L, (long)var2_2);
                        v14 = new Object[4];
                        v14[3] = (int)((short)var12_8);
                        v14[2] = var11_7;
                        v14[1] = var10_6;
                        v14[0] = 0.0;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)v14, (long)7329183424788010494L, (long)var2_2);
                        return;
lbl71:
                        // 2 sources

                        v15 = Criticals.l;
                    
                        
                        v17 = v15.level;
                    
                        {
                            if (v17 == null) return;
                        }
                        
                        if (Criticals.l.level.getEntity((int)ZkmStringPool.a("\u00fd", (Object)var14_11, (long)7308925807192028120L, (long)var2_2)) instanceof LivingEntity == false) return;
                    
                        {
                            if (this.y.a() == NCPStrictMode.Off) return;
                            ** if (Criticals.l.player.onGround()) goto lbl107
                        }
lbl-1000:
                        // 1 sources

                        {
                            if (this.A.a() != false) return;
                        }
lbl107:
                        // 2 sources

                        
                        
                        if (Criticals.l.player.isInLava() != false) return;
                    
                        v27 = Criticals.l.player.isUnderWater();
                    
                        
                        
                        if (v27 != false) return;
                    
                        v30 = this.z.a();
                    
                        
                        
                        if (!v30) break block93;
                    
                    
                        {
                            v35 = new Object[1];
                            v35[0] = var8_5;
                            v36 = ClientComponent94.k(v35);
                        }
                        if (v36) {
                            return;
                        }
                    }
                    
                    v37 = this.B.a();
                
                    
                    if (!v37) break block94;
                
                    {
                        if (ZkmStringPool.a("\u00fd", (Object)Aura.x, (Object)new Object[0], (long)7350136213470269341L, (long)var2_2) != false) break block94;
                        return;
                    }
                }
                
                v41 = this.C.a();
                v42 = DoubleMode.On;
            
                {
                    if (v41 != v42) break block95;
                    v46 = new Object[1];
                    v46[0] = var6_4;
                    if (ClientComponent139.b(v46)) break block95;
                    return;
                }
            }
            
            v47 = this.C.a();
            v48 = DoubleMode.Double;
        
            
            if (v47 != v48) break block96;
        
            {
                v52 = new Object[1];
                v52[0] = var4_3;
                ** if (ClientComponent139.a((Object[])v52)) goto lbl199
            }
lbl198:
            // 1 sources

            return;
        }
        switch (((NCPStrictMode)this.y.a()).ordinal()) {
            case 3: {
                var15_9 = (ClientPlayerEntityAccessor)Criticals.l.player;
                var16_12 = var15_9.getLastXClient();
                var18_13 = var15_9.getLastYClient();
                var20_14 = var15_9.getLastZClient();
                var22_15 = var15_9.getLastYawClient();
                var23_16 = var15_9.getLastPitchClient();
                Criticals.l.getConnection().send((Packet)new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13, var20_14, var22_15, var23_16, true, Criticals.l.player.horizontalCollision));
                Criticals.l.getConnection().send((Packet)new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13 + 0.0625, var20_14, var22_15, var23_16, false, Criticals.l.player.horizontalCollision));
                Criticals.l.getConnection().send((Packet)new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13 + 0.045, var20_14, var22_15, var23_16, false, Criticals.l.player.horizontalCollision));
                return;
            }
            case 1: {
                
                v53 = new Object[4];
                v53[3] = (int)((short)var12_8);
                v53[2] = var11_7;
                v53[1] = var10_6;
                v53[0] = 0.0625;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v53, (long)7329183424788010494L, (long)var2_2);
                v54 = new Object[4];
                v54[3] = (int)((short)var12_8);
                v54[2] = var11_7;
                v54[1] = var10_6;
                v54[0] = 0.0;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)v54, (long)7329183424788010494L, (long)var2_2);
                return;
            
            }
        }
        {
            if (Criticals.l.level.getBlockState(Criticals.l.player.blockPosition()).getBlock() == Blocks.COBWEB) return;
        }
        v57 = new Object[4];
        v57[3] = (int)((short)var12_8);
        v57[2] = var11_7;
        v57[1] = var10_6;
        v57[0] = 1.1000000199601345E-7;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v57, (long)7329183424788010494L, (long)var2_2);
        v58 = new Object[4];
        v58[3] = (int)((short)var12_8);
        v58[2] = var11_7;
        v58[1] = var10_6;
        v58[0] = 9.99999993922529E-9;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)v58, (long)7329183424788010494L, (long)var2_2);
        this.G = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(YC2wNbState yC2wNbState) {
        boolean bl;
        int n;
        int n2;
        int n3;
        long l;
        block7: {
            l = H ^ 0x6923753DA00L;
            long l2 = l ^ 0x6BEC478926FEL;
            n3 = (int)(l2 >>> 32);
            n2 = (int)(l2 << 32 >>> 48);
            n = (int)(l2 << 48 >>> 48);
            CallSite callSite = ZkmStringPool.a("r", (long)1216504333508950705L, (long)l);
            
            bl = this.G;
            if (callSite != null) break block7;
        
            {
                if (!bl) return;
            }
            bl = yC2wNbState.c instanceof ServerboundInteractPacket;
        }
        
        if (!bl) return;
        this.G = false;
        Object[] objectArray = new Object[4];
        objectArray[3] = (int)((short)n);
        objectArray[2] = n2;
        objectArray[1] = n3;
        objectArray[0] = 0.0;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1199101870648385772L, (long)l);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block9: {
            double d;
            double d2;
            double d3;
            block8: {
                CallSite callSite;
                block7: {
                    double d4 = (Double)objectArray[0];
                    int n = (Integer)objectArray[1];
                    int n2 = (Integer)objectArray[2];
                    int n3 = (Integer)objectArray[3];
                    long l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ H;
                    long l2 = l ^ 0x3976EC60F66FL;
                    d3 = Criticals.l.player.getX();
                    d2 = Criticals.l.player.getY() + d4;
                    callSite = ZkmStringPool.a("r", (long)-463048162182245438L, (long)l);
                    d = Criticals.l.player.getZ();
                    
                    if (callSite != null) break block7;
                
                    {
                        if (!this.F.a().booleanValue()) break block8;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l2;
                    objectArray2[0] = new Vec3(d3, d2, d);
                    ClientComponent110.c(objectArray2);
                }
                if (callSite == null) break block9;
            }
            ServerboundMovePlayerPacket.Pos pos = new ServerboundMovePlayerPacket.Pos(d3, d2, d, false, Criticals.l.player.horizontalCollision);
            Criticals.l.player.connection.send((Packet)pos);
        }
    }

    static {
        H = 109903485456269L;
        K = new HashMap(13);
        x = new Criticals();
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

