package androidx.media3.datasource;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import com.google.common.base.Charsets;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class DataSchemeDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private DataSpec f40062e;

    /* JADX INFO: renamed from: f */
    private byte[] f40063f;

    /* JADX INFO: renamed from: g */
    private int f40064g;

    /* JADX INFO: renamed from: h */
    private int f40065h;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws ParserException, DataSourceException {
        m33115f(dataSpec);
        this.f40062e = dataSpec;
        Uri uriNormalizeScheme = dataSpec.f40074a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        Assertions.m32641b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM32977a1 = Util.m32977a1(uriNormalizeScheme.getSchemeSpecificPart(), StringUtils.COMMA);
        if (strArrM32977a1.length != 2) {
            throw ParserException.m32134b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM32977a1[1];
        if (strArrM32977a1[0].contains(";base64")) {
            try {
                this.f40063f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e3) {
                throw ParserException.m32134b("Error while parsing Base64 encoded string: " + str, e3);
            }
        } else {
            this.f40063f = Util.m33018o0(URLDecoder.decode(str, Charsets.f85966a.name()));
        }
        long j3 = dataSpec.f40080g;
        byte[] bArr = this.f40063f;
        if (j3 > bArr.length) {
            this.f40063f = null;
            throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i3 = (int) j3;
        this.f40064g = i3;
        int length = bArr.length - i3;
        this.f40065h = length;
        long j4 = dataSpec.f40081h;
        if (j4 != -1) {
            this.f40065h = (int) Math.min(length, j4);
        }
        m33116g(dataSpec);
        long j5 = dataSpec.f40081h;
        return j5 != -1 ? j5 : this.f40065h;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f40063f != null) {
            this.f40063f = null;
            m33114e();
        }
        this.f40062e = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        DataSpec dataSpec = this.f40062e;
        if (dataSpec != null) {
            return dataSpec.f40074a;
        }
        return null;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f40065h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        System.arraycopy(Util.m32999i(this.f40063f), this.f40064g, bArr, i3, iMin);
        this.f40064g += iMin;
        this.f40065h -= iMin;
        m33113d(iMin);
        return iMin;
    }
}
