/*
 * Decompiled with CFR 0.152.
 */
package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.socksx.v5.Socks5Message;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthStatus;

public interface Socks5PrivateAuthResponse
extends Socks5Message {
    public Socks5PrivateAuthStatus status();
}

