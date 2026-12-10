package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class ResolvingDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f80192a;

    /* JADX INFO: renamed from: b */
    private final Resolver f80193b;

    /* JADX INFO: renamed from: c */
    private boolean f80194c;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f80195a;

        /* JADX INFO: renamed from: b */
        private final Resolver f80196b;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResolvingDataSource createDataSource() {
            return new ResolvingDataSource(this.f80195a.createDataSource(), this.f80196b);
        }
    }

    public interface Resolver {
        /* JADX INFO: renamed from: a */
        Uri m73389a(Uri uri);

        /* JADX INFO: renamed from: b */
        DataSpec m73390b(DataSpec dataSpec);
    }

    public ResolvingDataSource(DataSource dataSource, Resolver resolver) {
        this.f80192a = dataSource;
        this.f80193b = resolver;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        DataSpec dataSpecM73390b = this.f80193b.m73390b(dataSpec);
        this.f80194c = true;
        return this.f80192a.mo70779b(dataSpecM73390b);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f80194c) {
            this.f80194c = false;
            this.f80192a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80192a.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return this.f80192a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        Uri uri = this.f80192a.getUri();
        if (uri == null) {
            return null;
        }
        return this.f80193b.m73389a(uri);
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return this.f80192a.read(bArr, i3, i4);
    }
}
