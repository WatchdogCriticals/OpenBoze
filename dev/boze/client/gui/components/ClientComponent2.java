/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.client.module.ClientModule;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ValueSetting2;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.utils.access.ClientAccessor8;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent2
extends dev.boze.api.option.SliderOption
implements ClientAccessor8 {
    private final OptionBase a;
    private static final long e = 46442942404761L;

    public ClientComponent2(ClientModule clientModule, SliderOption sliderOption) {
        super(clientModule, sliderOption.a, sliderOption.b, sliderOption.a(new Object[0]), sliderOption.p, sliderOption.q, sliderOption.r);
        this.a = sliderOption;
    }

    public ClientComponent2(ClientModule clientModule, ValueSetting9 valueSetting9) {
        super(clientModule, valueSetting9.a, valueSetting9.b, valueSetting9.a(new Object[0]).doubleValue(), valueSetting9.p, valueSetting9.q, valueSetting9.r);
        this.a = valueSetting9;
    }

    public ClientComponent2(ClientModule clientModule, ValueSetting2 valueSetting2) {
        super(clientModule, valueSetting2.a, valueSetting2.b, valueSetting2.a(new Object[0]).doubleValue(), valueSetting2.p, valueSetting2.q, valueSetting2.r);
        this.a = valueSetting2;
    }

    @Override
    public Double getValue() {
        long l = e ^ 0x40776AE553A1L;
        long l2 = l ^ 0x527C553BAB61L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return ((Number)this.a.a(objectArray)).doubleValue();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public Double setValue(Double var1_1) {
        block9: {
            block8: {
                v0 = var2_2 = ClientComponent2.e ^ 65023114700769L;
                var4_3 = v0 ^ 56435863266179L;
                var6_4 = v0 ^ 66102596211814L;
                var12_5 = this.a;
                var8_6 = ZkmStringPool.a("r", (long)-250577352270442717L, (long)var2_2);
                
                if (!(var12_5 instanceof SliderOption)) break block8;
            
                var9_7 = (SliderOption)var12_5;
                v2 = new Object[2];
                v2[1] = var6_4;
                v2[0] = var1_1;
                var9_7.c(v2);
                break block9;
            }
            var12_5 = this.a;
            
            if (var12_5 instanceof ValueSetting9) {
            }
            ** GOTO lbl33
        
            var10_8 = (ValueSetting9)var12_5;
            
            var10_8.c(new Object[]{Float.valueOf(var1_1.floatValue())});
            break block9;
lbl33:
            // 1 sources

            v4 = this;
        
            var12_5 = v4.a;
            if (var12_5 instanceof ValueSetting2) {
                var11_9 = (ValueSetting2)var12_5;
                v6 = new Object[2];
                v6[1] = var4_3;
                v6[0] = (int)Math.round(var1_1);
                var11_9.c(v6);
            }
        }
        return this.getValue();
    }

    @Override
    public Double reset() {
        long l = e ^ 0x13B9EAEB26F7L;
        long l2 = l ^ 0x669C3F0ABFC5L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.a.b(objectArray);
        return this.getValue();
    }

    @Override
    public boolean isParent() {
        long l = e ^ 0xC9CD666E823L;
        long l2 = l ^ 0x24121AB1AF36L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        return this.a.a(objectArray);
    }

    @Override
    public OptionBase a(Object[] objectArray) {
        return this.a;
    }

    @Override
    public Object reset() {
        return this.reset();
    }

    @Override
    public Object setValue(Object object) {
        return this.setValue((Double)object);
    }

    @Override
    public Object getValue() {
        return this.getValue();
    }
}

