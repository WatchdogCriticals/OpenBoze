/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.world.entity.player.PlayerSkin
 */
package dev.boze.client.gui;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.systems.modules.client.HUD;
import dev.boze.client.systems.modules.misc.TextRadar;
import dev.boze.client.utils.ModuleHelper2;
import dev.boze.client.utils.access.ClientAccessor23;
import java.lang.invoke.CallSite;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.PlayerSkin;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GuiHelper10
extends ModuleHelper2 {
    private final PlayerInfo c;
    private double d;
    private double e;
    private int f;
    private static final long g = 40990413679998L;

    public GuiHelper10(PlayerInfo playerInfo) {
        super(null, null);
        this.c = playerInfo;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block18: {
            block23: {
                double d;
                double d2;
                block19: {
                    int n;
                    block20: {
                        GuiHelper10 guiHelper10;
                        GuiHelper10 guiHelper102;
                        block21: {
                            block22: {
                                int n2;
                                Boolean bl;
                                ToggleOption toggleOption;
                                ClientAccessor23 clientAccessor23;
                                double d3 = (Double)objectArray[0];
                                d2 = (Double)objectArray[1];
                                long l = (Long)objectArray[2];
                                long l2 = l;
                                long l3 = l2 ^ 0x759A236E5C75L;
                                long l4 = l2 ^ 0x4CB58DB6D001L;
                                this.d = d3;
                                CallSite callSite = ZkmStringPool.a("r", (long)2258396095597282642L, (long)l);
                                
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l3;
                                clientAccessor23 = ClientAccessor23.a(objectArray2);
                                toggleOption = TextRadar.aa.S;
                            
                                {
                                    bl = toggleOption.a() != false ? TextRadar.aa.Y.a() : HUD.x.M.a();
                                }
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l4;
                                objectArray3[0] = (boolean)bl;
                                d = clientAccessor23.g(objectArray3);
                                
                                if (l < 0L) break block18;
                                n2 = this.f;
                            
                                {
                                    if (n2 != 0) break block19;
                                    guiHelper102 = this;
                                    n = (int)d;
                                    if (l <= 0L) break block20;
                                    guiHelper102.f = n;
                                    guiHelper10 = this;
                                }
                                if (l <= 0L) break block21;
                                if (guiHelper10.f % 2 != 0) break block22;
                                this.f -= 2;
                                if (l <= 0L) break block23;
                                break block19;
                            }
                            guiHelper10 = this;
                        }
                        guiHelper102 = guiHelper10;
                        n = guiHelper10.f - 1;
                    }
                    guiHelper102.f = n;
                }
                this.e = d2 + d / 2.0 - (double)this.f / 2.0;
            }
            TextRadar.aa.ag.add(this);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void b(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor;
        block5: {
            guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
            long l = (Long)objectArray[1];
            l = g ^ l;
            CallSite callSite = ZkmStringPool.a("r", (long)6708168317469116189L, (long)l);
            
            if (callSite == null) return;
        
            if (this.c != null) break block5;
            return;
        }
        PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)guiGraphicsExtractor, (PlayerSkin)this.c.getSkin(), (int)((int)this.d + 1), (int)((int)this.e + 1), (int)this.f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double a(Object[] objectArray) {
        GuiHelper10 guiHelper10;
        block21: {
            block18: {
                int n;
                block19: {
                    GuiHelper10 guiHelper102;
                    block20: {
                        GuiHelper10 guiHelper103;
                        ToggleOption toggleOption;
                        ClientAccessor23 clientAccessor23;
                        int n2;
                        long l = (Long)objectArray[0];
                        long l2 = l;
                        long l3 = l2 ^ 0x330FBC90146L;
                        long l4 = l2 ^ 0x3A1F55118D32L;
                        CallSite callSite = ZkmStringPool.a("r", (long)4783977163845261409L, (long)l);
                        
                        n2 = this.f;
                    
                        {
                            if (n2 != 0) break block18;
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l3;
                            clientAccessor23 = ClientAccessor23.a(objectArray2);
                            toggleOption = TextRadar.aa.S;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l4;
                        objectArray3[0] = (boolean)(toggleOption.a() != false ? TextRadar.aa.Y.a() : HUD.x.M.a());
                        double d = clientAccessor23.g(objectArray3);
                        
                        guiHelper102 = this;
                        n = (int)d;
                        if (l < 0L) break block19;
                        guiHelper102.f = n;
                        guiHelper103 = this;
                    
                        {
                            if (guiHelper103.f % 2 != 0) break block20;
                        }
                        guiHelper10 = this;
                        if (l <= 0L) break block21;
                        guiHelper10.f -= 2;
                        break block18;
                    }
                    GuiHelper10 guiHelper104 = this;
                    guiHelper102 = guiHelper104;
                    n = guiHelper104.f - 1;
                }
                guiHelper102.f = n;
            }
            guiHelper10 = this;
        }
        return guiHelper10.f + 2;
    }
}

