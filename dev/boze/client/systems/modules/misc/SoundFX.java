/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package dev.boze.client.systems.modules.misc;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.settings.ValueSetting5;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Notifications;
import dev.boze.client.utils.EntityHelper2;
import dev.boze.client.utils.FileHelper3;
import dev.boze.client.utils.GETFileHelper;
import java.io.File;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.FloatControl;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class SoundFX
extends Module {
    public static final SoundFX x;
    private final ValueSetting9 y;
    private final ValueSetting5 z;
    private final ToggleOption A;
    private final ValueSetting5 B;
    public final ValueSetting5 C;
    public final ValueSetting5 D;
    public final ValueSetting5 E;
    public final ValueSetting5 F;
    private static final long G;
    private static final Map J;

    public SoundFX() {
        long l;
        long l2 = l = G ^ 0x5B4C83259FD7L;
        long l3 = l2 ^ 0x1E042280F528L;
        long l4 = l2 ^ 0x68363B8D19DDL;
        super("SoundFX", "Plays custom sound effects\nSounds must be in .wav format\n", HudGraphMode.Misc, l4);
        this.y = new ValueSetting9("Volume", 2.5f, 0.1f, 5.0f, 0.1f, "Volume for sound effects");
        this.z = new ValueSetting5("Kill", "", "Kill sound");
        this.A = new ToggleOption("PlayerOnly", false, "Only play the kill sound for players, not mobs", l3, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = G ^ 0x2FF879AE51F9L;
                    CallSite callSite = ZkmStringPool.a("r", (long)1229086727185847073L, (long)l);
                    
                    bl = this.z.b(new Object[0]).isEmpty();
                    if (callSite == null) break block2;
                    if (bl) break block3;
                
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.z);
        this.B = new ValueSetting5("Shoot", "", "Bow shoot sound");
        this.C = new ValueSetting5("Enable", "", "Module enable sound");
        this.D = new ValueSetting5("Disable", "", "Module disable sound");
        this.E = new ValueSetting5("VisualEnter", "", "Player entering visual range sound", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = G ^ 0x5FDCB0BBACAEL;
                    callSite = ZkmStringPool.a("r", (long)-1415845551112802698L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)Notifications.x, (Object)new Object[0], (long)-1299290399113427862L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = Notifications.x.ag.a();
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.F = new ValueSetting5("VisualLeave", "", "Player leaving visual range sound", () -> {
            Object object;
            block8: {
                CallSite callSite;
                long l;
                block7: {
                    l = G ^ 0xBBEC90830D2L;
                    callSite = ZkmStringPool.a("r", (long)8081062586778989066L, (long)l);
                    
                    object = ZkmStringPool.a("\u00fd", (Object)Notifications.x, (Object)new Object[0], (long)8181820230070654998L, (long)l);
                    if (callSite == null) break block7;
                
                    {
                        if (object == false) break block8;
                    }
                    object = Notifications.x.ah.a();
                }
                
                if (callSite == null) return (boolean)object;
                if (object == false) break block8;
            
                object = true;
                return (boolean)object;
            }
            object = false;
            return (boolean)object;
        });
        this.p = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block11: {
            block12: {
                l3 = (Long)objectArray[0];
                boolean bl = (Boolean)objectArray[1];
                long l4 = l3 = G ^ l3;
                l2 = l4 ^ 0x2D9750754156L;
                l = l4 ^ 0x458261E504C0L;
                
                if (SoundFX.l.player == null) {
                    return;
                }
            
                
                if (!bl) break block11;
            
                if (!this.C.b(new Object[0]).isEmpty()) break block12;
                return;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = ".wav";
            objectArray2[1] = this.C.b(new Object[0]);
            objectArray2[0] = GETFileHelper.d;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l2;
            objectArray3[0] = FileHelper3.a(objectArray2);
            ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)122909852763825569L, (long)l3);
            return;
        }
        
        if (this.D.b(new Object[0]).isEmpty()) {
            return;
        }
    
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = l;
        objectArray4[2] = ".wav";
        objectArray4[1] = this.D.b(new Object[0]);
        objectArray4[0] = GETFileHelper.d;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l2;
        objectArray5[0] = FileHelper3.a(objectArray4);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray5, (long)122909852763825569L, (long)l3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(EntityHelper2 entityHelper2) {
        long l;
        long l2;
        long l3;
        block20: {
            boolean bl;
            block19: {
                long l4 = l3 = G ^ 0x211E7EF9BF68L;
                l2 = l4 ^ 0x400BF613BD55L;
                l = l4 ^ 0x281EC783F8C3L;
                CallSite callSite = ZkmStringPool.a("r", (long)-27134590647222864L, (long)l3);
                
                if (this.z.b(new Object[0]).isEmpty()) return;
            
                {
                    if (SoundFX.l.level == null) return;
                    bl = entityHelper2.a(new Object[0]) instanceof LivingEntity;
                    if (callSite == null) break block19;
                }
                if (!bl) return;
                bl = this.A.a();
            }
            
            if (!bl) break block20;
        
            {
                if (entityHelper2.a(new Object[0]) instanceof Player) break block20;
                return;
            }
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = ".wav";
        objectArray[1] = this.z.b(new Object[0]);
        objectArray[0] = GETFileHelper.d;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = FileHelper3.a(objectArray);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray2, (long)-164447079953540702L, (long)l3);
    }

    public void b(Object[] objectArray) {
        int n;
        long l;
        long l2;
        long l3;
        block3: {
            int n2;
            ItemStack itemStack;
            block4: {
                itemStack = (ItemStack)objectArray[0];
                l3 = (Long)objectArray[1];
                n2 = (Integer)objectArray[2];
                long l4 = l3 = G ^ l3;
                l2 = l4 ^ 0x26E06EC6C374L;
                l = l4 ^ 0x4EF55F5686E2L;
                CallSite callSite = ZkmStringPool.a("r", (long)-9097552927021743215L, (long)l3);
                
                n = this.B.b(new Object[0]).isEmpty();
                if (callSite == null) break block3;
                if (n == 0) break block4;
            
                return;
            }
            double d = (double)BowItem.getPowerForTime((int)(Items.BOW.getUseDuration(itemStack, (LivingEntity)SoundFX.l.player) - n2)) - 0.1;
            n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        }
        if (n < 0) {
            return;
        }
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l;
        objectArray2[2] = ".wav";
        objectArray2[1] = this.B.b(new Object[0]);
        objectArray2[0] = GETFileHelper.d;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l2;
        objectArray3[0] = FileHelper3.a(objectArray2);
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8964799152377452669L, (long)l3);
    }

    /*
     * Unable to fully structure code
     */
    public void c(Object[] var1_1) {
        block6: {
            var4_2 = (File)var1_1[0];
            var2_3 = (Long)var1_1[1];
            var2_3 = SoundFX.G ^ var2_3;
            if (var4_2 == null) ** GOTO lbl14
            {
                catch (Exception v0) {
                    throw ZkmStringPool.a("r", (Object)v0, (long)364776778533095869L, (long)var2_3);
                }
            }
            try {
                v1 = var4_2;
                if (var2_3 <= 0L) ** GOTO lbl20
                if (v1.exists()) break block6;
lbl14:
                // 2 sources

                return;
            }
            catch (Exception v2) {
                throw ZkmStringPool.a("r", (Object)v2, (long)364776778533095869L, (long)var2_3);
            }
        }
        try {
            v1 = var4_2;
lbl20:
            // 2 sources

            var5_4 = AudioSystem.getAudioInputStream(v1);
            var6_6 = AudioSystem.getClip();
            var6_6.open(var5_4);
            var7_7 = (FloatControl)var6_6.getControl(FloatControl.Type.MASTER_GAIN);
            var7_7.setValue(-50.0f + this.y.a(new Object[0]).floatValue() * 10.0f);
            var6_6.start();
        }
        catch (Exception var5_5) {
            // empty catch block
        }
    }

    static {
        G = 75582466639814L;
        J = new HashMap(13);
        x = new SoundFX();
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

