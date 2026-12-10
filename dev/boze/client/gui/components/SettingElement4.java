/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.core.Holder
 *  net.minecraft.sounds.SoundEvents
 */
package dev.boze.client.gui.components;

import dev.boze.api.option.ToggleOption;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.GuiHelper5;
import dev.boze.client.utils.access.ClientAccessor8;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class SettingElement4
extends GuiHelper5
implements MinecraftAccessor {
    private final ToggleOption m;
    private double n = 0.0;
    public boolean o = false;
    private static final Map r = new HashMap(13);

    public SettingElement4(ToggleOption toggleOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
        super(toggleOption, guiHelper4, d, d2, d3, d4);
        this.m = toggleOption;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [26[CATCHBLOCK]], but top level block is 3[TRYBLOCK]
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] var1_1) {
        block28: {
            block29: {
                var3_2 = (Double)var1_1[0];
                var5_3 = (Double)var1_1[1];
                var7_4 = (Long)var1_1[2];
                var2_5 = (Integer)var1_1[3];
                v0 = var7_4;
                var9_6 = v0 ^ 135202893088832L;
                var11_7 = v0 ^ 20136100732976L;
                var13_8 = v0 ^ 0L;
                var15_9 = ZkmStringPool.a("r", (long)194776995417134371L, (long)var7_4);
                
                v1 = new Object[7];
                v1[6] = this.g;
                v1[5] = this.f;
                v1[4] = var9_6;
                v1[3] = this.e;
                v1[2] = this.d;
                v1[1] = var5_3;
                v1[0] = var3_2;
                v2 = SettingElement4.f(v1);
                if (var15_9 == null) break block28;
            
                {
                    if (!v2) break block29;
                    ** if (var2_5 != 0) goto lbl54
                }
lbl-1000:
                // 1 sources

                {
                    this.k.a(new Object[0]);
                    this.m.setValue(this.m.getValue() == false);
                    SettingElement4.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
lbl54:
                // 1 sources

                
                
                if (var2_5 != 1) break block29;
            
            
                {
                    v13 = new Object[2];
                    v13[1] = this.m;
                    v13[0] = var11_7;
                    if (!ClientAccessor8.a(v13)) break block29;
                }
                this.k.a(new Object[0]);
                this.o = this.o == false;
                return true;
            }
            v14 = new Object[4];
            v14[3] = var2_5;
            v14[2] = var13_8;
            v14[1] = var5_3;
            v14[0] = var3_2;
            v2 = super.a(v14);
        }
        return v2;
    }
}

