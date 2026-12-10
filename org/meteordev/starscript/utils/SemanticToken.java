/*
 * Decompiled with CFR 0.152.
 */
package org.meteordev.starscript.utils;

import org.meteordev.starscript.utils.SemanticTokenType;

public class SemanticToken {
    public final SemanticTokenType type;
    public final int start;
    public final int end;

    public SemanticToken(SemanticTokenType type, int start, int end) {
        this.type = type;
        this.start = start;
        this.end = end;
    }
}

