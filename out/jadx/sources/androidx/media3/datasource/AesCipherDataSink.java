package androidx.media3.datasource;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class AesCipherDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private final DataSink f40029a;

    /* JADX INFO: renamed from: b */
    private final byte[] f40030b;

    /* JADX INFO: renamed from: c */
    private final byte[] f40031c;

    /* JADX INFO: renamed from: d */
    private AesFlushingCipher f40032d;

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: b */
    public void mo33105b(DataSpec dataSpec) {
        this.f40029a.mo33105b(dataSpec);
        this.f40032d = new AesFlushingCipher(1, this.f40030b, dataSpec.f40082i, dataSpec.f40080g + dataSpec.f40075b);
    }

    @Override // androidx.media3.datasource.DataSink
    public void close() {
        this.f40032d = null;
        this.f40029a.close();
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i3, int i4) {
        if (this.f40031c == null) {
            ((AesFlushingCipher) Util.m32999i(this.f40032d)).m33112e(bArr, i3, i4);
            this.f40029a.write(bArr, i3, i4);
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            int iMin = Math.min(i4 - i5, this.f40031c.length);
            ((AesFlushingCipher) Util.m32999i(this.f40032d)).m33111d(bArr, i3 + i5, iMin, this.f40031c, 0);
            this.f40029a.write(this.f40031c, 0, iMin);
            i5 += iMin;
        }
    }
}
