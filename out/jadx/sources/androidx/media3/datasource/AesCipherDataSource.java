package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class AesCipherDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f40033a;

    /* JADX INFO: renamed from: b */
    private final byte[] f40034b;

    /* JADX INFO: renamed from: c */
    private AesFlushingCipher f40035c;

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        long jMo33106b = this.f40033a.mo33106b(dataSpec);
        this.f40035c = new AesFlushingCipher(2, this.f40034b, dataSpec.f40082i, dataSpec.f40080g + dataSpec.f40075b);
        return jMo33106b;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40033a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40035c = null;
        this.f40033a.close();
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return this.f40033a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40033a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f40033a.read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        ((AesFlushingCipher) Util.m32999i(this.f40035c)).m33112e(bArr, i3, i5);
        return i5;
    }
}
