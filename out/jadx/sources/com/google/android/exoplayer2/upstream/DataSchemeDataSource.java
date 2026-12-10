package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DataSchemeDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private DataSpec f80023e;

    /* JADX INFO: renamed from: f */
    private byte[] f80024f;

    /* JADX INFO: renamed from: g */
    private int f80025g;

    /* JADX INFO: renamed from: h */
    private int f80026h;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws DataSourceException, ParserException {
        m73215k(dataSpec);
        this.f80023e = dataSpec;
        Uri uriNormalizeScheme = dataSpec.f80035a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        Assertions.m73583b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM73998U0 = Util.m73998U0(uriNormalizeScheme.getSchemeSpecificPart(), StringUtils.COMMA);
        if (strArrM73998U0.length != 2) {
            throw ParserException.m67975b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM73998U0[1];
        if (strArrM73998U0[0].contains(";base64")) {
            try {
                this.f80024f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e3) {
                throw ParserException.m67975b("Error while parsing Base64 encoded string: " + str, e3);
            }
        } else {
            this.f80024f = Util.m74034i0(URLDecoder.decode(str, Charsets.f85966a.name()));
        }
        long j3 = dataSpec.f80041g;
        byte[] bArr = this.f80024f;
        if (j3 > bArr.length) {
            this.f80024f = null;
            throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i3 = (int) j3;
        this.f80025g = i3;
        int length = bArr.length - i3;
        this.f80026h = length;
        long j4 = dataSpec.f80042h;
        if (j4 != -1) {
            this.f80026h = (int) Math.min(length, j4);
        }
        m73216l(dataSpec);
        long j5 = dataSpec.f80042h;
        return j5 != -1 ? j5 : this.f80026h;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f80024f != null) {
            this.f80024f = null;
            m73214j();
        }
        this.f80023e = null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSpec dataSpec = this.f80023e;
        if (dataSpec != null) {
            return dataSpec.f80035a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f80026h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        System.arraycopy(Util.m74036j(this.f80024f), this.f80025g, bArr, i3, iMin);
        this.f80025g += iMin;
        this.f80026h -= iMin;
        m73213i(iMin);
        return iMin;
    }
}
