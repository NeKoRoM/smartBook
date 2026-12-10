package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class ByteArrayDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final byte[] f40051e;

    /* JADX INFO: renamed from: f */
    private Uri f40052f;

    /* JADX INFO: renamed from: g */
    private int f40053g;

    /* JADX INFO: renamed from: h */
    private int f40054h;

    /* JADX INFO: renamed from: i */
    private boolean f40055i;

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws DataSourceException {
        this.f40052f = dataSpec.f40074a;
        m33115f(dataSpec);
        long j3 = dataSpec.f40080g;
        byte[] bArr = this.f40051e;
        if (j3 > bArr.length) {
            throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        this.f40053g = (int) j3;
        int length = bArr.length - ((int) j3);
        this.f40054h = length;
        long j4 = dataSpec.f40081h;
        if (j4 != -1) {
            this.f40054h = (int) Math.min(length, j4);
        }
        this.f40055i = true;
        m33116g(dataSpec);
        long j5 = dataSpec.f40081h;
        return j5 != -1 ? j5 : this.f40054h;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f40055i) {
            this.f40055i = false;
            m33114e();
        }
        this.f40052f = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40052f;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f40054h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        System.arraycopy(this.f40051e, this.f40053g, bArr, i3, iMin);
        this.f40053g += iMin;
        this.f40054h -= iMin;
        m33113d(iMin);
        return iMin;
    }
}
