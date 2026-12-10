package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class C2Mp3TimestampTracker {

    /* JADX INFO: renamed from: a */
    private long f76416a;

    /* JADX INFO: renamed from: b */
    private long f76417b;

    /* JADX INFO: renamed from: c */
    private boolean f76418c;

    C2Mp3TimestampTracker() {
    }

    /* JADX INFO: renamed from: a */
    private long m70100a(long j3) {
        return this.f76416a + Math.max(0L, ((this.f76417b - 529) * 1000000) / j3);
    }

    /* JADX INFO: renamed from: b */
    public long m70101b(Format format) {
        return m70100a(format.f73577B);
    }

    /* JADX INFO: renamed from: c */
    public void m70102c() {
        this.f76416a = 0L;
        this.f76417b = 0L;
        this.f76418c = false;
    }

    /* JADX INFO: renamed from: d */
    public long m70103d(Format format, DecoderInputBuffer decoderInputBuffer) {
        if (this.f76417b == 0) {
            this.f76416a = decoderInputBuffer.f75034h;
        }
        if (this.f76418c) {
            return decoderInputBuffer.f75034h;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m73586e(decoderInputBuffer.f75032f);
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            i3 = (i3 << 8) | (byteBuffer.get(i4) & 255);
        }
        int iM68943m = MpegAudioUtil.m68943m(i3);
        if (iM68943m != -1) {
            long jM70100a = m70100a(format.f73577B);
            this.f76417b += (long) iM68943m;
            return jM70100a;
        }
        this.f76418c = true;
        this.f76417b = 0L;
        this.f76416a = decoderInputBuffer.f75034h;
        Log.m73742i("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return decoderInputBuffer.f75034h;
    }
}
