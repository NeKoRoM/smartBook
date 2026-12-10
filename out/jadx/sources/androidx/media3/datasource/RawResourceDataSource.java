package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class RawResourceDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final Resources f40164e;

    /* JADX INFO: renamed from: f */
    private final String f40165f;

    /* JADX INFO: renamed from: g */
    private Uri f40166g;

    /* JADX INFO: renamed from: h */
    private AssetFileDescriptor f40167h;

    /* JADX INFO: renamed from: i */
    private InputStream f40168i;

    /* JADX INFO: renamed from: j */
    private long f40169j;

    /* JADX INFO: renamed from: k */
    private boolean f40170k;

    /* JADX INFO: loaded from: classes2.dex */
    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(String str, Throwable th, int i3) {
            super(str, th, i3);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f40164e = context.getResources();
        this.f40165f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i3) {
        return Uri.parse("rawresource:///" + i3);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws RawResourceDataSourceException {
        int identifier;
        String str;
        Uri uriNormalizeScheme = dataSpec.f40074a.normalizeScheme();
        this.f40166g = uriNormalizeScheme;
        if (TextUtils.equals(com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME, uriNormalizeScheme.getScheme()) || (TextUtils.equals("android.resource", uriNormalizeScheme.getScheme()) && uriNormalizeScheme.getPathSegments().size() == 1 && ((String) Assertions.m32644e(uriNormalizeScheme.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) Assertions.m32644e(uriNormalizeScheme.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only " + com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME + " and android.resource are supported.", null, 1004);
            }
            String strSubstring = (String) Assertions.m32644e(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uriNormalizeScheme.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + StringUtils.PROCESS_POSTFIX_DELIMITER;
            }
            sb.append(str);
            sb.append(strSubstring);
            identifier = this.f40164e.getIdentifier(sb.toString(), "raw", this.f40165f);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        m33115f(dataSpec);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f40164e.openRawResourceFd(identifier);
            this.f40167h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f40168i = fileInputStream;
            if (length != -1) {
                try {
                    if (dataSpec.f40080g > length) {
                        throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                } catch (RawResourceDataSourceException e3) {
                    throw e3;
                } catch (IOException e4) {
                    throw new RawResourceDataSourceException(null, e4, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f40080g + startOffset) - startOffset;
            if (jSkip != dataSpec.f40080g) {
                throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f40169j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f40169j = size;
                    if (size < 0) {
                        throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f40169j = j3;
                if (j3 < 0) {
                    throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = dataSpec.f40081h;
            if (jMin != -1) {
                long j4 = this.f40169j;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f40169j = jMin;
            }
            this.f40170k = true;
            m33116g(dataSpec);
            long j5 = dataSpec.f40081h;
            return j5 != -1 ? j5 : this.f40169j;
        } catch (Resources.NotFoundException e5) {
            throw new RawResourceDataSourceException(null, e5, 2005);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f40166g = null;
        try {
            InputStream inputStream = this.f40168i;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f40168i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f40167h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f40167h = null;
                    if (this.f40170k) {
                        this.f40170k = false;
                        m33114e();
                    }
                } catch (IOException e3) {
                    throw new RawResourceDataSourceException(null, e3, 2000);
                }
            } catch (Throwable th) {
                this.f40167h = null;
                if (this.f40170k) {
                    this.f40170k = false;
                    m33114e();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new RawResourceDataSourceException(null, e4, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40166g;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws RawResourceDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f40169j;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new RawResourceDataSourceException(null, e3, 2000);
            }
        }
        int i5 = ((InputStream) Util.m32999i(this.f40168i)).read(bArr, i3, i4);
        if (i5 == -1) {
            if (this.f40169j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j4 = this.f40169j;
        if (j4 != -1) {
            this.f40169j = j4 - ((long) i5);
        }
        m33113d(i5);
        return i5;
    }
}
