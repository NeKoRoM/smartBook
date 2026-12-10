package com.google.android.exoplayer2.audio;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class OggOpusAudioPacketizer {

    /* JADX INFO: renamed from: d */
    private static final byte[] f74875d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Ascii.f52483FS, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    private static final byte[] f74876e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, Ascii.f52493VT, -103, 87, 83, 1, Ascii.DLE, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    private ByteBuffer f74877a;

    /* JADX INFO: renamed from: b */
    private int f74878b;

    /* JADX INFO: renamed from: c */
    private int f74879c;

    /* JADX INFO: renamed from: b */
    private ByteBuffer m68945b(ByteBuffer byteBuffer, byte[] bArr) {
        int i3;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        int i5 = (i4 + 255) / 255;
        int length = i5 + 27 + i4;
        if (this.f74878b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f74875d.length;
            length += f74876e.length + length2;
            i3 = length2;
        } else {
            i3 = 0;
        }
        ByteBuffer byteBufferM68946c = m68946c(length);
        if (this.f74878b == 2) {
            if (bArr != null) {
                m68947e(byteBufferM68946c, bArr);
            } else {
                byteBufferM68946c.put(f74875d);
            }
            byteBufferM68946c.put(f74876e);
        }
        int iM68959i = this.f74879c + OpusUtil.m68959i(byteBuffer);
        this.f74879c = iM68959i;
        m68948f(byteBufferM68946c, iM68959i, this.f74878b, i5, false);
        for (int i6 = 0; i6 < i5; i6++) {
            if (i4 >= 255) {
                byteBufferM68946c.put((byte) -1);
                i4 -= 255;
            } else {
                byteBufferM68946c.put((byte) i4);
                i4 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM68946c.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM68946c.flip();
        if (this.f74878b == 2) {
            byte[] bArrArray = byteBufferM68946c.array();
            int iArrayOffset = byteBufferM68946c.arrayOffset() + i3;
            byte[] bArr2 = f74876e;
            byteBufferM68946c.putInt(i3 + bArr2.length + 22, Util.m74056t(bArrArray, iArrayOffset + bArr2.length, byteBufferM68946c.limit() - byteBufferM68946c.position(), 0));
        } else {
            byteBufferM68946c.putInt(22, Util.m74056t(byteBufferM68946c.array(), byteBufferM68946c.arrayOffset(), byteBufferM68946c.limit() - byteBufferM68946c.position(), 0));
        }
        this.f74878b++;
        return byteBufferM68946c;
    }

    /* JADX INFO: renamed from: c */
    private ByteBuffer m68946c(int i3) {
        if (this.f74877a.capacity() < i3) {
            this.f74877a = ByteBuffer.allocate(i3).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f74877a.clear();
        }
        return this.f74877a;
    }

    /* JADX INFO: renamed from: e */
    private void m68947e(ByteBuffer byteBuffer, byte[] bArr) {
        m68948f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(UnsignedBytes.m81760a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, Util.m74056t(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    /* JADX INFO: renamed from: f */
    private void m68948f(ByteBuffer byteBuffer, long j3, int i3, int i4, boolean z2) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z2 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j3);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i3);
        byteBuffer.putInt(0);
        byteBuffer.put(UnsignedBytes.m81760a(i4));
    }

    /* JADX INFO: renamed from: a */
    public void m68949a(DecoderInputBuffer decoderInputBuffer, List list) {
        Assertions.m73586e(decoderInputBuffer.f75032f);
        if (decoderInputBuffer.f75032f.limit() - decoderInputBuffer.f75032f.position() == 0) {
            return;
        }
        this.f74877a = m68945b(decoderInputBuffer.f75032f, (this.f74878b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        decoderInputBuffer.mo69043b();
        decoderInputBuffer.m69062n(this.f74877a.remaining());
        decoderInputBuffer.f75032f.put(this.f74877a);
        decoderInputBuffer.m69063p();
    }

    /* JADX INFO: renamed from: d */
    public void m68950d() {
        this.f74877a = AudioProcessor.f74645a;
        this.f74879c = 0;
        this.f74878b = 2;
    }
}
