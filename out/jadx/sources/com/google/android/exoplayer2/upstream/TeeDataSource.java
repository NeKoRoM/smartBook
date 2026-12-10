package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class TeeDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f80213a;

    /* JADX INFO: renamed from: b */
    private final DataSink f80214b;

    /* JADX INFO: renamed from: c */
    private boolean f80215c;

    /* JADX INFO: renamed from: d */
    private long f80216d;

    public TeeDataSource(DataSource dataSource, DataSink dataSink) {
        this.f80213a = (DataSource) Assertions.m73586e(dataSource);
        this.f80214b = (DataSink) Assertions.m73586e(dataSink);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        long jMo70779b = this.f80213a.mo70779b(dataSpec);
        this.f80216d = jMo70779b;
        if (jMo70779b == 0) {
            return 0L;
        }
        if (dataSpec.f80042h == -1 && jMo70779b != -1) {
            dataSpec = dataSpec.m73293f(0L, jMo70779b);
        }
        this.f80215c = true;
        this.f80214b.mo73217b(dataSpec);
        return this.f80216d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        try {
            this.f80213a.close();
        } finally {
            if (this.f80215c) {
                this.f80215c = false;
                this.f80214b.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80213a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f80213a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80213a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f80216d == 0) {
            return -1;
        }
        int i5 = this.f80213a.read(bArr, i3, i4);
        if (i5 > 0) {
            this.f80214b.write(bArr, i3, i5);
            long j3 = this.f80216d;
            if (j3 != -1) {
                this.f80216d = j3 - ((long) i5);
            }
        }
        return i5;
    }
}
