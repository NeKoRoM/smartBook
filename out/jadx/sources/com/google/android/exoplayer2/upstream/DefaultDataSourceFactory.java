package com.google.android.exoplayer2.upstream;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DefaultDataSourceFactory implements DataSource.Factory {

    /* JADX INFO: renamed from: a */
    private final Context f80093a;

    /* JADX INFO: renamed from: b */
    private final TransferListener f80094b;

    /* JADX INFO: renamed from: c */
    private final DataSource.Factory f80095c;

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultDataSource createDataSource() {
        DefaultDataSource defaultDataSource = new DefaultDataSource(this.f80093a, this.f80095c.createDataSource());
        TransferListener transferListener = this.f80094b;
        if (transferListener != null) {
            defaultDataSource.mo70780d(transferListener);
        }
        return defaultDataSource;
    }
}
