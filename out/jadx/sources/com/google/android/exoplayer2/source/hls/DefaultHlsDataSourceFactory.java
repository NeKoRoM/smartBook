package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.DataSource;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f77789a;

    public DefaultHlsDataSourceFactory(DataSource.Factory factory) {
        this.f77789a = factory;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    /* JADX INFO: renamed from: a */
    public DataSource mo71506a(int i3) {
        return this.f77789a.createDataSource();
    }
}
