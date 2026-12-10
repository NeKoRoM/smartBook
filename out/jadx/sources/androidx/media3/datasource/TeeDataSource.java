package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class TeeDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f40180a;

    /* JADX INFO: renamed from: b */
    private final DataSink f40181b;

    /* JADX INFO: renamed from: c */
    private boolean f40182c;

    /* JADX INFO: renamed from: d */
    private long f40183d;

    public TeeDataSource(DataSource dataSource, DataSink dataSink) {
        this.f40180a = (DataSource) Assertions.m32644e(dataSource);
        this.f40181b = (DataSink) Assertions.m32644e(dataSink);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        long jMo33106b = this.f40180a.mo33106b(dataSpec);
        this.f40183d = jMo33106b;
        if (jMo33106b == 0) {
            return 0L;
        }
        if (dataSpec.f40081h == -1 && jMo33106b != -1) {
            dataSpec = dataSpec.m33128f(0L, jMo33106b);
        }
        this.f40182c = true;
        this.f40181b.mo33105b(dataSpec);
        return this.f40183d;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40180a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        try {
            this.f40180a.close();
        } finally {
            if (this.f40182c) {
                this.f40182c = false;
                this.f40181b.close();
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f40180a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40180a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (this.f40183d == 0) {
            return -1;
        }
        int i5 = this.f40180a.read(bArr, i3, i4);
        if (i5 > 0) {
            this.f40181b.write(bArr, i3, i5);
            long j3 = this.f40183d;
            if (j3 != -1) {
                this.f40183d = j3 - ((long) i5);
            }
        }
        return i5;
    }
}
