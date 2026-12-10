package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class PlaceholderDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    public static final PlaceholderDataSource f40153a = new PlaceholderDataSource();

    /* JADX INFO: renamed from: b */
    public static final DataSource.Factory f40154b = new DataSource.Factory() { // from class: androidx.media3.datasource.e
        @Override // androidx.media3.datasource.DataSource.Factory
        public final DataSource createDataSource() {
            return PlaceholderDataSource.m33181d();
        }
    };

    private PlaceholderDataSource() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ PlaceholderDataSource m33181d() {
        return new PlaceholderDataSource();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
    }

    @Override // androidx.media3.datasource.DataSource
    public /* synthetic */ Map getResponseHeaders() {
        return AbstractC2556a.m33195a(this);
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return null;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        throw new UnsupportedOperationException();
    }
}
