package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class StatsDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f80209a;

    /* JADX INFO: renamed from: b */
    private long f80210b;

    /* JADX INFO: renamed from: c */
    private Uri f80211c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    private Map f80212d = Collections.emptyMap();

    public StatsDataSource(DataSource dataSource) {
        this.f80209a = (DataSource) Assertions.m73586e(dataSource);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        this.f80211c = dataSpec.f80035a;
        this.f80212d = Collections.emptyMap();
        long jMo70779b = this.f80209a.mo70779b(dataSpec);
        this.f80211c = (Uri) Assertions.m73586e(getUri());
        this.f80212d = getResponseHeaders();
        return jMo70779b;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80209a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80209a.mo70780d(transferListener);
    }

    /* JADX INFO: renamed from: g */
    public long m73399g() {
        return this.f80210b;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f80209a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80209a.getUri();
    }

    /* JADX INFO: renamed from: i */
    public Uri m73400i() {
        return this.f80211c;
    }

    /* JADX INFO: renamed from: j */
    public Map m73401j() {
        return this.f80212d;
    }

    /* JADX INFO: renamed from: k */
    public void m73402k() {
        this.f80210b = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        int i5 = this.f80209a.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f80210b += (long) i5;
        }
        return i5;
    }
}
