package com.applovin.impl;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.facebook.ads.AdError;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.applovin.impl.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4234c1 extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private final AssetManager f53509e;

    /* JADX INFO: renamed from: f */
    private Uri f53510f;

    /* JADX INFO: renamed from: g */
    private InputStream f53511g;

    /* JADX INFO: renamed from: h */
    private long f53512h;

    /* JADX INFO: renamed from: i */
    private boolean f53513i;

    /* JADX INFO: renamed from: com.applovin.impl.c1$a */
    public static final class a extends C4462i5 {
        public a(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public C4234c1(Context context) {
        super(false);
        this.f53509e = context.getAssets();
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws a {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f53512h;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new a(e3, 2000);
            }
        }
        int i5 = ((InputStream) AbstractC5288xp.m53932a((Object) this.f53511g)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f53512h;
        if (j4 != -1) {
            this.f53512h = j4 - ((long) i5);
        }
        m45736d(i5);
        return i5;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws a {
        try {
            Uri uri = c4535k5.f55699a;
            this.f53510f = uri;
            String strSubstring = (String) AbstractC4198b1.m46363a((Object) uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                strSubstring = strSubstring.substring(1);
            }
            m45734b(c4535k5);
            InputStream inputStreamOpen = this.f53509e.open(strSubstring, 1);
            this.f53511g = inputStreamOpen;
            if (inputStreamOpen.skip(c4535k5.f55705g) < c4535k5.f55705g) {
                throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long j3 = c4535k5.f55706h;
            if (j3 != -1) {
                this.f53512h = j3;
            } else {
                long jAvailable = this.f53511g.available();
                this.f53512h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f53512h = -1L;
                }
            }
            this.f53513i = true;
            m45735c(c4535k5);
            return this.f53512h;
        } catch (a e3) {
            throw e3;
        } catch (IOException e4) {
            throw new a(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f53510f;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        this.f53510f = null;
        try {
            try {
                InputStream inputStream = this.f53511g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f53511g = null;
                if (this.f53513i) {
                    this.f53513i = false;
                    m45738g();
                }
            } catch (IOException e3) {
                throw new a(e3, 2000);
            }
        } catch (Throwable th) {
            this.f53511g = null;
            if (this.f53513i) {
                this.f53513i = false;
                m45738g();
            }
            throw th;
        }
    }
}
