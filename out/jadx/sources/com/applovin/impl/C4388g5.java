package com.applovin.impl;

import android.net.Uri;
import android.util.Base64;
import com.applovin.exoplayer2.common.base.Charsets;
import com.facebook.ads.AdError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URLDecoder;

/* JADX INFO: renamed from: com.applovin.impl.g5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4388g5 extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private C4535k5 f54616e;

    /* JADX INFO: renamed from: f */
    private byte[] f54617f;

    /* JADX INFO: renamed from: g */
    private int f54618g;

    /* JADX INFO: renamed from: h */
    private int f54619h;

    public C4388g5() {
        super(false);
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) {
        if (i4 == 0) {
            return 0;
        }
        int i5 = this.f54619h;
        if (i5 == 0) {
            return -1;
        }
        int iMin = Math.min(i4, i5);
        System.arraycopy(AbstractC5288xp.m53932a((Object) this.f54617f), this.f54618g, bArr, i3, iMin);
        this.f54618g += iMin;
        this.f54619h -= iMin;
        m45736d(iMin);
        return iMin;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws C4462i5, C4250ch {
        m45734b(c4535k5);
        this.f54616e = c4535k5;
        Uri uri = c4535k5.f55699a;
        String scheme = uri.getScheme();
        AbstractC4198b1.m46367a("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM53956a = AbstractC5288xp.m53956a(uri.getSchemeSpecificPart(), StringUtils.COMMA);
        if (strArrM53956a.length != 2) {
            throw C4250ch.m46850b("Unexpected URI format: " + uri, null);
        }
        String str = strArrM53956a[1];
        if (strArrM53956a[0].contains(";base64")) {
            try {
                this.f54617f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e3) {
                throw C4250ch.m46850b("Error while parsing Base64 encoded string: " + str, e3);
            }
        } else {
            this.f54617f = AbstractC5288xp.m53982c(URLDecoder.decode(str, Charsets.US_ASCII.name()));
        }
        long j3 = c4535k5.f55705g;
        byte[] bArr = this.f54617f;
        if (j3 > bArr.length) {
            this.f54617f = null;
            throw new C4462i5(AdError.REMOTE_ADS_SERVICE_ERROR);
        }
        int i3 = (int) j3;
        this.f54618g = i3;
        int length = bArr.length - i3;
        this.f54619h = length;
        long j4 = c4535k5.f55706h;
        if (j4 != -1) {
            this.f54619h = (int) Math.min(length, j4);
        }
        m45735c(c4535k5);
        long j5 = c4535k5.f55706h;
        return j5 != -1 ? j5 : this.f54619h;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        C4535k5 c4535k5 = this.f54616e;
        if (c4535k5 != null) {
            return c4535k5.f55699a;
        }
        return null;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        if (this.f54617f != null) {
            this.f54617f = null;
            m45738g();
        }
        this.f54616e = null;
    }
}
