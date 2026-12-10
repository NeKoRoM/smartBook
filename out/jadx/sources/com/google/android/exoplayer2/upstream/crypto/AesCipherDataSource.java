package com.google.android.exoplayer2.upstream.crypto;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AesCipherDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f80351a;

    /* JADX INFO: renamed from: b */
    private final byte[] f80352b;

    /* JADX INFO: renamed from: c */
    private AesFlushingCipher f80353c;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        long jMo70779b = this.f80351a.mo70779b(dataSpec);
        this.f80353c = new AesFlushingCipher(2, this.f80352b, dataSpec.f80043i, dataSpec.f80041g + dataSpec.f80036b);
        return jMo70779b;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80353c = null;
        this.f80351a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80351a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f80351a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80351a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f80351a.read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        ((AesFlushingCipher) Util.m74036j(this.f80353c)).m73564e(bArr, i3, i5);
        return i5;
    }
}
