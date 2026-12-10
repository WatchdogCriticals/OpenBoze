/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.NCPGrimMode4;
import dev.boze.client.gui.components.ClientComponent102;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.utils.ModuleHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import java.lang.invoke.CallSite;
import java.util.Random;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent5
extends ModuleHelper
implements MinecraftAccessor {
    private static final ClientComponent5 c;
    private NCPGrimMode4 d = null;
    public float e;
    public float f;
    public boolean g;
    private static final Random h;
    private static final long j;

    public static ClientComponent5 a(Object[] objectArray) {
        NCPGrimMode4 nCPGrimMode4 = (NCPGrimMode4)((Object)objectArray[0]);
        float f = ((Float)objectArray[1]).floatValue();
        float f2 = ((Float)objectArray[2]).floatValue();
        ClientComponent5.c.d = nCPGrimMode4;
        ClientComponent5.c.e = f;
        ClientComponent5.c.f = f2;
        ClientComponent5.c.g = false;
        c.b(new Object[]{false});
        return c;
    }

    public NCPGrimMode4 a(Object[] objectArray) {
        return this.d;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        boolean bl;
        NCPGrimMode4 nCPGrimMode4 = (NCPGrimMode4)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        boolean bl2 = (Boolean)objectArray[2];
        l = j ^ l;
        CallSite callSite = ZkmStringPool.a("r", (long)3423143102506671796L, (long)l);
        
        if (nCPGrimMode4 != this.d) {
            return true;
        }
    
        
        bl = bl2;
        if (callSite != null) return bl;
    
        {
            if (!bl) return false;
            if (!this.a(new Object[0])) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        float[] fArray;
        block10: {
            long l;
            Vec3 vec3;
            block7: {
                float[] fArray2;
                CallSite callSite;
                block9: {
                    block8: {
                        long l2 = (Long)objectArray[0];
                        vec3 = (Vec3)objectArray[1];
                        long l3 = l2 = j ^ l2;
                        long l4 = l3 ^ 0x60EFAAFEDAAFL;
                        l = l3 ^ 0x38396682E0AL;
                        long l5 = l3 ^ 0x4028B375C377L;
                        callSite = ZkmStringPool.a("r", (long)-8170263727708061784L, (long)l2);
                        
                        if (this.d != NCPGrimMode4.Grim) break block7;
                    
                        {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray2, (long)-8214217574732758294L, (long)l2) == false) break block8;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l5;
                        objectArray3[1] = vec3;
                        objectArray3[0] = new Vec3(((ClientPlayerEntityAccessor)ClientComponent5.l.player).getLastXClient(), ((ClientPlayerEntityAccessor)ClientComponent5.l.player).getLastYClient() + (double)ClientComponent5.l.player.getEyeHeight(ClientComponent5.l.player.getPose()), ((ClientPlayerEntityAccessor)ClientComponent5.l.player).getLastZClient());
                        fArray2 = ClientComponent102.b(objectArray3);
                        break block9;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l;
                    objectArray4[0] = vec3;
                    fArray2 = ClientComponent102.a(objectArray4);
                }
                fArray = fArray2;
                fArray = new float[]{fArray[0] + h.nextFloat(-0.01f, 0.01f), fArray[1] + h.nextFloat(-0.01f, 0.01f)};
                if (callSite == null) break block10;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = vec3;
            fArray = ClientComponent102.a(objectArray5);
        }
        this.b(new Object[]{true});
        this.e = fArray[0];
        this.f = fArray[1];
    }

    static {
        j = 140254262766511L;
        long l = j ^ 0x3D89C7F66F1FL;
        c = new ClientComponent5();
        ZkmStringPool.a("r", null, (long)-4089034208998260350L, (long)l);
        h = new Random();
    }
}

