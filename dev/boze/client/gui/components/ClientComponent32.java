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

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.GuiHelper3;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent32
extends GuiHelper3
implements MinecraftAccessor {
    private final ToggleOption m;
    private double n = 0.0;
    private static final Map q = new HashMap(13);

    public ClientComponent32(ToggleOption toggleOption, GuiHelper4 guiHelper4, double d, double d2, double d3, double d4) {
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[CATCHBLOCK], 29[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean a(Object[] objectArray) {
        boolean bl;
        block34: {
            long l;
            int n;
            double d;
            double d2;
            block35: {
                boolean bl2;
                d2 = (Double)objectArray[0];
                d = (Double)objectArray[1];
                long l2 = (Long)objectArray[2];
                n = (Integer)objectArray[3];
                long l3 = l2;
                long l4 = l3 ^ 0x67730132B41BL;
                long l5 = l3 ^ 0x7AF7606A4840L;
                long l6 = l3 ^ 0x309880A020C9L;
                long l7 = l3 ^ 0x2823D7C3400CL;
                l = l3 ^ 0L;
                CallSite callSite = ZkmStringPool.a("r", (long)194776995417134371L, (long)l2);
                
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l7;
                bl = this.m.d(objectArray2);
                if (callSite == null) break block34;
            
                {
                    if (!bl) break block35;
                    Object[] objectArray3 = new Object[7];
                    objectArray3[6] = this.g;
                    objectArray3[5] = this.f;
                    objectArray3[4] = l5;
                    objectArray3[3] = this.e;
                    objectArray3[2] = this.d;
                    objectArray3[1] = d;
                    objectArray3[0] = d2;
                    bl2 = ClientComponent32.f(objectArray3);
                }
                if (!bl2) break block35;
                if (n == 0) {
                    this.k.a(new Object[0]);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = !this.m.a().booleanValue();
                    objectArray4[0] = l4;
                    this.m.a(objectArray4);
                    ClientComponent32.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
                    return true;
                }
                
                
                if (n != 1) break block35;
            
            
                {
                    Object[] objectArray5 = new Object[1];
                    objectArray5[0] = l6;
                    if (!this.m.b(objectArray5)) break block35;
                }
                this.k.a(new Object[0]);
                this.m.c(new Object[]{!this.m.c(new Object[0])});
                return true;
            }
            Object[] objectArray6 = new Object[4];
            objectArray6[3] = n;
            objectArray6[2] = l;
            objectArray6[1] = d;
            objectArray6[0] = d2;
            bl = super.a(objectArray6);
        }
        return bl;
    }
}

