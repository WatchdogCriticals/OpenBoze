/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.DecoderResult
 *  io.netty.util.internal.ObjectUtil
 *  io.netty.util.internal.StringUtil
 */
package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.socksx.v5.AbstractSocks5Message;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthStatus;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultSocks5PrivateAuthResponse
extends AbstractSocks5Message
implements Socks5PrivateAuthResponse {
    private final Socks5PrivateAuthStatus status;

    public DefaultSocks5PrivateAuthResponse(Socks5PrivateAuthStatus authStatus) {
        this.status = (Socks5PrivateAuthStatus)ObjectUtil.checkNotNull((Object)authStatus, (String)"authStatus");
    }

    @Override
    public Socks5PrivateAuthStatus status() {
        return this.status;
    }

    public String toString() {
        StringBuilder buf = new StringBuilder(StringUtil.simpleClassName((Object)this));
        DecoderResult decoderResult = this.decoderResult();
        if (!decoderResult.isSuccess()) {
            buf.append("(decoderResult: ");
            buf.append(decoderResult);
            buf.append(", status: ");
            buf.append(this.status);
            buf.append(')');
        } else {
            buf.append("(status: ");
            buf.append(this.status);
            buf.append(')');
        }
        return buf.toString();
    }
}

