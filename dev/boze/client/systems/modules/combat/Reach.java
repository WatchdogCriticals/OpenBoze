/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.Attributes
 */
package dev.boze.client.systems.modules.combat;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.ConstantRandomMode;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.RangeSliderOption;
import dev.boze.client.settings.SliderOption;
import dev.boze.client.settings.ValueSetting9;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.data.SingletonHolder5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class Reach
extends Module {
    public static final Reach x;
    private final ModeOption y;
    private final SliderOption z;
    private final RangeSliderOption A;
    private final ModeOption B;
    private final ValueSetting9 C;
    private final RangeSliderOption D;
    private static final long E;
    private static final Map H;

    public Reach() {
        long l = E ^ 0x6CF8A9984A45L;
        long l2 = l ^ 0x6E3F125186A2L;
        super("Reach", "Reach further", HudGraphMode.Combat, l2);
        this.y = new ModeOption("AttackMode", ConstantRandomMode.Constant, "How attack reach is determined\n - Constant: Fixed attack reach value\n - Random: Random attack reach within a range (re-rolled each tick)\n");
        this.z = new SliderOption("AtkReach", 3.1, 0.0, 6.0, 0.1, "Attack reach length", () -> {
            boolean bl;
            long l = E ^ 0x40B36E56FD3AL;
            
            bl = this.y.a() == ConstantRandomMode.Constant;
        
            return bl;
        });
        this.A = new RangeSliderOption("AtkReachRange", new double[]{3.0, 3.5}, 0.0, 6.0, 0.1, "Random attack reach range", () -> {
            boolean bl;
            long l = E ^ 0x44856BEC224BL;
            
            bl = this.y.a() == ConstantRandomMode.Random;
        
            return bl;
        });
        this.B = new ModeOption("PlaceMode", ConstantRandomMode.Constant, "How block reach is determined\n - Constant: Fixed block reach value\n - Random: Random block reach within a range (re-rolled each tick)\n");
        this.C = new ValueSetting9("BlkReach", 5.0f, 0.0f, 10.0f, 0.1f, "Block reach length", () -> {
            boolean bl;
            long l = E ^ 0x551A974A2827L;
            
            bl = this.B.a() == ConstantRandomMode.Constant;
        
            return bl;
        });
        this.D = new RangeSliderOption("BlkReachRange", new double[]{4.75, 5.0}, 0.0, 10.0, 0.1, "Random block reach range", () -> {
            boolean bl;
            long l = E ^ 0x256C6B73635FL;
            
            bl = this.B.a() == ConstantRandomMode.Random;
        
            return bl;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double a(Object[] objectArray) {
        double d;
        double d2;
        block14: {
            Reach reach;
            block12: {
                block13: {
                    CallSite callSite;
                    long l;
                    block10: {
                        block11: {
                            l = (Long)objectArray[0];
                            l = E ^ l;
                            d2 = Reach.l.player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE);
                            callSite = ZkmStringPool.a("r", (long)-6753506547657766890L, (long)l);
                            
                            reach = x;
                            if (callSite != null) break block10;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)reach, (Object)new Object[0], (long)-6794280444468033496L, (long)l) != false) break block11;
                                return d2;
                            }
                        }
                        reach = x;
                    }
                    
                    if (callSite != null) break block12;
                
                    {
                        if (reach.y.a() != ConstantRandomMode.Random) break block13;
                    }
                    d = Reach.x.A.d(new Object[0]);
                    break block14;
                }
                reach = x;
            }
            d = reach.z.a(new Object[0]);
        }
        double d3 = d;
        return Math.max(d3, d2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static double b(Object[] objectArray) {
        double d;
        double d2;
        block14: {
            Reach reach;
            block12: {
                block13: {
                    CallSite callSite;
                    long l;
                    block10: {
                        block11: {
                            l = (Long)objectArray[0];
                            l = E ^ l;
                            d2 = Reach.l.player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE);
                            callSite = ZkmStringPool.a("r", (long)1813990169173439356L, (long)l);
                            
                            reach = x;
                            if (callSite != null) break block10;
                        
                            {
                                if (ZkmStringPool.a("\u00fd", (Object)reach, (Object)new Object[0], (long)1936532514490168130L, (long)l) != false) break block11;
                                return d2;
                            }
                        }
                        reach = x;
                    }
                    
                    if (callSite != null) break block12;
                
                    {
                        if (reach.B.a() != ConstantRandomMode.Random) break block13;
                    }
                    d = Reach.x.D.d(new Object[0]);
                    break block14;
                }
                reach = x;
            }
            d = reach.C.a(new Object[0]).floatValue();
        }
        double d3 = d;
        return Math.max(d3, d2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(SingletonHolder5 singletonHolder5) {
        ConstantRandomMode constantRandomMode;
        Enum enum_;
        block8: {
            long l;
            block9: {
                l = E ^ 0x33FD901BACE6L;
                CallSite callSite = ZkmStringPool.a("r", (long)-6583761667370676495L, (long)l);
                
                enum_ = this.y.a();
                constantRandomMode = ConstantRandomMode.Random;
                if (callSite != null) break block8;
            
                {
                    if (enum_ != constantRandomMode) break block9;
                }
                this.A.e(new Object[0]);
            }
            
            enum_ = this.B.a();
            constantRandomMode = ConstantRandomMode.Random;
        
        }
        if (enum_ == constantRandomMode) {
            this.D.e(new Object[0]);
        }
    }

    static {
        E = 128646777015595L;
        H = new HashMap(13);
        x = new Reach();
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

