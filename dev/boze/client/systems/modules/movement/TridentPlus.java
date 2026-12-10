/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.enchantment.Enchantments
 */
package dev.boze.client.systems.modules.movement;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ItemHelper7;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

public class TridentPlus
extends Module {
    public static final TridentPlus x;
    public final SliderOption y;
    public final ToggleOption z;
    private final ToggleOption A;
    private final ValueSetting2 B;
    public final KeybindSetting C;
    private int D;
    private static final long E;
    private static final Map H;
    private static final long I;

    public TridentPlus() {
        long l = E ^ 0x431C349DA2E8L;
        long l2 = l ^ 0x33ADB7565DB1L;
        super("TridentPlus", "Improve functionality of tridents", HudGraphMode.Movement, l2);
        this.y = new SliderOption("Velocity", 1.0, 0.1, 10.0, 0.1, "Velocity multiplier\nAbove 1.0 won't work on most servers");
        this.z = new ToggleOption("AlwaysBoost", true, "Make trident work outside water/rain");
        this.A = new ToggleOption("Spam", false, "Spam click trident");
        this.B = new ValueSetting2("Delay", 3, 0, (int)I, 1, "Delay between trident uses", this.A::a);
        this.C = new KeybindSetting("Hover", ClientComponent113.a(new Object[0]), "Hover in the air with trident");
        this.D = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(ClientComponent8 clientComponent8) {
        ItemStack itemStack;
        long l;
        long l2;
        block18: {
            int n;
            CallSite callSite;
            block16: {
                block17: {
                    l2 = E ^ 0x32AE4D5B01B1L;
                    l = l2 ^ 0x37BF1C32AC41L;
                    callSite = ZkmStringPool.a("r", (long)4128311742712600250L, (long)l2);
                    
                    if (clientComponent8.b != SequentialVanillaMode.Vanilla) {
                        return;
                    }
                
                    
                    n = this.D--;
                    if (callSite == null) break block16;
                
                    {
                        if (n <= 0) break block17;
                        return;
                    }
                }
                n = this.A.a().booleanValue() ? 1 : 0;
            }
            if (n == 0) return;
            ItemStack itemStack2 = TridentPlus.l.player.getMainHandItem();
            
            itemStack = itemStack2;
            if (callSite == null) break block18;
        
            {
                if (itemStack.getItem() != Items.TRIDENT) return;
            }
            itemStack = itemStack2;
        }
        
        Object[] objectArray = new Object[3];
        objectArray[2] = Enchantments.RIPTIDE;
        objectArray[1] = itemStack;
        objectArray[0] = l;
        if (!ItemHelper7.b(objectArray)) {
            return;
        }
    
        ((KeyBindingAccessor)TridentPlus.l.options.keyUse).setClickCount(1);
        this.D = this.B.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        E = 8206901329557L;
        H = new HashMap(13);
        long l = E ^ 0x1C878ADF5D62L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 732256934301292020L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                I = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new TridentPlus();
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

