/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.DecoderException
 *  io.netty.handler.codec.DecoderResult
 *  io.netty.util.internal.EmptyArrays
 */
package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PrivateAuthRequest;
import io.netty.util.internal.EmptyArrays;
import java.util.List;

public final class Socks5PrivateAuthRequestDecoder
extends ByteToMessageDecoder {
    private boolean decoded;

    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        try {
            if (this.decoded) {
                int readableBytes = in.readableBytes();
                if (readableBytes > 0) {
                    out.add(in.readRetainedSlice(readableBytes));
                }
                return;
            }
            if (in.readableBytes() < 2) {
                return;
            }
            int startOffset = in.readerIndex();
            byte version = in.getByte(startOffset);
            if (version != 1) {
                throw new DecoderException("unsupported subnegotiation version: " + version + " (expected: 1)");
            }
            short tokenLength = in.getUnsignedByte(startOffset + 1);
            if (in.readableBytes() < 2 + tokenLength) {
                return;
            }
            in.skipBytes(2);
            byte[] token = new byte[tokenLength];
            in.readBytes(token);
            out.add(new DefaultSocks5PrivateAuthRequest(token));
            this.decoded = true;
        }
        catch (Exception e) {
            this.fail(out, e);
        }
    }

    private void fail(List<Object> out, Exception cause) {
        if (!(cause instanceof DecoderException)) {
            cause = new DecoderException((Throwable)cause);
        }
        this.decoded = true;
        DefaultSocks5PrivateAuthRequest m = new DefaultSocks5PrivateAuthRequest(EmptyArrays.EMPTY_BYTES);
        m.setDecoderResult(DecoderResult.failure((Throwable)cause));
        out.add(m);
    }
}

