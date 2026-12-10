package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.PriorityTaskManager;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class PriorityDataSourceFactory implements DataSource.Factory {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f80182a;

    /* JADX INFO: renamed from: b */
    private final PriorityTaskManager f80183b;

    /* JADX INFO: renamed from: c */
    private final int f80184c;

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriorityDataSource createDataSource() {
        return new PriorityDataSource(this.f80182a.createDataSource(), this.f80183b, this.f80184c);
    }
}
