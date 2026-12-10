package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class AssetDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final AssetManager f79953e;

    /* JADX INFO: renamed from: f */
    private Uri f79954f;

    /* JADX INFO: renamed from: g */
    private InputStream f79955g;

    /* JADX INFO: renamed from: h */
    private long f79956h;

    /* JADX INFO: renamed from: i */
    private boolean f79957i;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f79953e = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f80035a;
            this.f79954f = uri;
            String strSubstring = (String) Assertions.m73586e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                strSubstring = strSubstring.substring(1);
            }
            m73215k(dataSpec);
            InputStream inputStreamOpen = this.f79953e.open(strSubstring, 1);
            this.f79955g = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f80041g) < dataSpec.f80041g) {
                throw new AssetDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long j3 = dataSpec.f80042h;
            if (j3 != -1) {
                this.f79956h = j3;
            } else {
                long jAvailable = this.f79955g.available();
                this.f79956h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f79956h = -1L;
                }
            }
            this.f79957i = true;
            m73216l(dataSpec);
            return this.f79956h;
        } catch (AssetDataSourceException e3) {
            throw e3;
        } catch (IOException e4) {
            throw new AssetDataSourceException(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f79954f = null;
        try {
            try {
                InputStream inputStream = this.f79955g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f79955g = null;
                if (this.f79957i) {
                    this.f79957i = false;
                    m73214j();
                }
            } catch (IOException e3) {
                throw new AssetDataSourceException(e3, 2000);
            }
        } catch (Throwable th) {
            this.f79955g = null;
            if (this.f79957i) {
                this.f79957i = false;
                m73214j();
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f79954f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws AssetDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f79956h;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new AssetDataSourceException(e3, 2000);
            }
        }
        int i5 = ((InputStream) Util.m74036j(this.f79955g)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f79956h;
        if (j4 != -1) {
            this.f79956h = j4 - ((long) i5);
        }
        m73213i(i5);
        return i5;
    }
}
