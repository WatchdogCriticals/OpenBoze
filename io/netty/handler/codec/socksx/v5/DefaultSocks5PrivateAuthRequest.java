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
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthRequest;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultSocks5PrivateAuthRequest
extends AbstractSocks5Message
implements Socks5PrivateAuthRequest {
    private final byte[] privateToken;

    public DefaultSocks5PrivateAuthRequest(byte[] privateAuthToken) {
        this.privateToken = (byte[])((byte[])ObjectUtil.checkNotNull((Object)privateAuthToken, (String)"privateToken")).clone();
    }

    @Override
    public byte[] privateToken() {
        return (byte[])this.privateToken.clone();
    }

    public String toString() {
        StringBuilder buf = new StringBuilder(StringUtil.simpleClassName((Object)this));
        DecoderResult decoderResult = this.decoderResult();
        if (!decoderResult.isSuccess()) {
            buf.append("(decoderResult: ");
            buf.append(decoderResult);
            buf.append(", privateToken: ****)");
        } else {
            buf.append("(privateToken: ****)");
        }
        return buf.toString();
    }
}

