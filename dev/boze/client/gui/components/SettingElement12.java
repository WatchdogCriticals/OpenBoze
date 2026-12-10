/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.api.option.ColorOption;
import dev.boze.api.render.ClientColor;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.popups.ChoosePopup;
import dev.boze.client.gui.screens.ClickGuiScreen;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement12
extends GuiHelper5
implements MinecraftAccessor {
    private final ColorOption m;
    private double n;
    private static final long o = 8101998019814L;
    private static final Map r = new HashMap(13);

    public SettingElement12(ColorOption colorOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(colorOption, guiHelper4, d, d2, d3, d4);
        this.m = colorOption;
        this.n = d4;
    }

    @Override
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
        int n = (Integer)objectArray[2];
        int n2 = (Integer)objectArray[3];
        float f = ((Float)objectArray[4]).floatValue();
        long l2 = l;
        long l3 = l2 ^ 0x78A65755D918L;
        long l4 = l2 ^ 0x42E2D734A059L;
        long l5 = l2 ^ 0x7AA03220802L;
        long l6 = l2 ^ 0x28D5457A569FL;
        long l7 = l2 ^ 0x67DB84E8A30EL;
        long l8 = l2 ^ 0x5DC22B6A05DDL;
        long l9 = l2 ^ 0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = (double)ZkmStringPool.a("r", (Object)new Object[0], (long)1574018125146800188L, (long)l);
        this.n = this.g = SettingElement12.a(objectArray2);
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = Float.valueOf(f);
        objectArray3[3] = n2;
        objectArray3[2] = n;
        objectArray3[1] = guiGraphicsExtractor;
        objectArray3[0] = l9;
        super.a(objectArray3);
        this.j = ZkmStringPool.a("r", (Object)new Object[0], (long)1600880649837285806L, (long)l);
        Object[] objectArray4 = new Object[6];
        objectArray4[5] = this.j;
        objectArray4[4] = this.g;
        objectArray4[3] = this.f;
        objectArray4[2] = this.e;
        objectArray4[1] = l5;
        objectArray4[0] = this.d;
        FloatState5.g(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l6;
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l6;
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l3;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = l7;
        objectArray8[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)1502414597972910096L, (long)l);
        objectArray8[2] = this.e + this.n / 2.0 - ClientAccessor23.a(objectArray6).h(objectArray7) / 2.0;
        objectArray8[1] = this.d + 6.0 * a;
        objectArray8[0] = this.b;
        ClientAccessor23.a(objectArray5).j(objectArray8);
        double d = 0.0;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = l4;
        objectArray9[0] = this.m.getValue().color;
        ClientComponent79 clientComponent79 = this.a(objectArray9);
        
        if (clientComponent79 != null) {
            Object[] objectArray10 = new Object[7];
            objectArray10[6] = Float.valueOf(1.0f);
            objectArray10[5] = clientComponent79;
            objectArray10[4] = a * 6.0;
            objectArray10[3] = l8;
            objectArray10[2] = a * 6.0;
            objectArray10[1] = this.e + this.n * 0.5 - a * 3.0;
            objectArray10[0] = this.d + this.f - a * 12.0 - d;
            FloatState5.j(objectArray10);
        }
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        block12: {
            block13: {
                var3_2 = (Double)var1_1[0];
                var5_3 = (Double)var1_1[1];
                var7_4 = (Long)var1_1[2];
                var2_5 = (Integer)var1_1[3];
                v0 = var7_4;
                var9_6 = v0 ^ 59813168830845L;
                var11_7 = v0 ^ 135202893088832L;
                var13_8 = v0 ^ 0L;
                var15_9 = v0 ^ 19681506088266L;
                var17_10 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                
                v1 = new Object[7];
                v1[6] = this.n;
                v1[5] = this.f;
                v1[4] = var11_7;
                v1[3] = this.e;
                v1[2] = this.d;
                v1[1] = var5_3;
                v1[0] = var3_2;
                v2 = SettingElement12.f(v1);
                if (var17_10 == null) break block12;
            
                {
                    if (!v2) break block13;
                    ** if (var2_5 != 0) goto lbl55
                }
lbl-1000:
                // 1 sources

                {
                    SettingElement12.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    v7 = new Object[2];
                    v7[1] = var15_9;
                    v7[0] = new ChoosePopup(var9_6, this.m);
                    ClickGuiScreen.j.a(v7);
                    return true;
                }
            }
            v8 = new Object[4];
            v8[3] = var2_5;
            v8[2] = var13_8;
            v8[1] = var5_3;
            v8[0] = var3_2;
            v2 = super.a(v8);
        }
        return v2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private ClientComponent79 a(Object[] objectArray) {
        String string;
        ClientColor clientColor;
        CallSite callSite;
        long l;
        block13: {
            ClientColor clientColor2;
            block14: {
                block11: {
                    block12: {
                        clientColor2 = (ClientColor)objectArray[0];
                        l = (Long)objectArray[1];
                        l = o ^ l;
                        callSite = ZkmStringPool.a("r", (long)8244305440528655865L, (long)l);
                        
                        clientColor = clientColor2;
                        if (callSite == null) break block11;
                        if (!(clientColor instanceof StringState)) break block12;
                    
                        StringState stringState = (StringState)clientColor2;
                        return stringState.a(new Object[0]);
                    }
                    clientColor = clientColor2;
                }
                if (callSite == null) break block13;
                {
                    catch (MatchException matchException) {
                        throw ZkmStringPool.a("r", (Object)matchException, (long)8322846605576384167L, (long)l);
                    }
                }
                
                if (clientColor != null) break block14;
                return null;
            
            }
            clientColor = clientColor2;
        }
        if ((string = clientColor.getIdentifier()) == null) return new IntState5(255, 255, 255);
        HashMap hashMap = Colors.x.y;
        synchronized (hashMap) {
            ClientComponent79 clientComponent79 = (ClientComponent79)Colors.x.y.get(string);
            
            if (callSite == null) return new IntState5(255, 255, 255);
            if (clientComponent79 == null) return new IntState5(255, 255, 255);
        
            return clientComponent79;
        }
    }
}

