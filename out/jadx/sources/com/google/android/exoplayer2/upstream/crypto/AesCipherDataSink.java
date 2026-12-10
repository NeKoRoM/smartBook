package com.google.android.exoplayer2.upstream.crypto;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class AesCipherDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private final DataSink f80347a;

    /* JADX INFO: renamed from: b */
    private final byte[] f80348b;

    /* JADX INFO: renamed from: c */
    private final byte[] f80349c;

    /* JADX INFO: renamed from: d */
    private AesFlushingCipher f80350d;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* JADX INFO: renamed from: b */
    public void mo73217b(DataSpec dataSpec) {
        this.f80347a.mo73217b(dataSpec);
        this.f80350d = new AesFlushingCipher(1, this.f80348b, dataSpec.f80043i, dataSpec.f80041g + dataSpec.f80036b);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() {
        this.f80350d = null;
        this.f80347a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i3, int i4) {
        if (this.f80349c == null) {
            ((AesFlushingCipher) Util.m74036j(this.f80350d)).m73564e(bArr, i3, i4);
            this.f80347a.write(bArr, i3, i4);
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            int iMin = Math.min(i4 - i5, this.f80349c.length);
            ((AesFlushingCipher) Util.m74036j(this.f80350d)).m73563d(bArr, i3 + i5, iMin, this.f80349c, 0);
            this.f80347a.write(this.f80349c, 0, iMin);
            i5 += iMin;
        }
    }
}
