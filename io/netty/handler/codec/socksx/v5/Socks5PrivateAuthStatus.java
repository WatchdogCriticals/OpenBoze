/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ObjectUtil
 */
package io.netty.handler.codec.socksx.v5;

import io.netty.util.internal.ObjectUtil;

public final class Socks5PrivateAuthStatus
implements Comparable<Socks5PrivateAuthStatus> {
    public static final Socks5PrivateAuthStatus SUCCESS = new Socks5PrivateAuthStatus(0, "SUCCESS");
    public static final Socks5PrivateAuthStatus FAILURE = new Socks5PrivateAuthStatus(255, "FAILURE");
    private final byte byteValue;
    private final String name;
    private String text;

    public static Socks5PrivateAuthStatus valueOf(byte b) {
        switch (b) {
            case 0: {
                return SUCCESS;
            }
            case -1: {
                return FAILURE;
            }
        }
        return new Socks5PrivateAuthStatus(b);
    }

    private Socks5PrivateAuthStatus(int byteValue) {
        this(byteValue, "UNKNOWN");
    }

    public Socks5PrivateAuthStatus(int byteValue, String name) {
        this.name = (String)ObjectUtil.checkNotNull((Object)name, (String)"name");
        this.byteValue = (byte)byteValue;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public boolean isSuccess() {
        return this.byteValue == 0;
    }

    public int hashCode() {
        return this.byteValue;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Socks5PrivateAuthStatus)) {
            return false;
        }
        return this.byteValue == ((Socks5PrivateAuthStatus)obj).byteValue;
    }

    @Override
    public int compareTo(Socks5PrivateAuthStatus o) {
        return this.byteValue - o.byteValue;
    }

    public String toString() {
        String text = this.text;
        if (text == null) {
            this.text = text = this.name + '(' + (this.byteValue & 0xFF) + ')';
        }
        return text;
    }
}

