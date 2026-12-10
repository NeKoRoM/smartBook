package androidx.media3.datasource;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
@Deprecated
public final class PriorityDataSourceFactory implements DataSource.Factory {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f40161a;

    /* JADX INFO: renamed from: b */
    private final PriorityTaskManager f40162b;

    /* JADX INFO: renamed from: c */
    private final int f40163c;

    @Override // androidx.media3.datasource.DataSource.Factory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriorityDataSource createDataSource() {
        return new PriorityDataSource(this.f40161a.createDataSource(), this.f40162b, this.f40163c);
    }
}
