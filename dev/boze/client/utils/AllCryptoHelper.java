/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.utils;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConfigProfileMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.enums.ModuleCategoryMode;
import dev.boze.client.gui.components.ClientComponent45;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.instances.impl.ClientColorBindingImpl;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.systems.modules.client.Colors;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.ModeModuleHelper;
import dev.boze.client.utils.data.VersionInfo;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class AllCryptoHelper {
    public static boolean a;
    private static final long b;
    private static final Map e;
    private static final long f;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static CompoundTag a(Object[] var0) {
        block38: {
            var1_1 = (Module)var0[0];
            var2_2 = (Long)var0[1];
            v0 = var2_2 = AllCryptoHelper.b ^ var2_2;
            var4_3 = v0 ^ 93706942066991L;
            var6_4 = v0 ^ 42022109039552L;
            var8_5 = v0 ^ 68896703056778L;
            var10_6 = v0 ^ 71049904701094L;
            var13_7 = new CompoundTag();
            v1 = new Object[1];
            v1[0] = var6_4;
            var14_8 = ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)v1, (long)4012353272952574652L, (long)var2_2);
            var12_9 = ZkmStringPool.a("r", (long)3942745245833474272L, (long)var2_2);
            v2 = var14_8;
            {
                catch (MatchException v3) {
                    throw ZkmStringPool.a("r", (Object)v3, (long)3855237026462466167L, (long)var2_2);
                }
                ** try [egrp 1[TRYBLOCK] [3 : 104->133)] { 
lbl22:
                // 1 sources

                if (v2 != null) {
                    var13_7.put("main", (Tag)var14_8);
                }
            }
lbl26:
            // 1 sources

            catch (MatchException v4) {
                throw ZkmStringPool.a("r", (Object)v4, (long)3855237026462466167L, (long)var2_2);
            }
            v5 = new Object[1];
            v5[0] = var4_3;
            var15_10 = ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)v5, (long)3800376545691971822L, (long)var2_2);
            v6 = var15_10;
            {
                catch (MatchException v7) {
                    throw ZkmStringPool.a("r", (Object)v7, (long)3855237026462466167L, (long)var2_2);
                }
                ** try [egrp 3[TRYBLOCK] [7 : 172->200)] { 
lbl38:
                // 1 sources

                if (v6 != null) {
                    var13_7.put("visuals", (Tag)var15_10);
                }
            }
lbl41:
            // 1 sources

            catch (MatchException v8) {
                throw ZkmStringPool.a("r", (Object)v8, (long)3855237026462466167L, (long)var2_2);
            }
            v9 = var1_1;
            {
                catch (MatchException v10) {
                    throw ZkmStringPool.a("r", (Object)v10, (long)3855237026462466167L, (long)var2_2);
                }
                ** try [egrp 5[TRYBLOCK] [11 : 212->238)] { 
lbl49:
                // 1 sources

                if (v9.h != MainVisualsMode.Client) break block38;
                v11 = var1_1;
            }
lbl52:
            // 1 sources

            catch (MatchException v12) {
                throw ZkmStringPool.a("r", (Object)v12, (long)3855237026462466167L, (long)var2_2);
            }
            v13 = new Object[1];
            v13[0] = var10_6;
            var16_11 = ZkmStringPool.a("\u00fd", (Object)v11, (Object)v13, (long)3754269097696263707L, (long)var2_2);
            v14 = var16_11;
            {
                catch (MatchException v15) {
                    throw ZkmStringPool.a("r", (Object)v15, (long)3855237026462466167L, (long)var2_2);
                }
                ** try [egrp 7[TRYBLOCK] [15 : 276->304)] { 
lbl64:
                // 1 sources

                if (v14 != null) {
                    var13_7.put("client", (Tag)var16_11);
                }
            }
lbl67:
            // 1 sources

            catch (MatchException v16) {
                throw ZkmStringPool.a("r", (Object)v16, (long)3855237026462466167L, (long)var2_2);
            }
        }
        var16_11 = null;
        var17_12 = ZkmStringPool.a("\u00fd", (Object)var1_1, (Object)new Object[0], (long)3914797675577945967L, (long)var2_2).iterator();
        while (var17_12.hasNext()) {
            block39: {
                var18_13 = (OptionBase)var17_12.next();
                v17 = var18_13;
                {
                    catch (MatchException v18) {
                        throw ZkmStringPool.a("r", (Object)v18, (long)3855237026462466167L, (long)var2_2);
                    }
                    ** try [egrp 9[TRYBLOCK] [21 : 376->400)] { 
lbl80:
                    // 1 sources

                    if (!(v17 instanceof ClientColorBindingImpl)) continue;
                    v19 = var18_13;
                }
lbl83:
                // 1 sources

                catch (MatchException v20) {
                    throw ZkmStringPool.a("r", (Object)v20, (long)3855237026462466167L, (long)var2_2);
                }
                var19_14 = (ClientColorBindingImpl)v19;
                v21 = var16_11;
                {
                    catch (MatchException v22) {
                        throw ZkmStringPool.a("r", (Object)v22, (long)3855237026462466167L, (long)var2_2);
                    }
                    ** try [egrp 11[TRYBLOCK] [25 : 417->443)] { 
lbl92:
                    // 1 sources

                    if (v21 != null) break block39;
                    v23 = new CompoundTag();
                }
lbl95:
                // 1 sources

                catch (MatchException v24) {
                    throw ZkmStringPool.a("r", (Object)v24, (long)3855237026462466167L, (long)var2_2);
                }
                var16_11 = v23;
            }
            var20_15 = var19_14.a((Object[])new Object[0]).a;
            var21_16 = Colors.x.y;
            synchronized (var21_16) {
                var22_17 = (ClientComponent79)Colors.x.y.get(var20_15);
                
                if (var22_17 != null) {
                    v25 = new Object[1];
                    v25[0] = var8_5;
                    var16_11.put(var20_15, (Tag)var22_17.e(v25));
                }
            
            }
        }
        
        v27 = var16_11;
    
        {
            if (v27 == null) return var13_7;
        }
        var13_7.put("colors", (Tag)var16_11);
        return var13_7;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        block34: {
            var4_1 = (Module)var0[0];
            var1_2 = (CompoundTag)var0[1];
            var2_3 = (Long)var0[2];
            v0 = var2_3 = AllCryptoHelper.b ^ var2_3;
            var5_4 = v0 ^ 11203848460316L;
            var7_5 = v0 ^ 867290973425L;
            v1 = v0 ^ 17761734733795L;
            var9_6 = (int)(v1 >>> 48);
            var10_7 = (int)(v1 << 16 >>> 48);
            var11_8 = (int)(v1 << 32 >>> 32);
            v2 = v0 ^ 98467613954473L;
            var12_9 = v2 >>> 32;
            var14_10 = (int)(v2 << 32 >>> 32);
            var15_11 = ZkmStringPool.a("r", (long)-4119321147236597630L, (long)var2_3);
            
            v3 = new Object[4];
            v3[3] = var1_2;
            v3[2] = var4_1.c;
            v3[1] = var7_5;
            v3[0] = var4_1;
            if (!ModeModuleHelper.e(v3)) {
                return;
            }
        
            AllCryptoHelper.a = true;
            try {
                var16_12 = var1_2.getCompound("colors").orElse(null);
                
                if (var16_12 == null) break block34;
            
                var17_13 = var16_12.keySet().iterator();
            }
            catch (Throwable var23_18) {
                AllCryptoHelper.a = false;
                throw var23_18;
            }
            while (var17_13.hasNext()) {
                var18_14 = (String)var17_13.next();
                v6 = var16_12.getCompound(var18_14);
                {
                    catch (MatchException v7) {
                        throw ZkmStringPool.a("r", (Object)v7, (long)-4187565407675322347L, (long)var2_3);
                    }
                }
                
                if (!v6.isPresent()) {
                    continue;
                }
            
                var19_15 = (CompoundTag)var16_12.getCompound(var18_14).get();
                var20_16 = var19_15.getIntOr("type", 0);
                var21_17 = Colors.x.y;
                synchronized (var21_17) {
                    block38: {
                        block39: {
                            block36: {
                                if (Colors.x.y.size() < (int)AllCryptoHelper.f) break block36;
                                {
                                    catch (MatchException v9) {
                                        throw ZkmStringPool.a("r", (Object)v9, (long)-4187565407675322347L, (long)var2_3);
                                    }
                                }
                                
                                if (Colors.x.y.containsKey(var18_14)) break block36;
                            
                                continue;
                            }
                            if (var20_16 != 0) ** GOTO lbl82
                            {
                                catch (MatchException v11) {
                                    throw ZkmStringPool.a("r", (Object)v11, (long)-4187565407675322347L, (long)var2_3);
                                }
                            }
                            
                            Colors.x.y.put(var18_14, new IntState5(var19_15, (short)var9_6, (short)var10_7, var11_8));
                            break block38;
lbl82:
                            // 1 sources

                            v12 = var20_16;
                        
                            v14 = 1;
                            {
                                catch (MatchException v15) {
                                    throw ZkmStringPool.a("r", (Object)v15, (long)-4187565407675322347L, (long)var2_3);
                                }
                            }
                            if (v12 == v14) {
                                break block39;
                            }
                            ** GOTO lbl101
                        }
                        
                        Colors.x.y.put(var18_14, new ISO88591CryptoHelper2(var19_15, var12_9, var14_10));
                        break block38;
                        catch (MatchException v16) {
                            throw ZkmStringPool.a("r", (Object)v16, (long)-4187565407675322347L, (long)var2_3);
                        }
lbl101:
                        // 1 sources

                        v17 = var20_16;
                        v18 = 2;
                    
                        
                        if (v17 == v18) {
                            Colors.x.y.put(var18_14, new LYr4ZbCryptoHelper(var5_4, var18_14, var19_15));
                        }
                    
                    }
                }
            }
        }
        var1_2.getCompound("main").ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, a(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)var4_1));
        var1_2.getCompound("visuals").ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, b(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)var4_1));
        var1_2.getCompound("client").ifPresent((Consumer<CompoundTag>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, d(net.minecraft.nbt.CompoundTag ), (Lnet/minecraft/nbt/CompoundTag;)V)((Module)var4_1));
        AllCryptoHelper.a = false;
    }

    public static void b(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        long l = (Long)objectArray[1];
        String string = (String)objectArray[2];
        long l2 = l = b ^ l;
        long l3 = l2 ^ 0x7BE5247C3915L;
        long l4 = l2 ^ 0x3E3C1E38D897L;
        long l5 = l2 ^ 0x39D8BAEC1D3FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l4;
        objectArray2[1] = module;
        objectArray2[0] = string;
        CompoundTag compoundTag = AllCryptoHelper.b(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = module;
        CompoundTag compoundTag2 = AllCryptoHelper.a(objectArray3);
        CompoundTag compoundTag3 = new CompoundTag();
        compoundTag3.put("v2.info", (Tag)compoundTag);
        compoundTag3.put("v2.data", (Tag)compoundTag2);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = ConfigProfileMode.CONFIG;
        objectArray4[2] = compoundTag3;
        objectArray4[1] = l5;
        objectArray4[0] = string + "." + module.c;
        GETFileHelper.f(objectArray4);
    }

    public static void c(Object[] objectArray) {
        CompoundTag compoundTag;
        CompoundTag compoundTag2;
        CompoundTag compoundTag3;
        long l;
        String string;
        block4: {
            string = (String)objectArray[0];
            long l2 = (Long)objectArray[1];
            long l3 = l2 = b ^ l2;
            long l4 = l3 ^ 0x27DA0D3614C1L;
            long l5 = l3 ^ 0x4369B4CAB402L;
            l = l3 ^ 0x1542A5A9028L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l4;
            objectArray2[0] = string;
            compoundTag3 = AllCryptoHelper.c(objectArray2);
            compoundTag2 = new CompoundTag();
            CallSite callSite = ZkmStringPool.a("r", (long)3539251300281564185L, (long)l2);
            for (Module module : ((ClientComponent45)((Object)ZkmStringPool.a("r", (Object)new Object[0], (long)3606034992001132397L, (long)l2))).a) {
                
                compoundTag = compoundTag2;
                if (callSite != false) {
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l5;
                    objectArray3[0] = module;
                    compoundTag.put(module.c, (Tag)AllCryptoHelper.a(objectArray3));
                    continue;
                }
                break block4;
            
            }
            compoundTag = new CompoundTag();
        }
        CompoundTag compoundTag4 = compoundTag;
        compoundTag4.put("v2.info", (Tag)compoundTag3);
        compoundTag4.put("v2.modules", (Tag)compoundTag2);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = ConfigProfileMode.CONFIG;
        objectArray4[2] = compoundTag4;
        objectArray4[1] = l;
        objectArray4[0] = string + ".All";
        GETFileHelper.f(objectArray4);
    }

    public static CompoundTag b(Object[] objectArray) {
        String string = (String)objectArray[0];
        Module module = (Module)objectArray[1];
        ((Long)objectArray[2]).longValue();
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putString("name", string);
        compoundTag.putString("type", ModuleCategoryMode.Module.name());
        compoundTag.putString("module", module.c);
        compoundTag.putString("version", VersionInfo.a);
        compoundTag.putLong("timestamp", System.currentTimeMillis());
        return compoundTag;
    }

    public static CompoundTag c(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putString("name", string);
        compoundTag.putString("type", ModuleCategoryMode.Full.name());
        compoundTag.putString("version", VersionInfo.a);
        compoundTag.putLong("timestamp", System.currentTimeMillis());
        return compoundTag;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 42275263263551L;
        e = new HashMap(13);
        long l = b ^ 0x51D994472E30L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1282082082110906154L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = false;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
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

