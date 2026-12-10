package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ct */
/* JADX INFO: loaded from: classes2.dex */
public final class C21431ct extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    @Nullable
    private C21884jt f151133e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private byte[] f151134f;

    /* JADX INFO: renamed from: g */
    private int f151135g;

    /* JADX INFO: renamed from: h */
    private int f151136h;

    public C21431ct() {
        super(false);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws IOException {
        m137023b(c21884jt);
        this.f151133e = c21884jt;
        Uri uri = c21884jt.f154280a;
        String scheme = uri.getScheme();
        C21988le.m138530a("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i3 = u12.f159069a;
        String[] strArrSplit = schemeSpecificPart.split(StringUtils.COMMA, -1);
        if (strArrSplit.length != 2) {
            throw ga1.m136631a("Unexpected URI format: " + uri, (IllegalArgumentException) null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f151134f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e3) {
                throw ga1.m136631a("Error while parsing Base64 encoded string: " + str, e3);
            }
        } else {
            this.f151134f = u12.m141318c(URLDecoder.decode(str, C21557em.f152017a.name()));
        }
        long j3 = c21884jt.f154285f;
        byte[] bArr = this.f151134f;
        if (j3 > bArr.length) {
            this.f151134f = null;
            throw new C21626ft(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i4 = (int) j3;
        this.f151135g = i4;
        int length = bArr.length - i4;
        this.f151136h = length;
        long j4 = c21884jt.f154286g;
        if (j4 != -1) {
            this.f151136h = (int) Math.min(length, j4);
        }
        m137025c(c21884jt);
        long j5 = c21884jt.f154286g;
        return j5 != -1 ? j5 : this.f151136h;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() {
        if (this.f151134f != null) {
            this.f151134f = null;
            m137026e();
        }
        this.f151133e = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        C21884jt c21884jt = this.f151133e;
        if (c21884jt != null) {
            return c21884jt.f154280a;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f151136h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        byte[] bArr2 = this.f151134f;
        int i6 = u12.f159069a;
        System.arraycopy(bArr2, this.f151135g, bArr, i3, iMin);
        this.f151135g += iMin;
        this.f151136h -= iMin;
        m137024c(iMin);
        return iMin;
    }
}
