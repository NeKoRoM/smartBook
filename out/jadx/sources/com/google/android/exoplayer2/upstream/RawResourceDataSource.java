package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class RawResourceDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final Resources f80185e;

    /* JADX INFO: renamed from: f */
    private final String f80186f;

    /* JADX INFO: renamed from: g */
    private Uri f80187g;

    /* JADX INFO: renamed from: h */
    private AssetFileDescriptor f80188h;

    /* JADX INFO: renamed from: i */
    private InputStream f80189i;

    /* JADX INFO: renamed from: j */
    private long f80190j;

    /* JADX INFO: renamed from: k */
    private boolean f80191k;

    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(String str, Throwable th, int i3) {
            super(str, th, i3);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f80185e = context.getResources();
        this.f80186f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i3) {
        return Uri.parse("rawresource:///" + i3);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws RawResourceDataSourceException {
        int identifier;
        String str;
        Uri uriNormalizeScheme = dataSpec.f80035a.normalizeScheme();
        this.f80187g = uriNormalizeScheme;
        if (TextUtils.equals(com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME, uriNormalizeScheme.getScheme()) || (TextUtils.equals("android.resource", uriNormalizeScheme.getScheme()) && uriNormalizeScheme.getPathSegments().size() == 1 && ((String) Assertions.m73586e(uriNormalizeScheme.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) Assertions.m73586e(uriNormalizeScheme.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only " + com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME + " and android.resource are supported.", null, 1004);
            }
            String strSubstring = (String) Assertions.m73586e(uriNormalizeScheme.getPath());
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
            identifier = this.f80185e.getIdentifier(sb.toString(), "raw", this.f80186f);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        m73215k(dataSpec);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f80185e.openRawResourceFd(identifier);
            this.f80188h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f80189i = fileInputStream;
            if (length != -1) {
                try {
                    if (dataSpec.f80041g > length) {
                        throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                } catch (RawResourceDataSourceException e3) {
                    throw e3;
                } catch (IOException e4) {
                    throw new RawResourceDataSourceException(null, e4, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f80041g + startOffset) - startOffset;
            if (jSkip != dataSpec.f80041g) {
                throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f80190j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f80190j = size;
                    if (size < 0) {
                        throw new RawResourceDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f80190j = j3;
                if (j3 < 0) {
                    throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = dataSpec.f80042h;
            if (jMin != -1) {
                long j4 = this.f80190j;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f80190j = jMin;
            }
            this.f80191k = true;
            m73216l(dataSpec);
            long j5 = dataSpec.f80042h;
            return j5 != -1 ? j5 : this.f80190j;
        } catch (Resources.NotFoundException e5) {
            throw new RawResourceDataSourceException(null, e5, 2005);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.google.android.exoplayer2.upstream.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f80187g = null;
        try {
            InputStream inputStream = this.f80189i;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f80189i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f80188h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f80188h = null;
                    if (this.f80191k) {
                        this.f80191k = false;
                        m73214j();
                    }
                } catch (IOException e3) {
                    throw new RawResourceDataSourceException(null, e3, 2000);
                }
            } catch (Throwable th) {
                this.f80188h = null;
                if (this.f80191k) {
                    this.f80191k = false;
                    m73214j();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new RawResourceDataSourceException(null, e4, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80187g;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws RawResourceDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f80190j;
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
        int i5 = ((InputStream) Util.m74036j(this.f80189i)).read(bArr, i3, i4);
        if (i5 == -1) {
            if (this.f80190j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j4 = this.f80190j;
        if (j4 != -1) {
            this.f80190j = j4 - ((long) i5);
        }
        m73213i(i5);
        return i5;
    }
}
