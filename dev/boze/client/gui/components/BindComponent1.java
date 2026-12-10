/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 */
package dev.boze.client.gui.components;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.enums.SmartMode;
import dev.boze.client.gui.components.ClientComponent113;
import dev.boze.client.gui.components.ClientComponent154;
import dev.boze.client.settings.KeybindSetting;
import dev.boze.client.settings.ModeOption;
import dev.boze.client.settings.OptionBase;
import dev.boze.client.settings.ToggleOption;
import dev.boze.client.utils.BlockHelper5;
import dev.boze.client.utils.access.ClientAccessor2;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.DataRecord23;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class BindComponent1
implements MinecraftAccessor,
ClientAccessor2 {
    public final ToggleOption a;
    public final KeybindSetting b;
    private final ModeOption c;
    private final OptionBase[] d;
    private static final long e = 101481448393998L;
    private static final Map h = new HashMap(13);

    public BindComponent1() {
        long l;
        long l2 = l = e ^ 0x617557859C77L;
        long l3 = l2 ^ 0x4D9DA5195E5DL;
        long l4 = l2 ^ 0x7848D7AA059AL;
        this.a = new ToggleOption("AntiCrawl", false, "Whether or not to enable anti crawl");
        this.b = new KeybindSetting(l3, "Bind", ClientComponent113.a(new Object[0]), "The bind to toggle anti crawl (optional)", (OptionBase)this.a);
        this.c = new ModeOption("HeadBlock", SmartMode.Off, "Mines the block at your head if phased while standing\nPrevents potential crawl trapping\n - Off: Don't mine it\n - On: Always mine it\n - Smart: Only mine it if feet block is being mined by enemy\n", l4, (OptionBase)this.a);
        this.d = new OptionBase[]{this.a, this.b, this.c};
    }

    @Override
    public OptionBase[] a(Object[] objectArray) {
        return this.d;
    }

    public BlockHelper5 a(Object[] objectArray) {
        block9: {
            long l = (Long)objectArray[0];
            long l2 = l = e ^ l;
            long l3 = l2 ^ 0x6D66810DCA93L;
            long l4 = l2 ^ 0x1505D9714C27L;
            
            if (BindComponent1.l.player.isVisuallySwimming()) {
                return ZkmStringPool.a("\u00fd", (Object)new DataRecord23(BlockPos.containing((Position)BindComponent1.l.player.position().add(0.0, 1.0, 0.0)), false), blockPos -> BindComponent1.l.player.isVisuallySwimming(), (long)6483349952305310494L, (long)l);
            }
        
            if (this.c.a() != SmartMode.Off) {
                BlockPos blockPos2;
                block10: {
                    blockPos2 = BlockPos.containing((Position)BindComponent1.l.player.getEyePosition());
                    
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = blockPos2;
                    objectArray2[0] = l3;
                    if (ZkmStringPool.a("r", (Object)objectArray2, (long)6379409813939594832L, (long)l) == false) break block9;
                    if (this.c.a() != SmartMode.Smart) break block10;
                
                    BlockPos blockPos3 = BlockPos.containing((Position)BindComponent1.l.player.position());
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = true;
                    objectArray3[0] = l4;
                    HashMap hashMap = ClientComponent154.a.a(objectArray3);
                    
                    if (!hashMap.containsKey(blockPos3)) {
                        return null;
                    }
                
                }
                return ZkmStringPool.a("\u00fd", (Object)new DataRecord23(blockPos2, false), blockPos -> BlockPos.containing((Position)BindComponent1.l.player.getEyePosition()).equals(blockPos), (long)6483349952305310494L, (long)l);
            }
        }
        return null;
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

