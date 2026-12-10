/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent73;
import dev.boze.client.gui.components.ClientComponent75;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.hud.Scale;
import dev.boze.client.utils.ISO88591CryptoHelper3;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Armor
extends Scale {
    private final ToggleOption K;
    private final ToggleOption L;
    private final ToggleOption M;
    private final ToggleOption N;
    private final ClientColorBindingImpl O;
    private final ToggleOption P;
    private final ToggleOption Q;
    public static final Armor R;
    private static final EquipmentSlot[] S;
    private static final long T;
    private static final Map W;

    public Armor() {
        long l;
        long l2 = l = T ^ 0x18FA79A65A10L;
        long l3 = l2 ^ 0x66A672A7FB59L;
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 32);
        int n3 = (int)(l3 << 48 >>> 48);
        long l4 = l2 ^ 0x5E26DC3D6C1BL;
        long l5 = l2 ^ 0x1EEC6C10EF38L;
        super((short)n, n2, n3, "Armor", "Shows your current Armor", 100.0, 24.0);
        this.K = new ToggleOption("Bar", false, "Show durability as bar");
        this.L = new ToggleOption("Text", true, "Show durability as text");
        this.M = new ToggleOption("Percentage", true, l5, "Show armor durability as a percentage", (OptionBase)this.L);
        this.N = new ToggleOption("Dynamic", true, l5, "Dynamic text color", (OptionBase)this.L);
        this.O = new ClientColorBindingImpl(l4, "Text", ISO88591CryptoHelper3.Q, "Text color", (OptionBase)this.L);
        this.P = new ToggleOption("Shadow", false, "Text shadow");
        this.Q = new ToggleOption("DrawBackground", false, "Draw background, like on other HUD modules", HUD.x.aa::a);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l;
        long l2;
        long l3;
        long l4;
        block53: {
            boolean bl3;
            boolean bl4;
            double d;
            Armor armor;
            l4 = (Long)objectArray[0];
            GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
            long l5 = l4;
            long l6 = l5 ^ 0x7ACA768BE17EL;
            long l7 = l5 ^ 0x180570883A4CL;
            l3 = l5 ^ 0x5365FB689E5CL;
            long l8 = l5 ^ 0x4F8AE232CF39L;
            l2 = l5 ^ 0x3100047F9BE1L;
            long l9 = l5 ^ 0x7C1ABD30C0C1L;
            long l10 = l5 ^ 0x7710099FE2C7L;
            l = l5 ^ 0x14B04C0ED353L;
            long l11 = l5 ^ 0x28225A1F5402L;
            long l12 = l5 ^ 0x39A435560A42L;
            long l13 = l5 ^ 0xF9921FFBFBCL;
            CallSite callSite = ZkmStringPool.a("r", (long)-8943191425606346266L, (long)l4);
            
            if (Armor.l.player.isSpectator()) {
                return;
            }
        
            
            armor = this;
            d = this.K.a() != false ? 28.0 : 24.0;
        
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = d;
            ZkmStringPool.a("\u00fd", (Object)armor, (Object)objectArray2, (long)-8998889138698315926L, (long)l4);
            int n = 3;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l9;
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l9;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = ClientAccessor23.a(objectArray4).c(new Object[0]) * 0.6;
            ClientAccessor23.a(objectArray3).m(objectArray5);
            for (EquipmentSlot equipmentSlot : S) {
                ItemStack itemStack;
                block52: {
                    itemStack = Armor.l.player.getItemBySlot(equipmentSlot);
                    
                    
                    if (itemStack == null) continue;
                
                
                    {
                        if (itemStack.isEmpty()) continue;
                    }
                    
                    if (!this.L.a().booleanValue()) break block52;
                
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = itemStack;
                    objectArray6[0] = l8;
                    String string = String.valueOf((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray6, (long)-9030436645837503637L, (long)l4));
                    Object[] objectArray7 = new Object[1];
                    objectArray7[0] = l9;
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l;
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l9;
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = string;
                    objectArray10[0] = l6;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l2;
                    Object[] objectArray12 = new Object[2];
                    objectArray12[1] = l11;
                    objectArray12[0] = itemStack;
                    Object[] objectArray13 = new Object[6];
                    objectArray13[5] = (boolean)this.P.a();
                    objectArray13[4] = ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray12, (long)-9071816483759919453L, (long)l4);
                    objectArray13[3] = (double)((int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray11, (long)-9061550572622596681L, (long)l4));
                    objectArray13[2] = (double)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9129062782000685416L, (long)l4) + (double)n + 8.0 - ClientAccessor23.a(objectArray9).f(objectArray10) / 2.0);
                    objectArray13[1] = string;
                    objectArray13[0] = l12;
                    ClientAccessor23.a(objectArray7).i(objectArray13);
                }
                Object[] objectArray14 = new Object[1];
                objectArray14[0] = l;
                Object[] objectArray15 = new Object[1];
                objectArray15[0] = l2;
                Object[] objectArray16 = new Object[7];
                objectArray16[6] = (boolean)this.K.a();
                objectArray16[5] = Float.valueOf((float)(this.x.a(new Object[0]) * HUD.x.A.a(new Object[0])));
                objectArray16[4] = l10;
                objectArray16[3] = (int)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray15, (long)-9061550572622596681L, (long)l4) + 8;
                objectArray16[2] = (int)(ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray14, (long)-9129062782000685416L, (long)l4) + (double)n);
                objectArray16[1] = itemStack;
                objectArray16[0] = guiGraphicsExtractor;
                ClientComponent75.b(objectArray16);
                n += (int)(20.0 * (this.x.a(new Object[0]) * HUD.x.A.a(new Object[0])));
            }
            Object[] objectArray17 = new Object[1];
            objectArray17[0] = (double)n;
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray17, (long)-9086459215521021660L, (long)l4);
            
            bl4 = HUD.x.ac.a();
        
            {
                if (!bl4) break block53;
                bl3 = this.y.a();
            }
            if (bl3 && this.Q.a().booleanValue() && HUD.x.aa.a().booleanValue()) {
                Object[] objectArray18 = new Object[1];
                objectArray18[0] = l;
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l2;
                Object[] objectArray20 = new Object[1];
                objectArray20[0] = l7;
                Object[] objectArray21 = new Object[7];
                objectArray21[6] = l13;
                objectArray21[5] = Float.valueOf(1.0f);
                objectArray21[4] = ISO88591CryptoHelper3.a.b.a(objectArray20);
                objectArray21[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4);
                objectArray21[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4);
                objectArray21[1] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray19, (long)-9061550572622596681L, (long)l4);
                objectArray21[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray18, (long)-9129062782000685416L, (long)l4);
                ClientComponent73.a.r(objectArray21);
            }
        }
        
        
        if (this.y.a() == false) return;
    
        bl2 = this.Q.a();
    
        
        
        if (!bl2) return;
    
        bl = HUD.x.aa.a();
    
        
        if (!bl) return;
        Object[] objectArray22 = new Object[1];
        objectArray22[0] = l;
        Object[] objectArray23 = new Object[1];
        objectArray23[0] = l2;
        Object[] objectArray24 = new Object[6];
        objectArray24[5] = HUD.x.ab.a(new Object[0]);
        objectArray24[4] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l4);
        objectArray24[3] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l4);
        objectArray24[2] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray23, (long)-9061550572622596681L, (long)l4);
        objectArray24[1] = l3;
        objectArray24[0] = (double)ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray22, (long)-9129062782000685416L, (long)l4);
        FloatState5.g(objectArray24);
        return;
    
    }

    private StringState9 a(Object[] objectArray) {
        Armor armor;
        block2: {
            block3: {
                ItemStack itemStack = (ItemStack)objectArray[0];
                long l = (Long)objectArray[1];
                long l2 = (l = T ^ l) ^ 0x7CC338BBC6FEL;
                CallSite callSite = ZkmStringPool.a("r", (long)8652960240008684048L, (long)l);
                
                armor = this;
                if (callSite == null) break block2;
                if (!armor.N.a().booleanValue()) break block3;
            
                int n = itemStack.getItem().getBarColor(itemStack);
                return new StringState9(new IntState5(n >> 16 & 0xFF, n >> 8 & 0xFF, n & 0xFF), 1.0f, l2, 1.0f);
            }
            armor = this;
        }
        return armor.O.a(new Object[0]);
    }

    private int b(Object[] objectArray) {
        int n;
        block2: {
            int n2;
            block3: {
                long l = (Long)objectArray[0];
                ItemStack itemStack = (ItemStack)objectArray[1];
                l = T ^ l;
                int n3 = itemStack.getMaxDamage();
                n2 = n3 - itemStack.getDamageValue();
                int n4 = (int)Math.round((double)n2 / ((double)n3 * 0.01));
                CallSite callSite = ZkmStringPool.a("r", (long)-2076692869440702165L, (long)l);
                
                n = this.M.a().booleanValue();
                if (callSite == null) break block2;
                if (n == 0) break block3;
            
                n = n4;
                break block2;
            }
            n = n2;
        }
        return n;
    }

    static {
        T = 56712446783476L;
        W = new HashMap(13);
        R = new Armor();
        S = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    }

    private static String c(byte[] byArray) {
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

