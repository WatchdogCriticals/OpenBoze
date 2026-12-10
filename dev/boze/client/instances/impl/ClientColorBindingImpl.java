/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.FloatArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.nbt.CompoundTag
 */
package dev.boze.client.instances.impl;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.api.render.ClientColorBinding;
import dev.boze.client.command.arguments.ColorArgument;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ALLSimpleMode;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.state.StringState9;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientColorBindingImpl
extends OptionBase
implements ClientColorBinding {
    private ALLSimpleMode n;
    public boolean o;
    private StringState9 p;
    public final ClientComponent79 q;
    public final float r;
    public final float s;
    private static final long u = 60481648114333L;
    private static final Map B;

    public ClientColorBindingImpl(String string, StringState9 stringState9, String string2) {
        super(string, string2);
        this.n = ALLSimpleMode.ALL;
        this.o = false;
        this.p = stringState9.a(new Object[0]);
        this.q = stringState9.b;
        this.r = stringState9.c;
        this.s = stringState9.d;
        this.p.b.a(new Object[]{this});
    }

    public ClientColorBindingImpl(String string, StringState9 stringState9, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = ALLSimpleMode.ALL;
        this.o = false;
        this.p = stringState9.a(new Object[0]);
        this.q = stringState9.b;
        this.r = stringState9.c;
        this.s = stringState9.d;
        this.p.b.a(new Object[]{this});
    }

    public ClientColorBindingImpl(long l, String string, StringState9 stringState9, String string2, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x255A9BF0EE13L;
        super(string, string2, optionBase, l2);
        this.n = ALLSimpleMode.ALL;
        this.o = false;
        this.p = stringState9.a(new Object[0]);
        this.q = stringState9.b;
        this.r = stringState9.c;
        this.s = stringState9.d;
        this.p.b.a(new Object[]{this});
    }

    public ClientColorBindingImpl(long l, String string, StringState9 stringState9, String string2, BooleanSupplier booleanSupplier, OptionBase optionBase) {
        long l2 = (l = u ^ l) ^ 0x6E6E7AFC8C32L;
        super(string, string2, l2, booleanSupplier, optionBase);
        this.n = ALLSimpleMode.ALL;
        this.o = false;
        this.p = stringState9.a(new Object[0]);
        this.q = stringState9.b;
        this.r = stringState9.c;
        this.s = stringState9.d;
        this.p.b.a(new Object[]{this});
    }

    public void h(Object[] objectArray) {
        ALLSimpleMode aLLSimpleMode = (ALLSimpleMode)((Object)objectArray[0]);
        this.n = aLLSimpleMode;
    }

    public ALLSimpleMode a(Object[] objectArray) {
        return this.n;
    }

    /*
     * Exception decompiling
     */
    public boolean h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
    public boolean g(Object[] objectArray) {
        long l;
        LiteralArgumentBuilder literalArgumentBuilder;
        block5: {
            boolean bl;
            long l2 = (Long)objectArray[0];
            literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
            l = l2 ^ 0x6EB618ECFFC3L;
            CallSite callSite = ZkmStringPool.a("r", (long)6702912528979433688L, (long)l2);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = ColorArgument.a(new Object[0]);
            objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>";
            literalArgumentBuilder.then(ClientColorBindingImpl.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)}).then(ClientColorBindingImpl.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>"}).then(ClientColorBindingImpl.a(objectArray3).executes(commandContext -> {
                long l = u ^ 0x47FB851824B3L;
                long l2 = l ^ 0x3C767279293EL;
                String string = (String)commandContext.getArgument("color", String.class);
                HashMap hashMap = Colors.x.y;
                synchronized (hashMap) {
                    ClientComponent79 clientComponent79 = (ClientComponent79)Colors.x.y.get(string);
                    Object[] objectArray = new Object[2];
                    objectArray[1] = new StringState9(string, clientComponent79, this.a((Object[])new Object[0]).c, this.a((Object[])new Object[0]).d);
                    objectArray[0] = l2;
                    this.c(objectArray);
                }
                return 1;
            }))));
            CallSite callSite2 = callSite;
            
            bl = this.o;
            if (callSite2 != false) return bl;
        
            {
                if (!bl) break block5;
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = FloatArgumentType.floatArg((float)0.0f, (float)1.0f);
            objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>";
            literalArgumentBuilder.then(ClientColorBindingImpl.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)}).then(ClientColorBindingImpl.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>"}).then(ClientColorBindingImpl.a(objectArray5).executes(commandContext -> {
                float f;
                this.a((Object[])new Object[0]).c = f = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"opacity");
                return 1;
            }))));
            return true;
        }
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = FloatArgumentType.floatArg((float)0.0f, (float)1.0f);
        objectArray7[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>";
        literalArgumentBuilder.then(ClientColorBindingImpl.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)}).then(ClientColorBindingImpl.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>"}).then(ClientColorBindingImpl.a(objectArray7).executes(commandContext -> {
            float f;
            this.a((Object[])new Object[0]).c = f = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"fill");
            return 1;
        }))));
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = FloatArgumentType.floatArg((float)0.0f, (float)1.0f);
        objectArray9[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>";
        literalArgumentBuilder.then(ClientColorBindingImpl.a(new Object[]{((String)this.a(objectArray8)).toLowerCase(Locale.ROOT)}).then(ClientColorBindingImpl.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rt.g>"}).then(ClientColorBindingImpl.a(objectArray9).executes(commandContext -> {
            float f;
            this.a((Object[])new Object[0]).d = f = FloatArgumentType.getFloat((CommandContext)commandContext, (String)"outline");
            return 1;
        }))));
        return true;
    }

    @Override
    public StringState9 a(Object[] objectArray) {
        return this.p;
    }

    @Override
    public StringState9 b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l = u ^ l) ^ 0x60B01061552FL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this;
        objectArray2[0] = l2;
        this.p.b.b(objectArray2);
        this.q.a(new Object[]{this});
        this.p = new StringState9("_default", this.q, this.r, this.s);
        return this.p;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public StringState9 c(Object[] objectArray) {
        ClientColorBindingImpl clientColorBindingImpl;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                StringState9 stringState9 = (StringState9)objectArray[1];
                long l2 = (l = u ^ l) ^ 0x15E96A135BDL;
                CallSite callSite = ZkmStringPool.a("r", (long)678079291686400913L, (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = this;
                objectArray2[0] = l2;
                this.p.b.b(objectArray2);
                CallSite callSite2 = callSite;
                
                this.p = stringState9;
                this.p.b.a(new Object[]{this});
                clientColorBindingImpl = this;
                if (callSite2 == false) break block5;
            
                {
                    if (clientColorBindingImpl.h == null) break block6;
                }
                this.h.accept(this.p);
            }
            clientColorBindingImpl = this;
        }
        return clientColorBindingImpl.p;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("color", this.p.a);
        compoundTag.putFloat("fillOpacity", this.p.c);
        compoundTag.putFloat("outlineOpacity", this.p.d);
        return compoundTag;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public StringState9 d(Object[] objectArray) {
        block10: {
            CompoundTag compoundTag;
            block11: {
                String string;
                long l;
                long l2;
                block12: {
                    l2 = (Long)objectArray[0];
                    compoundTag = (CompoundTag)objectArray[1];
                    long l3 = l2 = u ^ l2;
                    l = l3 ^ 0x56AF7B117BF2L;
                    long l4 = l3 ^ 0x3741FDD11B60L;
                    CallSite callSite = ZkmStringPool.a("r", (long)-3890100345669349410L, (long)l2);
                    
                    if (callSite != false) break block10;
                    if (!compoundTag.getString("color").isPresent()) break block11;
                
                    string = (String)compoundTag.getString("color").get();
                    
                    if (!string.startsWith("_default")) break block12;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    this.b(objectArray2);
                    this.p.c = compoundTag.getFloatOr("fillOpacity", this.p.c);
                    this.p.d = compoundTag.getFloatOr("outlineOpacity", this.p.d);
                
                    return this.p;
                }
                HashMap hashMap = Colors.x.y;
                synchronized (hashMap) {
                    ClientComponent79 clientComponent79 = (ClientComponent79)Colors.x.y.get(string);
                    
                    if (clientComponent79 != null) {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = new StringState9(string, clientComponent79, this.p.c, this.p.d);
                        objectArray3[0] = l;
                        this.c(objectArray3);
                    }
                
                }
            }
            this.p.c = compoundTag.getFloatOr("fillOpacity", this.p.c);
            this.p.d = compoundTag.getFloatOr("outlineOpacity", this.p.d);
        }
        return this.p;
    }

    @Override
    public void onClientColorDeleted() {
        long l = u ^ 0x18616395DE89L;
        long l2 = l ^ 0x2021234B396L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        this.b(objectArray);
    }

    @Override
    public Object c(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = l ^ 0x75D71A8996B1L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = compoundTag;
        objectArray2[0] = l2;
        return this.d(objectArray2);
    }

    @Override
    public Object b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l ^ 0x727A0873D629L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return this.b(objectArray2);
    }

    @Override
    public Object a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return this.a(new Object[0]);
    }

    static {
        long l = u ^ 0x250935BC3611L;
        B = new HashMap(13);
        ZkmStringPool.a("r", (boolean)false, (long)-8549129431074942106L, (long)l);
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

