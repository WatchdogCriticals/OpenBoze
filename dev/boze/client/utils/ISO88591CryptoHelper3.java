/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils;

import dev.boze.client.utils.ISO88591CryptoHelper2;
import dev.boze.client.utils.state.IntState5;
import dev.boze.client.utils.state.StringState9;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class ISO88591CryptoHelper3 {
    public static final StringState9 a;
    public static final StringState9 b;
    public static final StringState9 c;
    public static final StringState9 d;
    public static final StringState9 e;
    public static final StringState9 f;
    public static final StringState9 g;
    public static final StringState9 h;
    public static final StringState9 i;
    public static final StringState9 j;
    public static final StringState9 k;
    public static final StringState9 l;
    public static final StringState9 m;
    public static final StringState9 n;
    public static final StringState9 o;
    public static final StringState9 p;
    public static final StringState9 q;
    public static final StringState9 r;
    public static final StringState9 s;
    public static final StringState9 t;
    public static final StringState9 u;
    public static final StringState9 v;
    public static final StringState9 w;
    public static final StringState9 x;
    public static final StringState9 y;
    public static final StringState9 z;
    public static final StringState9 A;
    public static final StringState9 B;
    public static final StringState9 C;
    public static final StringState9 D;
    public static final StringState9 E;
    public static final StringState9 F;
    public static final StringState9 G;
    public static final StringState9 H;
    public static final StringState9 I;
    public static final StringState9 J;
    public static final StringState9 K;
    public static final StringState9 L;
    public static final StringState9 M;
    public static final StringState9 N;
    public static final StringState9 O;
    public static final StringState9 P;
    public static final StringState9 Q;
    public static final StringState9 R;
    public static final StringState9 S;
    public static final StringState9 T;

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                v0 = var11 = 139068454847255L ^ 58668542729547L;
                var13_1 = v0 ^ 104195914806114L;
                var15_2 = v0 ^ 11580313330995L;
                var1_3 = Cipher.getInstance("DES/CBC/NoPadding");
                v1 = SecretKeyFactory.getInstance("DES");
                v2 = new byte[8];
                v3 = v2;
                v2[0] = (byte)(var11 >>> 56);
                for (var2_4 = 1; var2_4 < 8; ++var2_4) {
                    v3 = v3;
                    v3[var2_4] = (byte)(var11 << var2_4 * 8 >>> 56);
                }
                var1_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                var0_5 = new long[42];
                var4_6 = 0;
                var5_7 = "9\u00e6#I\u00a4\u00f7b\u00eaG\u00864\u00f6\u00f0\u00fc\u001bP\u00b7\u00b3$\u00d2\u00bb/?\u00da\u00e8m\u009c\u00fb\u0093\u0084-\u0013\u00dah\u00c6\u0095$N\u00ac\u00b11\u00d6\u00ea\u00aet6\u00c03M\u00e1F\u0007\u009e\u00ae\u0019\u0090D{P\u00a0T\u00e7\u00c9\u00b9U\u00a8[>\u00d7\u00cb\u00a5\u001c\u00e5\u0090V\u00a2S\t\u00ae\u0012\u000f0c2\u00b6\u008dXp6`\u00e4\u00be\u0012\u00c8ga\u009e\u00df\u00db\u00f4\u00c1i^\u00f4\u00c7\u00b1\u0004D\u00e0M\u008d=\u0089\bdM\u00d99/\u00fc0\u001ax\u00d86w1t\u00f3\u00cc\u00dd\u0018+\u00cf\u00fa7[\u00afO\u00a0n\u00fe$r\u0018\u001a\u00cc\u00d8\u00a9\u0094\u00f9\u0004\u00edN[\u00b7d\u0012&\u00fb\u001eI\u00c7\u00ae\u0088\u00e8\"\u00de\\\u000bF\n\u001a%\u0017z\u00bb\u0005\u0006u\u00fb\u00f2\"9!|P+\u0019\u0086\u000e\b`\u00cf\u00c4k[\u00d6|2)F\u00c0\u0096[\u00d9\\\u001cN7\u00ef\u0098\u00f5%w\u008e\u0004\u00df\u00dc\u00c3Mu\u00d8t3\u00e4\u0094q\u00d7\u0015\u00d05++t\u008e:\u001a6\u00fe\u00b6\u00ab\rz\u00ec\u0097\u00f9X\u00ff\u00aaR\u00ac\u0016)\u00ab\u000f\u0003\u0090\u0082A\u00b6U\u0015\u000f3\u00d0\u009f$\u000fo\u0086F\u00d4\u00a4^\u00a06\u001e?\u00e3{\u0019\u00fe\u00a0\u00fb\u00a3\u00aa\u00ee\u00c8k!,\u0001\u009f\u009c4u;l\u0088\u0005=\u008c\u00ce\u00dc\u0084\u00dc\u001d\u00fd\u00b5\u00be\u0018t\u009fl\u00c1\u00e1fX\u00ab";
                var6_8 = "9\u00e6#I\u00a4\u00f7b\u00eaG\u00864\u00f6\u00f0\u00fc\u001bP\u00b7\u00b3$\u00d2\u00bb/?\u00da\u00e8m\u009c\u00fb\u0093\u0084-\u0013\u00dah\u00c6\u0095$N\u00ac\u00b11\u00d6\u00ea\u00aet6\u00c03M\u00e1F\u0007\u009e\u00ae\u0019\u0090D{P\u00a0T\u00e7\u00c9\u00b9U\u00a8[>\u00d7\u00cb\u00a5\u001c\u00e5\u0090V\u00a2S\t\u00ae\u0012\u000f0c2\u00b6\u008dXp6`\u00e4\u00be\u0012\u00c8ga\u009e\u00df\u00db\u00f4\u00c1i^\u00f4\u00c7\u00b1\u0004D\u00e0M\u008d=\u0089\bdM\u00d99/\u00fc0\u001ax\u00d86w1t\u00f3\u00cc\u00dd\u0018+\u00cf\u00fa7[\u00afO\u00a0n\u00fe$r\u0018\u001a\u00cc\u00d8\u00a9\u0094\u00f9\u0004\u00edN[\u00b7d\u0012&\u00fb\u001eI\u00c7\u00ae\u0088\u00e8\"\u00de\\\u000bF\n\u001a%\u0017z\u00bb\u0005\u0006u\u00fb\u00f2\"9!|P+\u0019\u0086\u000e\b`\u00cf\u00c4k[\u00d6|2)F\u00c0\u0096[\u00d9\\\u001cN7\u00ef\u0098\u00f5%w\u008e\u0004\u00df\u00dc\u00c3Mu\u00d8t3\u00e4\u0094q\u00d7\u0015\u00d05++t\u008e:\u001a6\u00fe\u00b6\u00ab\rz\u00ec\u0097\u00f9X\u00ff\u00aaR\u00ac\u0016)\u00ab\u000f\u0003\u0090\u0082A\u00b6U\u0015\u000f3\u00d0\u009f$\u000fo\u0086F\u00d4\u00a4^\u00a06\u001e?\u00e3{\u0019\u00fe\u00a0\u00fb\u00a3\u00aa\u00ee\u00c8k!,\u0001\u009f\u009c4u;l\u0088\u0005=\u008c\u00ce\u00dc\u0084\u00dc\u001d\u00fd\u00b5\u00be\u0018t\u009fl\u00c1\u00e1fX\u00ab".length();
                var3_9 = 0;
                while (true) {
                    var7_10 = var5_7.substring(var3_9, var3_9 += 8).getBytes("ISO-8859-1");
                    v4 = var0_5;
                    v5 = var4_6++;
                    v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                    v7 = -1;
                    break block8;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var3_9 < var6_8) ** continue;
                    var5_7 = "\u00feF\u00d1\u00f6As!\u0091\u00bd\u0091\u0099\u008f\u0007\u00e6\u0087\u00e1";
                    var6_8 = "\u00feF\u00d1\u00f6As!\u0091\u00bd\u0091\u0099\u008f\u0007\u00e6\u0087\u00e1".length();
                    var3_9 = 0;
                    while (true) {
                        var7_10 = var5_7.substring(var3_9, var3_9 += 8).getBytes("ISO-8859-1");
                        v4 = var0_5;
                        v5 = var4_6++;
                        v6 = ((long)var7_10[0] & 255L) << 56 | ((long)var7_10[1] & 255L) << 48 | ((long)var7_10[2] & 255L) << 40 | ((long)var7_10[3] & 255L) << 32 | ((long)var7_10[4] & 255L) << 24 | ((long)var7_10[5] & 255L) << 16 | ((long)var7_10[6] & 255L) << 8 | (long)var7_10[7] & 255L;
                        v7 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    v4[v5] = v8;
                    if (var3_9 < var6_8) ** continue;
                    break block9;
                    break;
                }
            }
            var8_11 = v6;
            var10_12 = var1_3.doFinal(new byte[]{(byte)(var8_11 >>> 56), (byte)(var8_11 >>> 48), (byte)(var8_11 >>> 40), (byte)(var8_11 >>> 32), (byte)(var8_11 >>> 24), (byte)(var8_11 >>> 16), (byte)(var8_11 >>> 8), (byte)var8_11});
            v8 = ((long)var10_12[0] & 255L) << 56 | ((long)var10_12[1] & 255L) << 48 | ((long)var10_12[2] & 255L) << 40 | ((long)var10_12[3] & 255L) << 32 | ((long)var10_12[4] & 255L) << 24 | ((long)var10_12[5] & 255L) << 16 | ((long)var10_12[6] & 255L) << 8 | (long)var10_12[7] & 255L;
            switch (v7) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        ISO88591CryptoHelper3.a = new StringState9(new IntState5((int)var0_5[10], (int)var0_5[6], (int)var0_5[6]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.b = new StringState9(new IntState5((int)var0_5[17], (int)var0_5[27], (int)var0_5[27]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.c = new StringState9(new IntState5((int)var0_5[22], (int)var0_5[30], (int)var0_5[30]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.d = new StringState9(new IntState5((int)var0_5[24], (int)var0_5[23], (int)var0_5[23]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.e = new StringState9(new IntState5((int)var0_5[6], (int)var0_5[6], 0), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.f = new StringState9(new IntState5((int)var0_5[6], 0, 0), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.g = new StringState9(new IntState5(0, (int)var0_5[6], 0), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.h = new StringState9(new IntState5(0, 0, (int)var0_5[6]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.i = new StringState9(new IntState5((int)var0_5[12], (int)var0_5[7], (int)var0_5[8]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.j = new StringState9(new IntState5((int)var0_5[25], (int)var0_5[41], (int)var0_5[28]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.k = new StringState9(new ISO88591CryptoHelper2(), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.l = new StringState9(new IntState5((int)var0_5[6], 0, 0), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.m = new StringState9(new IntState5((int)var0_5[6], (int)var0_5[6], 0), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.n = new StringState9(new IntState5(0, (int)var0_5[6], 0), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.o = new StringState9(new IntState5(0, 0, (int)var0_5[6]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.p = new StringState9(new IntState5((int)var0_5[6], (int)var0_5[6], (int)var0_5[6]), 0.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.q = new StringState9(new IntState5((int)var0_5[20], (int)var0_5[29], (int)var0_5[29]), 0.7f, var15_2, 0.0f);
        ISO88591CryptoHelper3.r = new StringState9(new IntState5((int)var0_5[15], (int)var0_5[18], (int)var0_5[33]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.s = new StringState9(new IntState5((int)var0_5[35], (int)var0_5[26], (int)var0_5[26]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.t = new StringState9(new IntState5((int)var0_5[26], (int)var0_5[35], (int)var0_5[35]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.u = new StringState9(new IntState5((int)var0_5[35], (int)var0_5[26], (int)var0_5[35]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.v = new StringState9(new IntState5((int)var0_5[26], (int)var0_5[35], (int)var0_5[26]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.w = new StringState9(new IntState5((int)var0_5[9], (int)var0_5[35], (int)var0_5[26]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.x = new StringState9(new IntState5((int)var0_5[35], (int)var0_5[26], (int)var0_5[26]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.y = new StringState9(new IntState5((int)var0_5[26], (int)var0_5[35], (int)var0_5[35]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.z = new StringState9(new IntState5((int)var0_5[35], (int)var0_5[26], (int)var0_5[35]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.A = new StringState9(new IntState5((int)var0_5[26], (int)var0_5[35], (int)var0_5[26]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.B = new StringState9(new IntState5(var13_1, (int)var0_5[4]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.C = new StringState9(new IntState5(var13_1, (int)var0_5[36]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.D = new StringState9(new IntState5(var13_1, (int)var0_5[32]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.E = new StringState9(new IntState5(var13_1, (int)var0_5[16]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.F = new StringState9(new IntState5(var13_1, (int)var0_5[13]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.G = new StringState9(new IntState5(var13_1, (int)var0_5[21]), 0.1f, var15_2, 1.0f);
        ISO88591CryptoHelper3.H = new StringState9(new IntState5((int)var0_5[34], (int)var0_5[39], (int)var0_5[39]), 0.78f, var15_2, 0.0f);
        ISO88591CryptoHelper3.I = new StringState9(new IntState5((int)var0_5[0], (int)var0_5[38], (int)var0_5[38]), 0.88f, var15_2, 0.0f);
        ISO88591CryptoHelper3.J = new StringState9(new IntState5((int)var0_5[3], (int)var0_5[5], (int)var0_5[5]), 0.94f, var15_2, 0.0f);
        ISO88591CryptoHelper3.K = new StringState9(new IntState5(0, 0, 0), 0.0f, var15_2, 0.0f);
        ISO88591CryptoHelper3.L = new StringState9(new IntState5((int)var0_5[19], (int)var0_5[31], (int)var0_5[31]), 0.78f, var15_2, 0.0f);
        ISO88591CryptoHelper3.M = new StringState9(new IntState5((int)var0_5[31], (int)var0_5[31], (int)var0_5[31]), 1.0f, var15_2, 0.0f);
        ISO88591CryptoHelper3.N = new StringState9(new IntState5((int)var0_5[37], (int)var0_5[2], (int)var0_5[2]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.O = new StringState9(new IntState5((int)var0_5[40], (int)var0_5[11], (int)var0_5[11]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.P = new StringState9(new IntState5((int)var0_5[27], (int)var0_5[27], (int)var0_5[27]), 0.6f, var15_2, 1.0f);
        ISO88591CryptoHelper3.Q = new StringState9(new IntState5((int)var0_5[14], (int)var0_5[1], (int)var0_5[6]), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.R = new StringState9(new IntState5(0, (int)var0_5[6], 0), 0.5f, var15_2, 1.0f);
        ISO88591CryptoHelper3.S = new StringState9(new IntState5((int)var0_5[6], (int)var0_5[6], 0), 1.0f, var15_2, 1.0f);
        ISO88591CryptoHelper3.T = new StringState9(new IntState5((int)var0_5[6], (int)var0_5[6], 0), 0.5f, var15_2, 1.0f);
        var17_13 = (ISO88591CryptoHelper2)ISO88591CryptoHelper3.k.b;
        var17_13.d.add(new IntState5((int)var0_5[6], 0, 0));
        var17_13.d.add(new IntState5(0, (int)var0_5[6], 0));
        var17_13.e = true;
    }
}

