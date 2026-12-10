package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ve */
/* JADX INFO: loaded from: classes2.dex */
public final class C22625ve extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final AssetManager f159858e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Uri f159859f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InputStream f159860g;

    /* JADX INFO: renamed from: h */
    private long f159861h;

    /* JADX INFO: renamed from: i */
    private boolean f159862i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ve$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends C21626ft {
        public a(@Nullable IOException iOException, int i3) {
            super(iOException, i3);
        }
    }

    public C22625ve(Context context) {
        super(false);
        this.f159858e = context.getAssets();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws a {
        try {
            Uri uri = c21884jt.f154280a;
            this.f159859f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                path = path.substring(1);
            }
            m137023b(c21884jt);
            InputStream inputStreamOpen = this.f159858e.open(path, 1);
            this.f159860g = inputStreamOpen;
            if (inputStreamOpen.skip(c21884jt.f154285f) < c21884jt.f154285f) {
                throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long j3 = c21884jt.f154286g;
            if (j3 != -1) {
                this.f159861h = j3;
            } else {
                long jAvailable = this.f159860g.available();
                this.f159861h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f159861h = -1L;
                }
            }
            this.f159862i = true;
            m137025c(c21884jt);
            return this.f159861h;
        } catch (a e3) {
            throw e3;
        } catch (IOException e4) {
            throw new a(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws a {
        this.f159859f = null;
        try {
            try {
                InputStream inputStream = this.f159860g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f159860g = null;
                if (this.f159862i) {
                    this.f159862i = false;
                    m137026e();
                }
            } catch (IOException e3) {
                throw new a(e3, 2000);
            }
        } catch (Throwable th) {
            this.f159860g = null;
            if (this.f159862i) {
                this.f159862i = false;
                m137026e();
            }
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f159859f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws a {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f159861h;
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
        InputStream inputStream = this.f159860g;
        int i5 = u12.f159069a;
        int i6 = inputStream.read(bArr, i3, i4);
        if (i6 == -1) {
            return -1;
        }
        long j4 = this.f159861h;
        if (j4 != -1) {
            this.f159861h = j4 - ((long) i6);
        }
        m137024c(i6);
        return i6;
    }
}
