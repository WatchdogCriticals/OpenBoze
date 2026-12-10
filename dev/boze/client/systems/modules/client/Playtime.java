/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ServerboundClientCommandPacket
 *  net.minecraft.network.protocol.game.ServerboundClientCommandPacket$Action
 *  net.minecraft.stats.Stats
 */
package dev.boze.client.systems.modules.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.HudGraphMode;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent5;
import dev.boze.client.systems.modules.Module;
import dev.boze.client.utils.GETFileHelper;
import dev.boze.client.utils.data.SingletonHolder;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.stats.Stats;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class Playtime
extends Module {
    public static final Playtime x;
    public final HashMap y;
    private boolean z;
    private static final long A;
    private static final Map D;

    public Playtime() {
        long l;
        long l2 = l = A ^ 0x785C8F5A71C0L;
        long l3 = l2 ^ 0x6EC10AB91168L;
        long l4 = l2 ^ 0x15174308D28EL;
        super("Playtime", "Keeps track of server playtimes", HudGraphMode.Client, l4);
        this.y = new HashMap();
        this.z = true;
        Object[] objectArray = new Object[2];
        objectArray[1] = l3;
        objectArray[0] = true;
        ZkmStringPool.a("\u00fd", (Object)this, (Object)objectArray, (long)1642765915011228840L, (long)l);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = true;
    }

    @EventHandler
    public void a(SingletonHolder singletonHolder) {
        this.z = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(ClientComponent5 clientComponent5) {
        Object object;
        String string;
        CallSite callSite;
        long l;
        block37: {
            String string2;
            block36: {
                ServerData serverData;
                block35: {
                    block34: {
                        int n;
                        block33: {
                            l = A ^ 0x422056C476E6L;
                            callSite = ZkmStringPool.a("r", (long)1195590330267299021L, (long)l);
                            
                            if (clientComponent5.a(new Object[0]) == NCPGrimMode4.Grim) {
                                return;
                            }
                        
                            
                            n = Playtime.l.player.tickCount % 20;
                            if (callSite == false) break block33;
                        
                            {
                                if (n != 0) return;
                                n = this.z ? 1 : 0;
                            }
                        }
                        
                        if (n == 0) break block34;
                        Playtime.l.getConnection().send((Packet)new ServerboundClientCommandPacket(ServerboundClientCommandPacket.Action.REQUEST_STATS));
                        Playtime playtime = this;
                    
                        playtime.z = false;
                    }
                    
                    serverData = Playtime.l.getCurrentServer();
                    if (callSite == false) break block35;
                
                    {
                        if (serverData == null) return;
                    }
                    serverData = Playtime.l.getCurrentServer();
                }
                
                string2 = serverData.ip;
                if (callSite == false) break block36;
            
                {
                    if (string2 == null) return;
                }
                string2 = Playtime.l.getCurrentServer().ip;
            }
            string = string2;
            
            object = Playtime.l.player.getStats();
            if (callSite == false) break block37;
        
            {
                if (object == null) return;
            }
            object = Playtime.l.player.getStats();
        }
        
        if (callSite == false) return;
    
        {
            if (object.getValue(Stats.CUSTOM.get((Object)Stats.PLAY_TIME)) / 20 <= 20) return;
        }
        object = this.y.put(string, Long.valueOf(Playtime.l.player.getStats().getValue(Stats.CUSTOM.get((Object)Stats.PLAY_TIME)) / 20));
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l;
        long l3 = l2 ^ 0L;
        long l4 = l2 ^ 0x1C71E14D9D4CL;
        try {
            JsonObject jsonObject = new JsonObject();
            this.y.forEach((arg_0, arg_1) -> ((JsonObject)jsonObject).addProperty(arg_0, arg_1));
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = jsonObject;
            objectArray2[2] = "playtime";
            objectArray2[1] = Bootstrap.c;
            objectArray2[0] = l4;
            GETFileHelper.e(objectArray2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l3;
        return super.e(objectArray3);
    }

    @Override
    public Module a(CompoundTag compoundTag) {
        long l = A ^ 0x133D40F6DFEFL;
        long l2 = l ^ 0x4DC2776B1BF5L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = l2;
            objectArray[1] = "playtime";
            objectArray[0] = Bootstrap.c;
            JsonObject jsonObject = GETFileHelper.a(objectArray);
            jsonObject.entrySet().forEach(entry -> this.y.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsLong()));
        }
        catch (Exception exception) {
            // empty catch block
        }
        return super.a(compoundTag);
    }

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = A ^ 0x5C8C454CA5BBL;
        return ZkmStringPool.a("\u00fd", (Object)this, (Object)compoundTag, (long)-4356934976519318910L, (long)l);
    }

    static {
        A = 29191263838850L;
        D = new HashMap(13);
        x = new Playtime();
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

