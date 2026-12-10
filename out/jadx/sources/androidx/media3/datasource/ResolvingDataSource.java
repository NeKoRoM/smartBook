package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class ResolvingDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f40171a;

    /* JADX INFO: renamed from: b */
    private final Resolver f40172b;

    /* JADX INFO: renamed from: c */
    private boolean f40173c;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f40174a;

        /* JADX INFO: renamed from: b */
        private final Resolver f40175b;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResolvingDataSource createDataSource() {
            return new ResolvingDataSource(this.f40174a.createDataSource(), this.f40175b);
        }
    }

    public interface Resolver {
        /* JADX INFO: renamed from: a */
        Uri m33185a(Uri uri);

        /* JADX INFO: renamed from: b */
        DataSpec m33186b(DataSpec dataSpec);
    }

    public ResolvingDataSource(DataSource dataSource, Resolver resolver) {
        this.f40171a = dataSource;
        this.f40172b = resolver;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        DataSpec dataSpecM33186b = this.f40172b.m33186b(dataSpec);
        this.f40173c = true;
        return this.f40171a.mo33106b(dataSpecM33186b);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40171a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f40173c) {
            this.f40173c = false;
            this.f40171a.close();
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f40171a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        Uri uri = this.f40171a.getUri();
        if (uri == null) {
            return null;
        }
        return this.f40172b.m33185a(uri);
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return this.f40171a.read(bArr, i3, i4);
    }
}
