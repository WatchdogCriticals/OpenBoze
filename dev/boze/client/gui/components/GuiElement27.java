/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.GuiElement26;
import dev.boze.client.gui.popups.ChoosePopup;
import java.lang.invoke.CallSite;
import java.util.Objects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiElement27
extends GuiElement26 {
    public final ColorOption g;

    public GuiElement27(ChoosePopup choosePopup, String string, double d, double d2, double d3, double d4, ColorOption colorOption) {
        this.g = colorOption;
        Objects.requireNonNull(choosePopup);
        super(string, d, d2, d3, d4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        block6: {
            float f;
            block5: {
                ColorOption colorOption;
                long l = (Long)objectArray[0];
                f = ((Float)objectArray[1]).floatValue();
                this.g.getValue().fillOpacity = f;
                CallSite callSite = ZkmStringPool.a("r", (long)1572985931663328675L, (long)l);
                
                colorOption = this.g;
                if (callSite != false) break block5;
            
                {
                    if (!colorOption.isSingleOpacity()) break block6;
                }
                colorOption = this.g;
            }
            colorOption.getValue().outlineOpacity = f;
        }
    }

    @Override
    public float a(Object[] objectArray) {
        return this.g.getValue().fillOpacity;
    }

    @Override
    public float b(Object[] objectArray) {
        return 0.0f;
    }

    @Override
    public float c(Object[] objectArray) {
        return 1.0f;
    }

    @Override
    public float d(Object[] objectArray) {
        return 0.01f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void c(Object[] objectArray) {
        block6: {
            ColorOption$Value colorOption$Value;
            block5: {
                ColorOption colorOption;
                long l = (Long)objectArray[0];
                colorOption$Value = this.g.getDefaultValue();
                CallSite callSite = ZkmStringPool.a("r", (long)6361857135358524041L, (long)l);
                
                this.g.getValue().fillOpacity = colorOption$Value.fillOpacity;
                colorOption = this.g;
                if (callSite == false) break block5;
            
                {
                    if (!colorOption.isSingleOpacity()) break block6;
                }
                colorOption = this.g;
            }
            colorOption.getValue().outlineOpacity = colorOption$Value.fillOpacity;
        }
    }
}

