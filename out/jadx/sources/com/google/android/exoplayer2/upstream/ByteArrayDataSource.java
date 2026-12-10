package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class ByteArrayDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final byte[] f79967e;

    /* JADX INFO: renamed from: f */
    private Uri f79968f;

    /* JADX INFO: renamed from: g */
    private int f79969g;

    /* JADX INFO: renamed from: h */
    private int f79970h;

    /* JADX INFO: renamed from: i */
    private boolean f79971i;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws DataSourceException {
        this.f79968f = dataSpec.f80035a;
        m73215k(dataSpec);
        long j3 = dataSpec.f80041g;
        byte[] bArr = this.f79967e;
        if (j3 > bArr.length) {
            throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        this.f79969g = (int) j3;
        int length = bArr.length - ((int) j3);
        this.f79970h = length;
        long j4 = dataSpec.f80042h;
        if (j4 != -1) {
            this.f79970h = (int) Math.min(length, j4);
        }
        this.f79971i = true;
        m73216l(dataSpec);
        long j5 = dataSpec.f80042h;
        return j5 != -1 ? j5 : this.f79970h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f79971i) {
            this.f79971i = false;
            m73214j();
        }
        this.f79968f = null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f79968f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f79970h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        System.arraycopy(this.f79967e, this.f79969g, bArr, i3, iMin);
        this.f79969g += iMin;
        this.f79970h -= iMin;
        m73213i(iMin);
        return iMin;
    }
}
