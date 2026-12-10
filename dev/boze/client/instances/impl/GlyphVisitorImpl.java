/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font$DisplayMode
 *  net.minecraft.client.gui.Font$GlyphVisitor
 *  net.minecraft.client.gui.font.TextRenderable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package dev.boze.client.instances.impl;

import dev.boze.client.gui.components.ClientComponent74;
import dev.boze.client.gui.components.TextComponent4;
import java.security.Key;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.TextRenderable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class GlyphVisitorImpl
implements Font.GlyphVisitor {
    public final Matrix4f a;
    public final ClientComponent74 b;
    private static final long c = 17724031316696L;
    private static final long d;

    public GlyphVisitorImpl(TextComponent4 textComponent4, Matrix4f matrix4f, ClientComponent74 clientComponent74) {
        this.a = matrix4f;
        this.b = clientComponent74;
        Objects.requireNonNull(textComponent4);
    }

    public void acceptRenderable(TextRenderable textRenderable) {
        long l = c ^ 0x27987C21E282L;
        long l2 = l ^ 0x25D050522F90L;
        Object[] objectArray = new Object[2];
        objectArray[1] = textRenderable.renderType(Font.DisplayMode.NORMAL);
        objectArray[0] = l2;
        textRenderable.render((Matrix4fc)this.a, this.b.a(objectArray), (int)d, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x3A09B5AD716DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8697946007941675485L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

