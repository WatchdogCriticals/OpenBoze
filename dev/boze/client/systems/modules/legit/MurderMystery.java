/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ArmorStandItem
 *  net.minecraft.world.item.BedItem
 *  net.minecraft.world.item.EmptyMapItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.MapItem
 */
package dev.boze.client.systems.modules.legit;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.HypixelGenericMode;
import dev.boze.client.enums.HypixelSwordMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.ItemListOption2;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorStandItem;
import net.minecraft.world.item.BedItem;
import net.minecraft.world.item.EmptyMapItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class MurderMystery
extends Module {
    public static final MurderMystery x;
    private final ModeOption y;
    private final ItemListOption2 z;
    private final ValueSetting2 A;
    private final ToggleOption B;
    private Player C;
    private final HashSet D;
    private final HashSet E;
    private static final long F;
    private static final Map I;

    private MurderMystery() {
        long l = F ^ 0x534A2AB6F6B2L;
        long l2 = l ^ 0x6AB30E24BA7L;
        super("MurderMystery", "Detects murderer based on the item they're holding\n", HudGraphMode.Legit, l2);
        this.y = new ModeOption("Weapon", HypixelSwordMode.Sword, "Weapon to detect\n - Sword: Detects any sword\n - Custom: Detects custom item\n - Hypixel: WIP advanced mode for Hypixel\nCommand to specify custom mode item:\n.set murdermystery item <item>\n");
        this.z = new ItemListOption2("Item", "Murderer's weapon");
        this.A = new ValueSetting2("Range", 100, 10, 250, 5, "Range within to check for weapon");
        this.B = new ToggleOption("BowWarning", true, "If you're the murderer, warns you when others have bows", () -> {
            boolean bl;
            long l = F ^ 0x373CAD9855B8L;
            
            bl = this.y.a() == HypixelSwordMode.Hypixel;
        
            return bl;
        });
        this.C = null;
        this.D = new HashSet();
        this.E = new HashSet();
    }

    private void a(Object[] objectArray) {
        this.C = null;
        this.D.clear();
        this.E.clear();
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-465987256283931265L, (long)l);
    }

    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        long l;
        long l2 = l = F ^ 0x2CFEB6F4233CL;
        long l3 = l2 ^ 0x550DFE288510L;
        long l4 = l2 ^ 0x658F63D0B127L;
        
        if (clientComponent5.a(new Object[0]) == NCPGrimMode4.NCP) {
            return;
        }
    
        
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (HypixelGenericMode.a(objectArray).a(new Object[0]).m(objectArray2)) {
            ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)6465836868041047372L, (long)l);
            return;
        }
    
        MurderMystery.l.level.players().forEach(this::lambda$onRotate$0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        MurderMystery murderMystery;
        Player player = (Player)objectArray[0];
        long l = (Long)objectArray[1];
        l = F ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)-8270841084450409326L, (long)l);
        
        murderMystery = this;
        if (callSite != false) return murderMystery.D.contains(player);
    
        {
            if (murderMystery.y.a() != HypixelSwordMode.Hypixel) return player.equals((Object)this.C);
        }
        murderMystery = this;
        return murderMystery.D.contains(player);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        HypixelSwordMode hypixelSwordMode;
        Enum enum_;
        Item item;
        long l;
        long l2;
        ItemStack itemStack;
        block38: {
            block39: {
                block37: {
                    itemStack = (ItemStack)objectArray[0];
                    l2 = (Long)objectArray[1];
                    l = (l2 = F ^ l2) ^ 0x6FF237C7B959L;
                    item = itemStack.getItem();
                    CallSite callSite = ZkmStringPool.a("r", (long)-7321073175291729802L, (long)l2);
                    
                    boolean bl = itemStack.isEmpty();
                    if (callSite == false) return bl;
                    if (!bl) break block37;
                    return false;
                
                }
                
                enum_ = this.y.a();
                hypixelSwordMode = HypixelSwordMode.Hypixel;
                if (l2 <= 0L) break block38;
            
                {
                    if (enum_ != hypixelSwordMode) break block39;
                    if (item instanceof EmptyMapItem) return false;
                }
                if (item instanceof MapItem) return false;
                if (item instanceof ArmorStandItem) return false;
                if (item instanceof BedItem) return false;
                if (!itemStack.is(ItemTags.SWORDS)) return true;
                return false;
            }
            enum_ = this.y.a();
            hypixelSwordMode = HypixelSwordMode.Sword;
        }
        
        if (enum_ == hypixelSwordMode) {
            return itemStack.is(ItemTags.SWORDS);
        }
    
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l;
        return item.equals(this.z.b(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRotate$0(AbstractClientPlayer var1_1) {
        block60: {
            block59: {
                v0 = var2_2 = MurderMystery.F ^ 38825649983053L;
                var4_3 = v0 ^ 129682569613665L;
                var6_4 = v0 ^ 76612826547544L;
                var8_5 = v0 ^ 8580172118060L;
                var10_6 = ZkmStringPool.a("r", (long)3799197851582516499L, (long)var2_2);
                
                cfr_temp_0 = var1_1.distanceTo((Entity)MurderMystery.l.player) - (float)this.A.a(new Object[0]).intValue();
                v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            
                {
                    if (v1 > 0) return;
                }
                v4 = new Object[2];
                v4[1] = var4_3;
                v4[0] = var1_1.getMainHandItem();
                
                
                if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v4, (long)3954642109730529937L, (long)var2_2) != false) break block59;
            
            
                {
                    v9 = new Object[2];
                    v9[1] = var4_3;
                    v9[0] = var1_1.getOffhandItem();
                    if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v9, (long)3954642109730529937L, (long)var2_2) == false) ** GOTO lbl79
                }
            }
            v10 = new Object[2];
            v10[1] = var6_4;
            v10[0] = var1_1;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v10, (long)3915090593080243733L, (long)var2_2) != false) {
                return;
            }
            
            if (var1_1 != MurderMystery.l.player) {
                v11 = new Object[4];
                v11[3] = new Object[]{ZkmStringPool.a("\u00fd", (Object)var1_1.getName(), (long)3906551693283046145L, (long)var2_2)};
                v11[2] = "(highlight)%s(default) is the murderer";
                v11[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)3863829441947756543L, (long)var2_2);
                v11[0] = var8_5;
                ChatImpl.g(v11);
            }
        
            
            v13 = this;
        
            {
                if (v13.y.a() != HypixelSwordMode.Hypixel) break block60;
            }
            this.D.add(var1_1);
            return;
        }
        
        this.C = var1_1;
        return;
