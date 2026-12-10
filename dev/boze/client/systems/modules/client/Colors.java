/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package dev.boze.client.systems.modules.client;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.MainVisualsMode;
import dev.boze.client.gui.components.ClientComponent79;
import dev.boze.client.gui.popups.SettingsPopup;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.LYr4ZbCryptoHelper;
import dev.boze.client.utils.state.IntState5;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

public class Colors
extends Module {
    public static final Colors x;
    public final HashMap y;
    private static final long z;
    private static final Map C;
    private static final long D;

    private Colors() {
        long l = z ^ 0x4B5CBAE8A001L;
        long l2 = l ^ 0x386CD2085ADDL;
        super("Colors", "Manage client colors", HudGraphMode.Client, l2, MainVisualsMode.Visuals);
        this.y = new HashMap();
        ZkmStringPool.a("\u00fd", (Object)this, (Object)new Object[]{() -> {
            long l = z ^ 0x194D6CEF8E3BL;
            long l2 = l ^ 0x7E1AD49310F5L;
            return new SettingsPopup("Manage Colors", this.y, l2);
        }}, (long)-2779764133067997030L, (long)l);
    }

    @Override
    public boolean n(Object[] objectArray) {
        ((Boolean)objectArray[0]).booleanValue();
        ((Long)objectArray[1]).longValue();
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l = z ^ l) ^ 0x101C83AC6FE5L;
        HashMap hashMap = this.y;
        synchronized (hashMap) {
            block6: {
                CallSite callSite = ZkmStringPool.a("r", (long)-2217352725189637730L, (long)l);
                ClientComponent79 clientComponent79 = (ClientComponent79)this.y.get(string);
                
                if (callSite != false) break;
                if (clientComponent79 == null) break block6;
            
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                clientComponent79.c(objectArray2);
                this.y.remove(string);
                return true;
            }
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CompoundTag b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0x6B909B7DBAA5L;
        long l4 = l2 ^ 0x6B909B7DBAA5L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CompoundTag compoundTag = super.e(objectArray2);
        CompoundTag compoundTag2 = new CompoundTag();
        CallSite callSite = ZkmStringPool.a("r", (long)-8787868422343643473L, (long)l);
        HashMap hashMap = this.y;
        synchronized (hashMap) {
            for (Map.Entry entry : this.y.entrySet()) {
                
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l4;
                compoundTag2.put((String)entry.getKey(), (Tag)((ClientComponent79)entry.getValue()).e(objectArray3));
                if (callSite == false) {
                    continue;
                }
                break;
            
            }
            compoundTag.put("colors", (Tag)compoundTag2);
            return compoundTag;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    public void b(CompoundTag var1_1) {
        block31: {
            v0 = var2_2 = Colors.z ^ 54907670293828L;
            var4_3 = v0 ^ 91815380454152L;
            v1 = v0 ^ 80911004138743L;
            var6_4 = (int)(v1 >>> 48);
            var7_5 = (int)(v1 << 16 >>> 48);
            var8_6 = (int)(v1 << 32 >>> 32);
            v2 = v0 ^ 273559683773L;
            var9_7 = v2 >>> 32;
            var11_8 = (int)(v2 << 32 >>> 32);
            var12_9 = ZkmStringPool.a("r", (long)-7759000230227952394L, (long)var2_2);
            
            if (!var1_1.getCompound("colors").isPresent()) break block31;
        
            var13_10 = (CompoundTag)var1_1.getCompound("colors").get();
            var14_11 = this.y;
            synchronized (var14_11) {
                this.y.clear();
                for (String var16_13 : var13_10.keySet()) {
                    block35: {
                        block33: {
                            v4 = var13_10.getCompound(var16_13);
                            {
                                catch (MatchException v5) {
                                    throw ZkmStringPool.a("r", (Object)v5, (long)-7529999270909392255L, (long)var2_2);
                                }
                            }
                            
                            if (!v4.isPresent()) {
                                continue;
                            }
                        
                            var17_14 = (CompoundTag)var13_10.getCompound(var16_13).get();
                            var18_15 = var17_14.getIntOr("type", 0);
                            v7 = this.y.size();
                            {
                                catch (MatchException v8) {
                                    throw ZkmStringPool.a("r", (Object)v8, (long)-7529999270909392255L, (long)var2_2);
                                }
                            }
                            if (v7 < (int)Colors.D) break block33;
                            
                            block36: {
                                break block36;
                                catch (MatchException v9) {
                                    throw ZkmStringPool.a("r", (Object)v9, (long)-7529999270909392255L, (long)var2_2);
                                }
                            }
                            if (!this.y.containsKey(var16_13)) {
                                continue;
                            }
                        
                        }
                        if (var18_15 != 0) ** GOTO lbl65
                        {
                            catch (MatchException v11) {
                                throw ZkmStringPool.a("r", (Object)v11, (long)-7529999270909392255L, (long)var2_2);
                            }
                        }
                        
                        this.y.put(var16_13, new IntState5(var17_14, (short)var6_4, (short)var7_5, var8_6));
                        continue;
lbl65:
                        // 1 sources

                        v12 = var18_15;
                    
                        v14 = 1;
                        {
                            catch (MatchException v15) {
                                throw ZkmStringPool.a("r", (Object)v15, (long)-7529999270909392255L, (long)var2_2);
                            }
                        }
                        if (v12 == v14) {
                            break block35;
                        }
                        ** GOTO lbl84
                    }
                    
                    this.y.put(var16_13, new ISO88591CryptoHelper2(var17_14, var9_7, var11_8));
                    continue;
                    catch (MatchException v16) {
                        throw ZkmStringPool.a("r", (Object)v16, (long)-7529999270909392255L, (long)var2_2);
                    }
lbl84:
                    // 1 sources

                    v17 = var18_15;
                    v18 = 2;
                
                    
                    if (v17 != v18) continue;
                    this.y.put(var16_13, new LYr4ZbCryptoHelper(var4_3, var16_13, var17_14));
                
                }
            }
        }
        super.a(var1_1);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        z = 66435936255505L;
        C = new HashMap(13);
        long l = z ^ 0x7C0BCACA3063L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1121609435408411771L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                D = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new Colors();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

