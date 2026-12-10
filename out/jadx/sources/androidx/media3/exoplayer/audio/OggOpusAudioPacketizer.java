package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.extractor.OpusUtil;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class OggOpusAudioPacketizer {

    /* JADX INFO: renamed from: d */
    private static final byte[] f41434d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Ascii.f52483FS, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    private static final byte[] f41435e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, Ascii.f52493VT, -103, 87, 83, 1, Ascii.DLE, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    private ByteBuffer f41436a = AudioProcessor.f39662a;

    /* JADX INFO: renamed from: c */
    private int f41438c = 0;

    /* JADX INFO: renamed from: b */
    private int f41437b = 2;

    /* JADX INFO: renamed from: b */
    private ByteBuffer m34793b(ByteBuffer byteBuffer, byte[] bArr) {
        int i3;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        int i5 = (i4 + 255) / 255;
        int length = i5 + 27 + i4;
        if (this.f41437b == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f41434d.length;
            length += f41435e.length + length2;
            i3 = length2;
        } else {
            i3 = 0;
        }
        ByteBuffer byteBufferM34794c = m34794c(length);
        if (this.f41437b == 2) {
            if (bArr != null) {
                m34795e(byteBufferM34794c, bArr);
            } else {
                byteBufferM34794c.put(f41434d);
            }
            byteBufferM34794c.put(f41435e);
        }
        int iM37320j = this.f41438c + OpusUtil.m37320j(byteBuffer);
        this.f41438c = iM37320j;
        m34796f(byteBufferM34794c, iM37320j, this.f41437b, i5, false);
        for (int i6 = 0; i6 < i5; i6++) {
            if (i4 >= 255) {
                byteBufferM34794c.put((byte) -1);
                i4 -= 255;
            } else {
                byteBufferM34794c.put((byte) i4);
                i4 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM34794c.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM34794c.flip();
        if (this.f41437b == 2) {
            byte[] bArrArray = byteBufferM34794c.array();
            int iArrayOffset = byteBufferM34794c.arrayOffset() + i3;
            byte[] bArr2 = f41435e;
            byteBufferM34794c.putInt(i3 + bArr2.length + 22, Util.m33026s(bArrArray, iArrayOffset + bArr2.length, byteBufferM34794c.limit() - byteBufferM34794c.position(), 0));
        } else {
            byteBufferM34794c.putInt(22, Util.m33026s(byteBufferM34794c.array(), byteBufferM34794c.arrayOffset(), byteBufferM34794c.limit() - byteBufferM34794c.position(), 0));
        }
        this.f41437b++;
        return byteBufferM34794c;
    }

    /* JADX INFO: renamed from: c */
    private ByteBuffer m34794c(int i3) {
        if (this.f41436a.capacity() < i3) {
            this.f41436a = ByteBuffer.allocate(i3).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f41436a.clear();
        }
        return this.f41436a;
    }

    /* JADX INFO: renamed from: e */
    private void m34795e(ByteBuffer byteBuffer, byte[] bArr) {
        m34796f(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(UnsignedBytes.m81760a(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, Util.m33026s(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }

    /* JADX INFO: renamed from: f */
    private void m34796f(ByteBuffer byteBuffer, long j3, int i3, int i4, boolean z2) {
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
    public void m34797a(DecoderInputBuffer decoderInputBuffer, List list) {
        Assertions.m32644e(decoderInputBuffer.f40325f);
        if (decoderInputBuffer.f40325f.limit() - decoderInputBuffer.f40325f.position() == 0) {
            return;
        }
        this.f41436a = m34793b(decoderInputBuffer.f40325f, (this.f41437b == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        decoderInputBuffer.mo33350b();
        decoderInputBuffer.m33368n(this.f41436a.remaining());
        decoderInputBuffer.f40325f.put(this.f41436a);
        decoderInputBuffer.m33369p();
    }

    /* JADX INFO: renamed from: d */
    public void m34798d() {
        this.f41436a = AudioProcessor.f39662a;
        this.f41438c = 0;
        this.f41437b = 2;
    }
}
