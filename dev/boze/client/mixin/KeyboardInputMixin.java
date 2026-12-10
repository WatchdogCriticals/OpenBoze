/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.KeyboardInput
 *  net.minecraft.world.entity.player.Input
 *  net.minecraft.world.phys.Vec2
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package dev.boze.client.mixin;

import dev.boze.api.BozeInstance;
import dev.boze.api.event.EventInput;
import dev.boze.client.core.Bootstrap;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent34;
import dev.boze.client.gui.components.ClientComponent35;
import dev.boze.client.mixin.InputMixin;
import dev.boze.client.systems.modules.combat.AntiCheat;
import dev.boze.client.systems.modules.legit.GhostRotations;
import dev.boze.client.utils.state.BooleanState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={KeyboardInput.class})
public abstract class KeyboardInputMixin
extends InputMixin {
    private static final long a = 124225656358972L;

    @Shadow
    private static float calculateImpulse(boolean bl, boolean bl2) {
        return 0.0f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void onTickInputPost(CallbackInfo callbackInfo) {
        EventInput eventInput;
        BooleanState booleanState;
        block26: {
            long l;
            block27: {
                block25: {
                    block23: {
                        block24: {
                            long l2;
                            long l3;
                            block22: {
                                long l4 = l = a ^ 0x602856D31401L;
                                l3 = l4 ^ 0x393B63D72137L;
                                l2 = l4 ^ 0x3641FE98CD97L;
                                long l5 = l4 ^ 0x6CA1DABBF3AL;
                                long l6 = l4 ^ 0x783502622DDDL;
                                long l7 = l4 ^ 0x23EA392D3ED0L;
                                Object[] objectArray = new Object[8];
                                objectArray[7] = l5;
                                objectArray[6] = this.keyPresses.sprint();
                                objectArray[5] = this.keyPresses.shift();
                                objectArray[4] = this.keyPresses.jump();
                                objectArray[3] = this.keyPresses.right();
                                objectArray[2] = this.keyPresses.left();
                                objectArray[1] = this.keyPresses.backward();
                                objectArray[0] = this.keyPresses.forward();
                                booleanState = BooleanState.a(objectArray);
                                
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l7;
                                if (!GhostRotations.x.b(objectArray2)) break block22;
                                Object[] objectArray3 = new Object[2];
                                objectArray3[1] = l6;
                                objectArray3[0] = Float.valueOf(1.0f);
                                Object[] objectArray4 = new Object[3];
                                objectArray4[2] = Float.valueOf(GhostRotations.x.b(objectArray3));
                                objectArray4[1] = l3;
                                objectArray4[0] = booleanState;
                                ClientComponent35.a(objectArray4);
                                break block23;
                            
                            }
                            
                            if (!ClientComponent34.a.a(new Object[0])) break block24;
                        
                            {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l2;
                                if (ZkmStringPool.a("\u00fd", (Object)AntiCheat.x, (Object)objectArray, (long)-7405771509740956206L, (long)l) != false) break block24;
                            }
                            Object[] objectArray = new Object[3];
                            objectArray[2] = Float.valueOf(Minecraft.getInstance().player.getYRot());
                            objectArray[1] = l3;
                            objectArray[0] = booleanState;
                            ClientComponent35.a(objectArray);
                            break block23;
                        }
                        Bootstrap.d.post(booleanState);
                    }
                    eventInput = EventInput.get(booleanState.b, booleanState.c, booleanState.d, booleanState.e, booleanState.f, booleanState.g);
                    
                    BozeInstance.INSTANCE.post(eventInput);
                    if (eventInput.forward != this.keyPresses.forward()) break block25;
                
                    if (eventInput.backward == this.keyPresses.backward() && eventInput.left == this.keyPresses.left() && eventInput.right == this.keyPresses.right()) break block27;
                }
                this.keyPresses = new Input(eventInput.forward, eventInput.backward, eventInput.left, eventInput.right, eventInput.jumping, eventInput.sneaking, booleanState.h);
                float f = KeyboardInputMixin.calculateImpulse(this.keyPresses.forward(), this.keyPresses.backward());
                float f2 = KeyboardInputMixin.calculateImpulse(this.keyPresses.left(), this.keyPresses.right());
                this.moveVector = new Vec2(f2, f).normalized();
                return;
            }
            
            if (eventInput.jumping != this.keyPresses.jump()) break block26;
        
            {
                if (eventInput.sneaking == this.keyPresses.shift()) return;
            }
        }
        this.keyPresses = new Input(eventInput.forward, eventInput.backward, eventInput.left, eventInput.right, eventInput.jumping, eventInput.sneaking, booleanState.h);
    }
}

