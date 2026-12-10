package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f41691a;

    public DefaultHlsDataSourceFactory(DataSource.Factory factory) {
        this.f41691a = factory;
    }

    @Override // androidx.media3.exoplayer.hls.HlsDataSourceFactory
    /* JADX INFO: renamed from: a */
    public DataSource mo35058a(int i3) {
        return this.f41691a.createDataSource();
    }
}
