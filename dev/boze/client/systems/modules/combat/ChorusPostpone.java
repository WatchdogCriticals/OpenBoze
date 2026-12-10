/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundLoginPacket
 *  net.minecraft.network.protocol.game.ClientboundRespawnPacket
 *  net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ItemHelper;
import dev.boze.client.utils.RemotePlayerSubclass;
import dev.boze.client.utils.data.SingletonHolder5;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ChorusPostpone
extends Module {
    public static final ChorusPostpone x;
    private final KeybindSetting y;
    private final ToggleOption z;
    private final ToggleOption A;
    private int B;
    private volatile boolean C;
    private boolean D;
    private volatile boolean E;
    private final Queue F;
    private RemotePlayerSubclass G;
    private static final long H;
    private static final Map K;
    private static final long L;

    public ChorusPostpone() {
        long l = H ^ 0x50677FA2712L;
        long l2 = l ^ 0x3A0F42E3DBACL;
        super("ChorusPostpone", "Delay chorus teleports", HudGraphMode.Combat, l2);
        this.y = new KeybindSetting("Bind", ClientComponent113.b(new Object[]{(int)L}), "Bind to teleport");
        this.z = new ToggleOption("ItemSwap", false, "Teleport when you swap items");
        this.A = new ToggleOption("Render", true, "Render server-side position");
        this.F = new LinkedList();
    }

    @Override
    public String b(Object[] objectArray) {
        String string;
        block4: {
            block3: {
                long l = (Long)objectArray[0];
                
                int n = this.C;
                if (l > 0L) {
                    if (n == 0) break block3;
                    n = 19267;
                }
                string = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lq.b>";
                break block4;
            
            }
            string = "";
        }
        return string;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.C = false;
        this.E = false;
        this.F.clear();
        this.G = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block12: {
            long l;
            long l2;
            block13: {
                ChorusPostpone chorusPostpone;
                long l3 = l2 = H ^ 0x3C4F42D23CF2L;
                long l4 = l3 ^ 0x66D288E6CD00L;
                long l5 = l3 ^ 0x28CC25FECD98L;
                l = l3 ^ 0x59E5060EBEA8L;
                CallSite callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l2);
                
                if (callSite != null) break block12;
            
                {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l5;
                    if (!ClientComponent80.a(objectArray)) break block13;
                    chorusPostpone = this;
                }
                if (chorusPostpone.C) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)497456172732780537L, (long)l2);
                }
            }
            this.E = false;
            this.F.clear();
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)389908120324897794L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState11 moduleState11) {
        block16: {
            block18: {
                boolean bl;
                ServerboundAcceptTeleportationPacket serverboundAcceptTeleportationPacket;
                CallSite callSite;
                long l;
                block17: {
                    Packet packet;
                    block15: {
                        l = H ^ 0x6D5F149972E8L;
                        Packet packet2 = moduleState11.c;
                        callSite = ZkmStringPool.a("r", (long)5401685987763642534L, (long)l);
                        
                        packet = packet2;
                        if (callSite != null) break block15;
                    
                        {
                            if (!(packet instanceof ServerboundAcceptTeleportationPacket)) break block16;
                        }
                        packet = packet2;
                    }
                    serverboundAcceptTeleportationPacket = (ServerboundAcceptTeleportationPacket)packet;
                    
                    bl = this.C;
                    if (callSite != null) break block17;
                
                    {
                        if (!bl) break block16;
                    }
                    bl = this.D;
                }
                
                if (callSite != null) break block18;
            
                {
                    if (bl) break block16;
                }
                bl = this.F.add(serverboundAcceptTeleportationPacket);
            }
            moduleState11.a(new Object[0]);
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
        block9: {
            block8: {
                long l = H ^ 0x6AE7464446B2L;
                CallSite callSite = ZkmStringPool.a("r", (long)9127850250667971836L, (long)l);
                
                if (callSite != null) break block8;
            
                {
                    if (!(moduleState10.c instanceof ClientboundRespawnPacket) && !(moduleState10.c instanceof ClientboundLoginPacket)) break block9;
                }
                this.C = false;
            }
            this.E = true;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(KeyRepeatState keyRepeatState) {
        block6: {
            ChorusPostpone chorusPostpone;
            long l;
            long l2;
            block5: {
                long l3 = l2 = H ^ 0x4BDF12A1D399L;
                l = l3 ^ 0x1142D895226BL;
                long l4 = l3 ^ 0x452EE7AE98B7L;
                CallSite callSite = ZkmStringPool.a("r", (long)-1475067101304340009L, (long)l2);
                
                chorusPostpone = this;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = keyRepeatState.d;
                    objectArray[1] = true;
                    objectArray[0] = l4;
                    if (!chorusPostpone.y.a(new Object[0]).b(objectArray)) break block6;
                }
                chorusPostpone = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)chorusPostpone, (Object)objectArray, (long)-1617876038083944302L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ModuleState moduleState) {
        block6: {
            ChorusPostpone chorusPostpone;
            long l;
            long l2;
            block5: {
                long l3 = l2 = H ^ 0x287A04AAB540L;
                l = l3 ^ 0x72E7CE9E44B2L;
                long l4 = l3 ^ 0x268BF1A5FE6EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-8259916261599172850L, (long)l2);
                
                chorusPostpone = this;
                if (callSite != null) break block5;
            
                {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = moduleState.d;
                    objectArray[1] = false;
                    objectArray[0] = l4;
                    if (!chorusPostpone.y.a(new Object[0]).b(objectArray)) break block6;
                }
                chorusPostpone = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)chorusPostpone, (Object)objectArray, (long)-8118505831921056181L, (long)l2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        ChorusPostpone chorusPostpone;
        int n;
        long l;
        long l2;
        block27: {
            CallSite callSite;
            block26: {
                block24: {
                    block25: {
                        long l3;
                        block23: {
                            long l4 = l2 = H ^ 0x4A549A62CAEDL;
                            l = l4 ^ 0x10C950563B1FL;
                            long l5 = l4 ^ 0x5ED7FD4E3B87L;
                            l3 = l4 ^ 0x6920781350CBL;
                            callSite = ZkmStringPool.a("r", (long)-940263024350930781L, (long)l2);
                            
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l5;
                            n = ClientComponent80.a(objectArray);
                            if (callSite != null) break block23;
                            if (n == 0) {
                                return;
                            }
                        
                            n = this.E;
                        }
                        
                        if (callSite != null) break block24;
                    
                        {
                            if (n == 0) break block25;
                        }
                        this.E = false;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l3;
                        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-865198039430274104L, (long)l2);
                    }
                    n = this.C;
                }
                
                if (callSite != null) break block26;
            
                {
                    if (n == 0) return;
                }
                n = this.z.a().booleanValue();
            }
            
            if (callSite != null) break block27;
        
            {
                if (n == 0) return;
                n = this.B;
            }
        }
        
        if (n == ChorusPostpone.l.player.getInventory().getSelectedSlot()) return;
        chorusPostpone = this;
    
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        ZkmStringPool.a("\u00fd", (Object)chorusPostpone, (Object)objectArray, (long)-1083071887830877722L, (long)l2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ItemHelper itemHelper) {
        block13: {
            ChorusPostpone chorusPostpone;
            long l;
            long l2;
            block16: {
                boolean bl;
                CallSite callSite;
                block14: {
                    block15: {
                        block12: {
                            l2 = H ^ 0x1B3106331433L;
                            l = l2 ^ 0x81114138B73L;
                            callSite = ZkmStringPool.a("r", (long)3183432127571101309L, (long)l2);
                            
                            bl = itemHelper.b.getItem().equals(Items.CHORUS_FRUIT);
                            if (callSite != null) break block12;
                        
                            {
                                if (!bl) break block13;
                            }
                            bl = this.C;
                        }
                        
                        if (callSite != null) break block14;
                        if (bl) break block15;
                    
                        bl = true;
                        break block14;
                    }
                    bl = false;
                }
                boolean bl2 = bl;
                
                this.C = true;
                chorusPostpone = this;
                if (callSite != null) break block16;
            
                {
                    chorusPostpone.B = ChorusPostpone.l.player.getInventory().getSelectedSlot();
                    if (!bl2) break block13;
                }
                chorusPostpone = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ZkmStringPool.a("\u00fd", (Object)chorusPostpone, (Object)objectArray, (long)3248264850617742668L, (long)l2);
        }
    }

    private void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l2 = (l = H ^ l) ^ 0x77F9E94A4EDAL;
            this.D = true;
            CallSite callSite = ZkmStringPool.a("r", (long)-819976439190987058L, (long)l);
            block2: while (!this.F.isEmpty()) {
                
                ChorusPostpone.l.getConnection().send((Packet)this.F.poll());
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == null) continue block2;
                } while (l <= 0L);
                break;
            
            }
            this.C = false;
            this.D = false;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l2;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-785010334950388624L, (long)l);
        }
    }

    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = H ^ l) ^ 0xE10C10F250EL;
        this.C = false;
        this.F.clear();
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7003259412366170204L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block7: {
            boolean bl;
            long l;
            int n;
            int n2;
            int n3;
            long l2;
            block6: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = H ^ l2;
                long l4 = l3 ^ 0x4F6D12AE5358L;
                long l5 = l3 ^ 0x77F6E43E9E9DL;
                n3 = (int)(l5 >>> 32);
                n2 = (int)(l5 << 32 >>> 48);
                n = (int)(l5 << 48 >>> 48);
                l = l3 ^ 0x3E44315E2068L;
                CallSite callSite = ZkmStringPool.a("r", (long)-7337328647830720388L, (long)l2);
                
                bl = this.A.a();
                if (callSite != null) break block6;
            
                {
                    if (!bl) break block7;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l4;
                bl = ClientComponent80.a(objectArray2);
            }
            if (bl) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7230145473656266046L, (long)l2);
                this.G = new RemotePlayerSubclass(n3, (Player)ChorusPostpone.l.player, n2, ChorusPostpone.l.player.getGameProfile().name(), 20.0f, (char)n, true);
                this.G.c(new Object[0]);
                return;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        block6: {
            RemotePlayerSubclass remotePlayerSubclass;
            block5: {
                long l = (Long)objectArray[0];
                l = H ^ l;
                CallSite callSite = ZkmStringPool.a("r", (long)-8703517499947438746L, (long)l);
                
                remotePlayerSubclass = this.G;
                if (callSite != null) break block5;
            
                {
                    if (remotePlayerSubclass == null) break block6;
                }
                remotePlayerSubclass = this.G;
            }
            remotePlayerSubclass.d();
            this.G = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        H = 80051339148658L;
        K = new HashMap(13);
        long l = H ^ 0x68BDA23F79D9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1923845163405076857L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                L = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ChorusPostpone();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

