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
package dev.boze.client.gui.popups;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.AddCloseMode;
import dev.boze.client.gui.GuiHelper4;
import dev.boze.client.gui.components.GuiIcon;
import dev.boze.client.gui.popups.AddPopup3;
import dev.boze.client.settings.FriendsSetting;
import dev.boze.client.utils.access.ClientAccessor23;
import dev.boze.client.utils.state.FloatState5;
import dev.boze.client.utils.state.StringState20;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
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
public class SettingsPopup2
extends AddPopup3 {
    private final FriendsSetting r;
    private final ArrayList s;
    private static final long t = 118706467971183L;
    private static final Map w = new HashMap(13);

    public SettingsPopup2(long l, FriendsSetting friendsSetting) {
        long l2 = (l = t ^ l) ^ 0x54490DF04FC5L;
        super(l2, friendsSetting.a, AddCloseMode.TextAddClose, 0.1, 0.4);
        this.r = friendsSetting;
        this.p = "";
        this.s = new ArrayList(friendsSetting.a(new Object[0]));
    }

    @Override
    public int a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.s.size();
    }

    private int b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return this.s.size() - 1 - n;
    }

    @Override
    public void p(Object[] objectArray) {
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
        StringState20 stringState20 = (StringState20)this.s.get(this.b(new Object[]{n2}));
        String string = stringState20.a();
        
        d5 = d6;
        d4 = d7;
        d3 = d8;
        d2 = d9;
        n = 15;
        d = ZkmStringPool.a("r", (Object)new Object[0], (long)5582193954810802048L, (long)l) != false ? GuiHelper4.a * 2.0 : 0.0;
    
        Object[] objectArray2 = new Object[8];
        objectArray2[7] = ZkmStringPool.a("r", (Object)new Object[0], (long)5716134711965295032L, (long)l);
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
        objectArray6[0] = string;
        ClientAccessor23.a(objectArray3).j(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l9;
        double d10 = d6 + d8 - GuiHelper4.a * 6.0 - GuiIcon.PLAYERS_REMOVE.a(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l8;
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = ZkmStringPool.a("r", (Object)new Object[0], (long)5673577751529470581L, (long)l);
        objectArray9[2] = l5;
        objectArray9[1] = d7 + d9 * 0.5 - GuiIcon.PLAYERS_REMOVE.b(objectArray8) * 0.5;
        objectArray9[0] = d10;
        GuiIcon.PLAYERS_REMOVE.a(objectArray9);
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
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        ((Integer)objectArray[2]).intValue();
        double d = (Double)objectArray[3];
        double d2 = (Double)objectArray[4];
        double d3 = (Double)objectArray[5];
        double d4 = (Double)objectArray[6];
        double d5 = (Double)objectArray[7];
        double d6 = (Double)objectArray[8];
        long l2 = l;
        long l3 = l2 ^ 0x1E533E343B9FL;
        long l4 = l2 ^ 0x3E08CD16DC04L;
        long l5 = l2 ^ 0x25A415951BE2L;
        int n2 = this.b(new Object[]{n});
        CallSite callSite = ZkmStringPool.a("r", (long)-923516956716620968L, (long)l);
        StringState20 stringState20 = (StringState20)this.s.get(n2);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        double d7 = d + d3 - GuiHelper4.a * 6.0 - GuiIcon.PLAYERS_REMOVE.a(objectArray2);
        
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l4;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l4;
        Object[] objectArray6 = new Object[7];
        objectArray6[6] = GuiIcon.PLAYERS_REMOVE.b(objectArray5);
        objectArray6[5] = GuiIcon.PLAYERS_REMOVE.a(objectArray4);
        objectArray6[4] = l3;
        objectArray6[3] = d2 + d4 * 0.5 - GuiIcon.PLAYERS_REMOVE.b(objectArray3) * 0.5;
        objectArray6[2] = d7;
        objectArray6[1] = d6;
        objectArray6[0] = d5;
        bl = SettingsPopup2.e(objectArray6);
        if (callSite != false) return bl;
    
        {
            if (!bl) return false;
        }
        this.s.remove(n2);
        this.r.a(new Object[0]).remove(n2);
        SettingsPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        return true;
    }

    @Override
    public void r(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x3E29B8EEE3B5L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.p;
        this.t(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void t(Object[] var1_1) {
        block14: {
            block13: {
                block12: {
                    block11: {
                        var2_2 = (String)var1_1[0];
                        var3_3 = (Long)var1_1[1];
                        var3_3 = SettingsPopup2.t ^ var3_3;
                        var5_4 = ZkmStringPool.a("r", (long)-260164349233881437L, (long)var3_3);
                        
                        v0 = var2_2;
                        if (var5_4 == false) break block11;
                        if (v0 != null) {
                        }
                        ** GOTO lbl18
                    
                        v0 = var2_2;
                    }
                    
                    if (!v0.isEmpty()) break block12;
lbl18:
                    // 2 sources

                    return;
                
                }
                var6_5 = new StringState20(var2_2);
                
                v3 = this.s.contains(var6_5);
                if (var5_4 == false) break block13;
            
                {
                    if (v3) break block14;
                }
                this.s.add(var6_5);
                v3 = this.r.a(new Object[0]).add(var6_5);
            }
            this.p = "";
            SettingsPopup2.l.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((Holder)SoundEvents.UI_BUTTON_CLICK, (float)1.0f));
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean d(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @NONE, blocks:[20, 21, 30] lbl105 : CommentStatement: empty catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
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
    public void d(Object[] var1_1) {
        block45: {
            block46: {
                block43: {
                    block44: {
                        block41: {
                            block42: {
                                var3_2 = (Long)var1_1[0];
                                var2_3 = ((Integer)var1_1[1]).intValue();
                                var5_4 = ZkmStringPool.a("r", (long)-567171620992505770L, (long)var3_2);
                                
                                v0 = this.p.length();
                                v1 = 26;
                                if (var5_4 != false) break block41;
                            
                                {
                                    if (v0 >= v1) break block42;
                                    if (var2_3 < 'a') break block42;
                                }
                                if (var2_3 <= 'z') ** GOTO lbl76
                            }
                            v0 = var2_3;
                            v1 = 65;
                        }
                        
                        if (var5_4 != false) break block43;
                    
                        {
                            if (v0 < v1) break block44;
                            if (var2_3 <= 'Z') ** GOTO lbl76
                        }
                    }
                    v0 = var2_3;
                    v1 = 48;
                }
                
                if (var5_4 != false) break block45;
            
                {
                    if (v0 < v1) break block46;
                    if (var2_3 <= '9') ** GOTO lbl76
                }
            }
            v0 = var2_3;
            v1 = 95;
        }
        
        if (v0 != v1) return;
lbl76:
        // 4 sources

        this.p = this.p + var2_3;
        return;
    
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$keyPressed$0(int var1_1) {
        v0 = var2_2 = SettingsPopup2.t ^ 118892095129400L;
        var4_3 = v0 ^ 102933102664274L;
        var6_4 = v0 ^ 8509106437819L;
        var9_5 = (char)var1_1;
        var8_6 = ZkmStringPool.a("r", (long)-2109978564652793737L, (long)var2_2);
        
        v1 = var9_5;
    
        {
            if (v1 != '\n') ** GOTO lbl27
            if (this.p.length() <= 0) return;
        }
        
        v5 = new Object[2];
        v5[1] = var6_4;
        v5[0] = this.p;
        this.t(v5);
        return;
lbl27:
        // 1 sources

        v6 = new Object[2];
        v6[1] = (int)var9_5;
        v6[0] = var4_3;
        this.d(v6);
        return;
    
    }
}

