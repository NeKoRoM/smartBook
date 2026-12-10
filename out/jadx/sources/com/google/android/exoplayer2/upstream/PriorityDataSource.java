package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class PriorityDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f80176a;

    /* JADX INFO: renamed from: b */
    private final PriorityTaskManager f80177b;

    /* JADX INFO: renamed from: c */
    private final int f80178c;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f80179a;

        /* JADX INFO: renamed from: b */
        private final PriorityTaskManager f80180b;

        /* JADX INFO: renamed from: c */
        private final int f80181c;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriorityDataSource createDataSource() {
            return new PriorityDataSource(this.f80179a.createDataSource(), this.f80180b, this.f80181c);
        }
    }

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int i3) {
        this.f80176a = (DataSource) Assertions.m73586e(dataSource);
        this.f80177b = (PriorityTaskManager) Assertions.m73586e(priorityTaskManager);
        this.f80178c = i3;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        this.f80177b.m73892c(this.f80178c);
        return this.f80176a.mo70779b(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80176a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80176a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f80176a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80176a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        this.f80177b.m73892c(this.f80178c);
        return this.f80176a.read(bArr, i3, i4);
    }
}
