/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.core.component.DataComponents
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.alchemy.PotionContents
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.enums.YellowRedMode;
import dev.boze.client.gui.components.ClientComponent120;
import dev.boze.client.gui.components.ClientComponent144;
import dev.boze.client.gui.components.ClientComponent145;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.gui.components.ClientComponent80;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SelfBow
extends Module {
    public static final SelfBow x;
    private final ToggleOption y;
    private final ModeOption z;
    private final SliderOption A;
    private final ToggleOption B;
    private final ToggleOption C;
    private final ToggleOption D;
    private final ToggleOption E;
    private final List F;
    private int G;
    private Runnable H;
    private static final long I;
    private static final Map L;

    public SelfBow() {
        long l = I ^ 0x7CEC0DEA28C5L;
        long l2 = l ^ 0x69BA3ACB4A29L;
        super("SelfBow", "Shoot yourself", HudGraphMode.Combat, l2);
        this.y = new ToggleOption("MultiTask", false, "Shoot yourself even if you're already using an item");
        this.z = new ModeOption("Mode", NCPGrimMode4.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.A = new SliderOption("Progress", 0.2, 0.1, 0.5, 0.01, "Min progress to shoot yourself");
        this.B = new ToggleOption("Swiftness", true, "Shoot yourself with swiftness arrows");
        this.C = new ToggleOption("Strength", true, "Shoot yourself with strength arrows");
        this.D = new ToggleOption("Regeneration", true, "Shoot yourself with regeneration arrows");
        this.E = new ToggleOption("IgnoreEffects", false, "Shoot yourself even if you already have the effect");
        this.F = new ArrayList();
        this.H = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        CallSite callSite;
        int n;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        block55: {
            int n2;
            CallSite callSite3;
            long l4;
            long l5;
            long l6;
            block54: {
                block53: {
                    l3 = (Long)objectArray[0];
                    long l7 = l3;
                    l6 = l7 ^ 0x50FD08892BF2L;
                    l5 = l7 ^ 0x288D2387FEB3L;
                    long l8 = l7 ^ 0x6DC56EF633CEL;
                    long l9 = l7 ^ 0x6431B5985320L;
                    l2 = l7 ^ 0x604DB2BEEF98L;
                    l4 = l7 ^ 0x491C0401FEBDL;
                    l = l7 ^ 0x6EDEC0082882L;
                    CallSite callSite4 = ZkmStringPool.a("r", (long)-379796809992056598L, (long)l3);
                    
                    
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l8;
                    if (!ClientComponent80.a(objectArray2)) break block53;
                
                
                    {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l9;
                        objectArray3[0] = (boolean)this.y.a();
                        if (ZkmStringPool.a("r", (Object)objectArray3, (long)-540004640604396283L, (long)l3) == false) break block54;
                    }
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l5;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray4, (long)-431489584630601287L, (long)l3);
                return;
            }
            this.G = -1;
            this.H = null;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l6;
            callSite2 = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)-543199837903773178L, (long)l3);
            
            callSite3 = callSite2;
            n2 = -1;
        
            {
                if (callSite3 != n2) break block55;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l4;
            objectArray6[0] = new ClientComponent144((String)((Object)ZkmStringPool.a("\u00fd", (Object)this, (long)-514214624431101251L, (long)l3)), "Bow not found", GuiIcon.WARNING, YellowRedMode.Yellow);
            ClientComponent145.a(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l5;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray7, (long)-431489584630601287L, (long)l3);
            return;
        }
        
        SelfBow.l.options.keyUse.setDown(false);
        SelfBow.l.gameMode.releaseUsingItem((Player)SelfBow.l.player);
        n = SelfBow.l.player.getInventory().getSelectedSlot();
        callSite = callSite2;
    
        
        if (n != callSite) {
            this.G = SelfBow.l.player.getInventory().getSelectedSlot();
            SelfBow.l.player.getInventory().setSelectedSlot((int)callSite2);
            ((ClientPlayerInteractionManagerAccessor)SelfBow.l.gameMode).callEnsureHasSentCarriedItem();
        }
    
        this.F.clear();
        ArrayList<Holder> arrayList = new ArrayList<Holder>();
        int n3 = SelfBow.l.player.getInventory().getContainerSize();
        while (n3 > 0) {
            block57: {
                Holder holder;
                block58: {
                    Iterator iterator;
                    Item item;
                    block56: {
                        
                        if (n3 != SelfBow.l.player.getInventory().getSelectedSlot()) break block56;
                        break block57;
                    
                    }
                    ItemStack itemStack = SelfBow.l.player.getInventory().getItem(n3);
                    
                    item = itemStack.getItem();
                
                    {
                        if (item != Items.TIPPED_ARROW) break block57;
                    }
                    Iterator iterator2 = ((PotionContents)itemStack.get(DataComponents.POTION_CONTENTS)).getAllEffects().iterator();
                    
                    iterator = iterator2;
                
                    {
                        if (!iterator.hasNext()) break block57;
                    }
                    holder = ((MobEffectInstance)iterator2.next()).getEffect();
                    
                    
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = holder;
                    objectArray8[0] = l;
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-289246670077479399L, (long)l3) == false) break block57;
                
                
                    {
                        if (arrayList.contains(holder)) break block57;
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = holder;
                    objectArray9[0] = l2;
                    
                    
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray9, (long)-363206649434605924L, (long)l3) == false) break block58;
                
                
                    {
                        boolean bl = this.E.a();
                        if (!bl) break block57;
                    }
                }
                arrayList.add(holder);
                this.F.add(n3);
            }
            --n3;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] objectArray) {
        Holder holder;
        Holder holder2;
        long l;
        block14: {
            Holder holder3;
            block15: {
                CallSite callSite;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        holder3 = (Holder)objectArray[1];
                        l = I ^ l;
                        callSite = ZkmStringPool.a("r", (long)8149470920571509576L, (long)l);
                        
                        holder2 = holder3;
                        holder = MobEffects.SPEED;
                        if (callSite != null) break block12;
                    
                        if (holder2 != holder) break block13;
                        return this.B.a();
                    }
                    holder2 = holder3;
                    holder = MobEffects.STRENGTH;
                }
                
                if (l <= 0L || callSite != null) break block14;
            
                if (holder2 != holder) break block15;
                return this.C.a();
            }
            holder2 = holder3;
            holder = MobEffects.REGENERATION;
        }
        
        if (holder2 != holder) return false;
        return this.D.a();
    
    }

    private boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Holder holder = (Holder)objectArray[1];
        l = I ^ l;
        Iterator iterator = SelfBow.l.player.getActiveEffects().iterator();
        CallSite callSite = ZkmStringPool.a("r", (long)-5331503241782059950L, (long)l);
        while (iterator.hasNext()) {
            MobEffectInstance mobEffectInstance = (MobEffectInstance)iterator.next();
            
            if (mobEffectInstance.getEffect() == holder) {
                return true;
            }
        
            if (callSite == null) continue;
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        int n;
        long l;
        block7: {
            l = I ^ 0x161040EAA2A0L;
            long l2 = l ^ 0x28CC25FECD98L;
            CallSite callSite = ZkmStringPool.a("r", (long)354928783256465084L, (long)l);
            
            Object[] objectArray = new Object[1];
            objectArray[0] = l2;
            n = ClientComponent80.a(objectArray);
            if (callSite != null) break block7;
        
            {
                if (n == 0) return;
            }
            n = this.G;
        }
        
        if (n == -1) return;
        SelfBow.l.player.getInventory().setSelectedSlot(this.G);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=68)
    public void a(ClientComponent5 clientComponent5) {
        double d;
        double d2;
        long l;
        block32: {
            boolean bl;
            long l2;
            long l3;
            block31: {
                long l4;
                block30: {
                    boolean bl2;
                    long l5 = l = I ^ 0x7029E9A23224L;
                    l4 = l5 ^ 0xBBDC1C79061L;
                    l3 = l5 ^ 0x56E435C3BD4BL;
                    long l6 = l5 ^ 0x3DA4ED9F10B2L;
                    l2 = l5 ^ 0xD30FB1F5B1FL;
                    CallSite callSite = ZkmStringPool.a("r", (long)-7752784165420351944L, (long)l);
                    
                    Object[] objectArray = new Object[3];
                    objectArray[2] = true;
                    objectArray[1] = l6;
                    objectArray[0] = (NCPGrimMode4)this.z.a();
                    if (clientComponent5.b(objectArray)) {
                        return;
                    }
                
                    
                    bl2 = this.F.isEmpty();
                
                    
                    if (bl2) break block30;
                
                    {
                        if (SelfBow.l.player.getInventory().getSelectedItem().getItem() == Items.BOW) break block31;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l4;
                ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)-7723346038705125525L, (long)l);
                return;
            }
            boolean bl3 = SelfBow.l.options.keyUse.isDown();
            
            bl = bl3;
        
            {
                if (bl) break block32;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)((Integer)this.F.get(0));
            objectArray[0] = l2;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 9;
            objectArray2[0] = l3;
            ClientComponent120.a(new Object[0]).b(objectArray).b(objectArray2);
            SelfBow.l.options.keyUse.setDown(true);
            return;
        }
        
        
        double d3 = (double)BowItem.getPowerForTime((int)SelfBow.l.player.getTicksUsingItem()) - this.A.a(new Object[0]);
        if ((d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1)) < 0) return;
    
        double d4 = SelfBow.l.player.getX() - ((ClientPlayerEntityAccessor)SelfBow.l.player).getLastXClient();
        d2 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
    
        
        
        if (d2 != false) return;
    
        double d5 = SelfBow.l.player.getZ() - ((ClientPlayerEntityAccessor)SelfBow.l.player).getLastZClient();
        d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
    
        
        if (d != false) return;
        this.H = () -> {
            long l;
            long l2 = l = I ^ 0x1AF65D79C678L;
            long l3 = l2 ^ 0x3C3B81184917L;
            long l4 = l2 ^ 0x67EF4FC4AF43L;
            int n = (Integer)this.F.get(0);
            
            this.F.remove(0);
            SelfBow.l.options.keyUse.setDown(false);
            SelfBow.l.gameMode.releaseUsingItem((Player)SelfBow.l.player);
            if (n != 9) {
                Object[] objectArray = new Object[2];
                objectArray[1] = 9;
                objectArray[0] = l4;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n;
                objectArray2[0] = l3;
                ClientComponent120.a(new Object[0]).b(objectArray).b(objectArray2);
            }
        
        };
        clientComponent5.e = SelfBow.l.player.getYRot();
        clientComponent5.f = -90.0f;
        clientComponent5.a(new Object[0]);
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent8 clientComponent8) {
        block9: {
            Runnable runnable;
            block8: {
                long l = I ^ 0x7B2DD146185AL;
                long l2 = l ^ 0x46085E73FD9EL;
                CallSite callSite = ZkmStringPool.a("r", (long)-4749440649324096442L, (long)l);
                
                Object[] objectArray = new Object[2];
                objectArray[1] = l2;
                objectArray[0] = SequentialVanillaMode.Sequential;
                if (clientComponent8.a(objectArray)) {
                    return;
                }
            
                
                runnable = this.H;
                if (callSite != null) break block8;
            
                {
                    if (runnable == null) break block9;
                }
                runnable = this.H;
            }
            runnable.run();
            this.H = null;
        }
    }

    /*
     * Exception decompiling
     */
    public int a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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

    static {
        I = 108376614413088L;
        L = new HashMap(13);
        x = new SelfBow();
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