lbl79:
        // 1 sources

        v17 = var1_1.equals((Object)this.C);
    
        
        if (v17) {
        }
        ** GOTO lbl-1000
    
        {
            if (this.y.a() == HypixelSwordMode.Hypixel) ** GOTO lbl-1000
        }
        this.C = null;
        return;
lbl-1000:
        // 2 sources

        {
            if (this.y.a() != HypixelSwordMode.Hypixel) return;
        }
        
        if (this.B.a() == false) return;
    
        {
            if (var1_1 == MurderMystery.l.player) return;
            v30 = new Object[2];
            v30[1] = var6_4;
            v30[0] = MurderMystery.l.player;
            if (ZkmStringPool.a("\u00fd", (Object)this, (Object)v30, (long)3915090593080243733L, (long)var2_2) == false) return;
        }
        if (var1_1.getMainHandItem().getItem() != Items.BOW) return;
        if (this.E.add(var1_1) == false) return;
        v31 = new Object[4];
        v31[3] = new Object[]{ZkmStringPool.a("\u00fd", (Object)var1_1.getName(), (long)3906551693283046145L, (long)var2_2)};
        v31[2] = "(highlight)%s(default) has a bow";
        v31[1] = ZkmStringPool.a("\u00fd", (Object)this, (long)3863829441947756543L, (long)var2_2);
        v31[0] = var8_5;
        ChatImpl.g(v31);
    }

    static {
        F = 37547827756249L;
        I = new HashMap(13);
        x = new MurderMystery();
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

