/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.enums;

import dev.boze.client.core.ZkmStringPool;

public final class BlastProofBedrockMode
extends Enum {
    public static final BlastProofBedrockMode BlastProof;
    public static final BlastProofBedrockMode Bedrock;
    public static final BlastProofBedrockMode Any;
    private static final BlastProofBedrockMode[] a;

    public static BlastProofBedrockMode[] values() {
        return (BlastProofBedrockMode[])a.clone();
    }

    public static BlastProofBedrockMode valueOf(String string) {
        return Enum.valueOf(BlastProofBedrockMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlastProofBedrockMode() {
        void var2_-1;
        void var1_-1;
    }

    private static BlastProofBedrockMode[] a(Object[] objectArray) {
        return new BlastProofBedrockMode[]{BlastProof, Bedrock, Any};
    }

    static {
        long l = 0x5128078FE750L ^ 0x72438EE9BE8DL;
        BlastProof = new BlastProofBedrockMode("BlastProof", 0);
        Bedrock = new BlastProofBedrockMode("Bedrock", 1);
        Any = new BlastProofBedrockMode("Any", 2);
        a = ZkmStringPool.a("r", (Object)new Object[0], (long)6795273498723209890L, (long)l);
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

