/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.gui.components;

import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventBind;
import dev.boze.api.event.EventHudRender;
import dev.boze.api.event.EventPacket$Receive;
import dev.boze.api.event.EventPacket$Send;
import dev.boze.api.event.EventWorldRender;
import dev.boze.api.utility.interaction.Interaction;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SequentialVanillaMode;
import dev.boze.client.gui.GuiHelper;
import dev.boze.client.gui.components.ClientComponent134;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.gui.components.ClientComponent8;
import dev.boze.client.renderer.RenderHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.state.KeyRepeatState;
import dev.boze.client.utils.state.ModuleState;
import dev.boze.client.utils.state.ModuleState10;
import dev.boze.client.utils.state.ModuleState11;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.orbit.EventHandler;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent38
implements MinecraftAccessor {
    private static final List a;
    private static final List b;
    private static int c;
    private static InteractionMode d;
    private static final long f;

    /*
     * Exception decompiling
     */
    @EventHandler(priority=4)
    public static void a(ClientComponent5 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 18[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler(priority=4)
    public static void a(ClientComponent8 clientComponent8) {
        long l;
        block5: {
            long l2 = f ^ 0x2A71D2ECC989L;
            l = l2 ^ 0x94D172CDC9CL;
            CallSite callSite = ZkmStringPool.a("r", (long)-1857576445578089260L, (long)l2);
            
            if (callSite == null) return;
        
            if (clientComponent8.b != SequentialVanillaMode.Vanilla) break block5;
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = a;
        objectArray[1] = InteractionMode.NCP;
        objectArray[0] = l;
        ClientComponent38.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = b;
        objectArray2[1] = InteractionMode.Grim;
        objectArray2[0] = l;
        ClientComponent38.a(objectArray2);
        c = -1;
        d = null;
    }

    @EventHandler
    public static void a(RenderHelper renderHelper) {
        BozeInstance.INSTANCE.post(EventWorldRender.get(renderHelper.b, renderHelper.c, renderHelper.e));
    }

    @EventHandler
    public static void a(GuiHelper guiHelper) {
        BozeInstance.INSTANCE.post(EventHudRender.get(guiHelper.b, guiHelper.e));
    }

    @EventHandler
    public static void a(ModuleState11 moduleState11) {
        long l = f ^ 0x67BF06937CBL;
        EventPacket$Send eventPacket$Send = new EventPacket$Send(moduleState11.c);
        
        BozeInstance.INSTANCE.post(eventPacket$Send);
        if (eventPacket$Send.isCancelled()) {
            moduleState11.b(new Object[]{true});
        }
    
    }

    @EventHandler
    public static void a(ModuleState10 moduleState10) {
        long l = f ^ 0x7107DAE30DAAL;
        EventPacket$Receive eventPacket$Receive = new EventPacket$Receive(moduleState10.c);
        
        BozeInstance.INSTANCE.post(eventPacket$Receive);
        if (eventPacket$Receive.isCancelled()) {
            moduleState10.b(new Object[]{true});
        }
    
    }

    @EventHandler
    public static void a(KeyRepeatState keyRepeatState) {
        long l = f ^ 0x3FDCC8781827L;
        long l2 = l ^ 0x3E6E8464B20FL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        EventBind eventBind = EventBind.get(keyRepeatState.d, keyRepeatState.g.a(objectArray), false, keyRepeatState.e);
        CallSite callSite = ZkmStringPool.a("r", (long)4005535967816170874L, (long)l);
        
        BozeInstance.INSTANCE.post(eventBind);
        if (eventBind.isCancelled()) {
            keyRepeatState.b(new Object[]{true});
        }
    
        
        if (ZkmStringPool.a("r", (long)3930089144516668674L, (long)l) != false) {
            ZkmStringPool.a("r", (Object)new String[2], (long)3986236085989708933L, (long)l);
        }
    
    }

    @EventHandler
    public static void a(ModuleState moduleState) {
        long l = f ^ 0x5318B1DA9CAAL;
        long l2 = l ^ 0x52AAFDC63682L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        EventBind eventBind = EventBind.get(moduleState.d, moduleState.f.a(objectArray), true, 0);
        
        BozeInstance.INSTANCE.post(eventBind);
        if (eventBind.isCancelled()) {
            moduleState.b(new Object[]{true});
        }
    
    }

    private static int a(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        l = f ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)7059013683381988122L, (long)l);
        for (int i = 0; i < list.size(); ++i) {
            
            boolean bl;
            
            bl = ((Interaction)list.get(i)).shouldRotate();
        
            if (!bl) continue;
        
            return i;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        InteractionMode interactionMode = (InteractionMode)((Object)objectArray[1]);
        List list = (List)objectArray[2];
        long l2 = (l = f ^ l) ^ 0x2F4873D77E79L;
        CallSite callSite = ZkmStringPool.a("r", (long)1155895453267761894L, (long)l);
        
        if (list.isEmpty()) {
            return;
        }
    
        
        n = d == interactionMode ? c : -1;
    
        int n2 = n;
        for (int i = 0; i < list.size(); ++i) {
            Interaction interaction;
            block14: {
                Interaction interaction2 = (Interaction)list.get(i);
                
                interaction = interaction2;
                if (callSite == null) break block14;
            
                if (interaction.shouldRotate() && i > n2) {
                    boolean bl;
                    float f = interaction2.getYaw();
                    float f2 = interaction2.getPitch();
                    
                    bl = interactionMode == InteractionMode.Grim;
                
                    Object[] objectArray2 = new Object[4];
                    objectArray2[3] = Float.valueOf(f2);
                    objectArray2[2] = l2;
                    objectArray2[1] = Float.valueOf(f);
                    objectArray2[0] = bl;
                    ClientComponent134.c(objectArray2);
                }
                interaction = interaction2;
            }
            interaction.run();
            if (callSite != null) continue;
        }
    }

    static {
        f = 10548380969646L;
        long l = f ^ 0x6566A261C8A4L;
        a = new ArrayList();
        b = new ArrayList();
        ZkmStringPool.a("r", (Object)new String[2], (long)-1742138637231111162L, (long)l);
        c = -1;
        d = null;
    }
}

