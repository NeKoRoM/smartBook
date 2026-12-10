package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class StatsDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f40176a;

    /* JADX INFO: renamed from: b */
    private long f40177b;

    /* JADX INFO: renamed from: c */
    private Uri f40178c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    private Map f40179d = Collections.emptyMap();

    public StatsDataSource(DataSource dataSource) {
        this.f40176a = (DataSource) Assertions.m32644e(dataSource);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        this.f40178c = dataSpec.f40074a;
        this.f40179d = Collections.emptyMap();
        long jMo33106b = this.f40176a.mo33106b(dataSpec);
        this.f40178c = (Uri) Assertions.m32644e(getUri());
        this.f40179d = getResponseHeaders();
        return jMo33106b;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40176a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40176a.close();
    }

    /* JADX INFO: renamed from: d */
    public long m33187d() {
        return this.f40177b;
    }

    /* JADX INFO: renamed from: e */
    public Uri m33188e() {
        return this.f40178c;
    }

    /* JADX INFO: renamed from: f */
    public Map m33189f() {
        return this.f40179d;
    }

    /* JADX INFO: renamed from: g */
    public void m33190g() {
        this.f40177b = 0L;
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f40176a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40176a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        int i5 = this.f40176a.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f40177b += (long) i5;
        }
        return i5;
    }
}
