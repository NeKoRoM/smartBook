package androidx.media3.datasource;

import android.content.Context;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
@Deprecated
public final class DefaultDataSourceFactory implements DataSource.Factory {

    /* JADX INFO: renamed from: a */
    private final Context f40109a;

    /* JADX INFO: renamed from: b */
    private final TransferListener f40110b;

    /* JADX INFO: renamed from: c */
    private final DataSource.Factory f40111c;

    @Override // androidx.media3.datasource.DataSource.Factory
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultDataSource createDataSource() {
        DefaultDataSource defaultDataSource = new DefaultDataSource(this.f40109a, this.f40111c.createDataSource());
        TransferListener transferListener = this.f40110b;
        if (transferListener != null) {
            defaultDataSource.mo33107c(transferListener);
        }
        return defaultDataSource;
    }
}
