/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.sounds.SoundEvents
 *  org.lwjgl.glfw.GLFW
 */
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.instances.impl.ChatImpl;
import dev.boze.client.settings.CommandOption;
import dev.boze.client.utils.BozeTaskHelper;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.MainProfileTaskHelper;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.data.CollectionHolder;
import dev.boze.client.utils.data.VersionInfo;
import dev.boze.client.utils.state.FloatState5;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.sounds.SoundEvents;
import org.lwjgl.glfw.GLFW;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ConfigsPopup
extends AddPopup3 {
    private final CommandOption r;
    private final ArrayList s;
    private static final long t = 27289335326445L;
    private static final Map w = new HashMap(13);

    public ConfigsPopup(CommandOption commandOption, long l) {
        long l2 = (l = t ^ l) ^ 0x734136326530L;
        super(l2, commandOption.a, AddCloseMode.TextAddClose, 0.1, 0.4);
        this.r = commandOption;
        this.s = new ArrayList(commandOption.n);
        this.s.sort(String.CASE_INSENSITIVE_ORDER);
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    @Override
    public void p(Object[] objectArray) {
        CallSite callSite;
        double d;
        int n;
        double d2;
        double d3;
        double d4;
        double d5;
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        int n2 = (Integer)objectArray[1];
        double d6 = (Double)objectArray[2];
        double d7 = (Double)objectArray[3];
        long l = (Long)objectArray[4];
        double d8 = (Double)objectArray[5];
        double d9 = (Double)objectArray[6];
        long l2 = l;
        long l3 = l2 ^ 0x465C03A5837DL;
        long l4 = l2 ^ 0x59CD6645D7BDL;
        long l5 = l2 ^ 0x5B6E57618F9AL;
        long l6 = l2 ^ 0x162F118A0CFAL;
        long l7 = l2 ^ 0x5921D018F96BL;
        long l8 = l2 ^ 0x2AF8B22D6053L;
        long l9 = l2 ^ 0x31546AAEA7B5L;
        String string = (String)this.s.get(n2);
        String string2 = string.substring(string.lastIndexOf(46) + 1);
        boolean bl = string.equals(this.r.b(new Object[0]));
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        
        callSite = bl ? ZkmStringPool.a("r", (Object)new Object[0], (long)5639310877211226353L, (long)l) : ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = callSite;
        objectArray2[6] = l4;
        objectArray2[5] = d;
        objectArray2[4] = n;
        objectArray2[3] = d2;
        objectArray2[2] = d3;
        objectArray2[1] = d4;
        objectArray2[0] = d5;
        FloatState5.n(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l6;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l7;
        objectArray6[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray6[2] = d7 + d9 * 0.5 - ClientAccessor23.a(objectArray4).h(objectArray5) * 0.5;
        objectArray6[1] = d6 + GuiHelper4.a * 6.0;
        objectArray6[0] = string2;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l9;
        double d10 = d6 + d8 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l8;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l5;
        objectArray9[1] = d7 + d9 * 0.5 - GuiIcon.DELETE.b(objectArray8) * 0.5;
        objectArray9[0] = d10;
        GuiIcon.DELETE.a(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l9;
        double d11 = d10 - GuiHelper4.a * 6.0 - GuiIcon.SHARE.a(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l8;
        Object[] objectArray12 = new Object[4];
        objectArray12[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray12[2] = l5;
        objectArray12[1] = d7 + d9 * 0.5 - GuiIcon.SHARE.b(objectArray11) * 0.5;
        objectArray12[0] = d11;
        GuiIcon.SHARE.a(objectArray12);
    }

    @Override
    public void q(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        ((Integer)objectArray[1]).intValue();
        double d = (Double)objectArray[2];
        double d2 = (Double)objectArray[3];
        double d3 = (Double)objectArray[4];
        ((Long)objectArray[5]).longValue();
        double d4 = (Double)objectArray[6];
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean g(Object[] objectArray) {
        boolean bl;
        CallSite callSite;
        String string;
        long l;
        long l2;
        block17: {
            block18: {
                long l3;
                block15: {
                    double d;
                    long l4;
                    long l5;
                    long l6;
                    double d2;
                    double d3;
                    double d4;
                    double d5;
                    block16: {
                        int n = (Integer)objectArray[0];
                        l2 = (Long)objectArray[1];
                        ((Integer)objectArray[2]).intValue();
                        double d6 = (Double)objectArray[3];
                        d5 = (Double)objectArray[4];
                        double d7 = (Double)objectArray[5];
                        d4 = (Double)objectArray[6];
                        d3 = (Double)objectArray[7];
                        d2 = (Double)objectArray[8];
                        long l7 = l2;
                        l6 = l7 ^ 0x1E533E343B9FL;
                        l3 = l7 ^ 0x6B724D7CFD50L;
                        long l8 = l7 ^ 0x6E5CFEFDD33FL;
                        l5 = l7 ^ 0x3E08CD16DC04L;
                        l = l7 ^ 0x28FC5E8FCD65L;
                        l4 = l7 ^ 0x25A415951BE2L;
                        string = (String)this.s.get(n);
                        callSite = ZkmStringPool.a("r", (long)-923516956716620968L, (long)l2);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        double d8 = d6 + d7 - GuiHelper4.a * 6.0 - GuiIcon.DELETE.a(objectArray2);
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l4;
                        d = d8 - GuiHelper4.a * 6.0 - GuiIcon.SHARE.a(objectArray3);
                        
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l5;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l4;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l5;
                        Object[] objectArray7 = new Object[7];
                        objectArray7[6] = GuiIcon.DELETE.b(objectArray6);
                        objectArray7[5] = GuiIcon.DELETE.a(objectArray5);
                        objectArray7[4] = l6;
                        objectArray7[3] = d5 + d4 * 0.5 - GuiIcon.DELETE.b(objectArray4) * 0.5;
                        objectArray7[2] = d8;
                        objectArray7[1] = d2;
                        objectArray7[0] = d3;
                        bl = ConfigsPopup.e(objectArray7);
                        if (callSite != false) break block15;
                    
                        {
                            if (!bl) break block16;
                        }
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = string;
                        objectArray8[0] = l8;
                        return this.h(objectArray8);
                    }
                    Object[] objectArray9 = new Object[1];
                    objectArray9[0] = l5;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l4;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l5;
                    Object[] objectArray12 = new Object[7];
                    objectArray12[6] = GuiIcon.SHARE.b(objectArray11);
                    objectArray12[5] = GuiIcon.SHARE.a(objectArray10);
                    objectArray12[4] = l6;
                    objectArray12[3] = d5 + d4 * 0.5 - GuiIcon.SHARE.b(objectArray9) * 0.5;
                    objectArray12[2] = d;
                    objectArray12[1] = d2;
                    objectArray12[0] = d3;
                    bl = ConfigsPopup.e(objectArray12);
                }
                
                if (callSite != false) break block17;
            
                {
                    if (!bl) break block18;
                }
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l3;
                objectArray13[0] = string;
                this.t(objectArray13);
                return true;
            }
            bl = string.equals(this.r.b(new Object[0]));
        }
        
        if (callSite != false) return bl;
    
        {
            if (bl) return false;
        }
        Object[] objectArray14 = new Object[3];
        objectArray14[2] = string;
        objectArray14[1] = this.r;
        objectArray14[0] = l;
        MainProfileTaskHelper.b(objectArray14);
        this.r.d(new Object[]{string});
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean h(Object[] objectArray) {
        String string;
        block5: {
            boolean bl;
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = t ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)5115373075705468554L, (long)l);
            
            bl = string.equals(this.r.b(new Object[0]));
            if (callSite != false) return bl;
        
            if (!bl) break block5;
            return false;
        }
        this.s.remove(string);
        this.r.n.remove(string);
        String string2 = string;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = t ^ 0x483BB2A240CAL;
            long l2 = l ^ 0x260337E1D8C4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = ConfigProfileMode.PROFILE;
            objectArray[1] = string2;
            objectArray[0] = l2;
            GETFileHelper.g(objectArray);
        }});
        return true;
    }

    private void t(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        String string2 = string.substring(string.lastIndexOf(46) + 1);
        String string3 = string;
        String string4 = string2;
        ConfigsPopup configsPopup = this;
        BozeTaskHelper.b(new Object[]{() -> configsPopup.lambda$shareProfile$0(string4, string3)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void u(Object[] objectArray) {
        String string;
        block17: {
            boolean bl;
            boolean bl2;
            CallSite callSite;
            long l;
            long l2;
            long l3;
            String string2;
            block16: {
                String string3;
                long l4;
                block15: {
                    string2 = (String)objectArray[0];
                    l3 = (Long)objectArray[1];
                    long l5 = l3 = t ^ l3;
                    l2 = l5 ^ 0x6C5FC47B9033L;
                    l4 = l5 ^ 0x33C369658F99L;
                    l = l5 ^ 0x428E77B7E772L;
                    callSite = ZkmStringPool.a("r", (long)-642599174511974558L, (long)l3);
                    
                    string3 = string2;
                    if (callSite != false) break block15;
                    if (string3 == null) return;
                
                    string3 = string2;
                }
                
                bl2 = string3.isEmpty();
                if (callSite != false) break block16;
                if (bl2) {
                    return;
                }
            
                
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l4;
                objectArray2[0] = string2;
                bl2 = MainProfileTaskHelper.a(objectArray2);
            
            }
            
            if (!bl2) {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = "Invalid config name. " + MainProfileTaskHelper.a(objectArray3);
                objectArray4[0] = l;
                this.w(objectArray4);
                return;
            }
        
            string = this.r.o + string2;
            
            bl = this.s.contains(string);
            if (callSite != false) break block17;
        
            {
                if (bl) return;
            }
            this.s.add(string);
            this.s.sort(String.CASE_INSENSITIVE_ORDER);
            bl = this.r.n.add(string);
        }
        this.r.d(new Object[]{string});
        this.p = "";
        String string4 = string;
        ConfigsPopup configsPopup = this;
        BozeTaskHelper.b(new Object[]{() -> {
            long l = t ^ 0x2C507771F294L;
            long l2 = l ^ 0x3B0087803167L;
            Object[] objectArray = new Object[4];
            objectArray[3] = string4;
            objectArray[2] = this.r;
            objectArray[1] = l2;
            objectArray[0] = true;
            MainProfileTaskHelper.c(objectArray);
        }});
        l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x7BC65CC2AE85L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.p;
        this.u(objectArray2);
    }

    @Override
    public boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[2];
        int n3 = (Integer)objectArray[3];
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = n3;
        objectArray2[2] = n2;
        objectArray2[1] = n;
        objectArray2[0] = l2;
        return super.d(objectArray2);
    }

    @Override
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = l ^ 0L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = n;
        objectArray2[0] = l2;
        super.d(objectArray2);
    }

    private void v(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = t ^ l) ^ 0xCDF2E180B3CL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l2;
        ChatImpl.d(objectArray2);
    }

    private void w(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = (l = t ^ l) ^ 0x5A23F603C09DL;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new Object[0];
        objectArray2[2] = string;
        objectArray2[1] = "Configs - " + this.a;
        objectArray2[0] = l2;
        ChatImpl.i(objectArray2);
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ void lambda$shareProfile$0(String var1_1, String var2_2) {
        block14: {
            block13: {
                v0 = var3_3 = ConfigsPopup.t ^ 116052304248910L;
                var5_4 = v0 ^ 46198979979588L;
                var7_5 = v0 ^ 104397731737520L;
                var9_6 = v0 ^ 136134535941174L;
                var11_7 = v0 ^ 42640872158896L;
                var13_8 = v0 ^ 121526305338336L;
                var15_9 = ZkmStringPool.a("r", (long)-6682304840979136125L, (long)var3_3);
                var16_10 = new CompoundTag();
                var16_10.putString("name", var1_1);
                var16_10.putString("prefix", this.r.o);
                var16_10.putString("version", VersionInfo.a);
                var16_10.putLong("timestamp", System.currentTimeMillis());
                v1 = new Object[3];
                v1[2] = ConfigProfileMode.PROFILE;
                v1[1] = var2_2;
                v1[0] = var9_6;
                var17_12 = GETFileHelper.a(v1);
                var18_13 = new CompoundTag();
                var18_13.put("v2.info", (Tag)var16_10);
                var18_13.put("v2.profile", (Tag)var17_12);
                v2 = new Object[4];
                v2[3] = "CF";
                v2[2] = var18_13;
                v2[1] = var2_2;
                v2[0] = var5_4;
                var19_14 = GETFileHelper.a(v2);
                if (var15_9 == false) ** GOTO lbl57
                {
                    catch (Exception v3) {
                        throw ZkmStringPool.a("r", (Object)v3, (long)-6897608159037083687L, (long)var3_3);
                    }
                }
                if (var19_14 != null) {
                    break block13;
                }
                ** GOTO lbl48
            }
            try {
                try {
                    block15: {
                        if (!var19_14.isEmpty()) ** GOTO lbl60
                        break block15;
                        catch (Exception v4) {
                            throw ZkmStringPool.a("r", (Object)v4, (long)-6897608159037083687L, (long)var3_3);
                        }
                    }
                    v5 = new Object[2];
                    v5[1] = "Error sharing config: " + var1_1;
                    v5[0] = var13_8;
                    this.w(v5);
                }
                catch (Exception v6) {
                    throw ZkmStringPool.a("r", (Object)v6, (long)-6897608159037083687L, (long)var3_3);
                }
lbl57:
                // 2 sources

                try {
                    if (var15_9 != false) break block14;
lbl60:
                    // 2 sources

                    v7 = new Object[2];
                    v7[1] = "Config shared: " + var1_1;
                    v7[0] = var7_5;
                    this.v(v7);
                    v8 = new Object[2];
                    v8[1] = "Use command to load: " + (String)ZkmStringPool.a("r", (Object)new Object[0], (long)-6895964895335814021L, (long)var3_3) + "load " + var19_14;
                    v8[0] = var7_5;
                    this.v(v8);
                    GLFW.glfwSetClipboardString((long)ConfigsPopup.l.getWindow().handle(), (CharSequence)var19_14);
                }
                catch (Exception v9) {
                    throw ZkmStringPool.a("r", (Object)v9, (long)-6897608159037083687L, (long)var3_3);
                }
            }
            catch (Exception var16_11) {
                v10 = new Object[2];
                v10[1] = "Error sharing config: " + var1_1;
                v10[0] = var13_8;
                this.w(v10);
                v11 = new Object[2];
                v11[1] = var11_7;
                v11[0] = var16_11;
                CollectionHolder.a(v11);
            }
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

