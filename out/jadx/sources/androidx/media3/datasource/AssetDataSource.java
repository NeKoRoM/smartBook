package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class AssetDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final AssetManager f40041e;

    /* JADX INFO: renamed from: f */
    private Uri f40042f;

    /* JADX INFO: renamed from: g */
    private InputStream f40043g;

    /* JADX INFO: renamed from: h */
    private long f40044h;

    /* JADX INFO: renamed from: i */
    private boolean f40045i;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f40041e = context.getAssets();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f40074a;
            this.f40042f = uri;
            String strSubstring = (String) Assertions.m32644e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                strSubstring = strSubstring.substring(1);
            }
            m33115f(dataSpec);
            InputStream inputStreamOpen = this.f40041e.open(strSubstring, 1);
            this.f40043g = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f40080g) < dataSpec.f40080g) {
                throw new AssetDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long j3 = dataSpec.f40081h;
            if (j3 != -1) {
                this.f40044h = j3;
            } else {
                long jAvailable = this.f40043g.available();
                this.f40044h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f40044h = -1L;
                }
            }
            this.f40045i = true;
            m33116g(dataSpec);
            return this.f40044h;
        } catch (AssetDataSourceException e3) {
            throw e3;
        } catch (IOException e4) {
            throw new AssetDataSourceException(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40042f = null;
        try {
            try {
                InputStream inputStream = this.f40043g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f40043g = null;
                if (this.f40045i) {
                    this.f40045i = false;
                    m33114e();
                }
            } catch (IOException e3) {
                throw new AssetDataSourceException(e3, 2000);
            }
        } catch (Throwable th) {
            this.f40043g = null;
            if (this.f40045i) {
                this.f40045i = false;
                m33114e();
            }
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40042f;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws AssetDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f40044h;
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
        int i5 = ((InputStream) Util.m32999i(this.f40043g)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f40044h;
        if (j4 != -1) {
            this.f40044h = j4 - ((long) i5);
        }
        m33113d(i5);
        return i5;
    }
}
