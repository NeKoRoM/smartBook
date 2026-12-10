package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class hh1 extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final Resources f153207e;

    /* JADX INFO: renamed from: f */
    private final String f153208f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private Uri f153209g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private AssetFileDescriptor f153210h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private FileInputStream f153211i;

    /* JADX INFO: renamed from: j */
    private long f153212j;

    /* JADX INFO: renamed from: k */
    private boolean f153213k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hh1$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class C21735a extends C21626ft {
        public C21735a(int i3, @Nullable String str, @Nullable Exception exc) {
            super(i3, str, exc);
        }
    }

    public hh1(Context context) {
        super(false);
        this.f153207e = context.getResources();
        this.f153208f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i3) {
        return Uri.parse("rawresource:///" + i3);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws C21735a {
        int identifier;
        String str;
        Uri uri = c21884jt.f154280a;
        this.f153209g = uri;
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme())) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                lastPathSegment.getClass();
                identifier = Integer.parseInt(lastPathSegment);
            } catch (NumberFormatException unused) {
                throw new C21735a(1004, "Resource identifier must be an integer.", null);
            }
        } else {
            if (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1) {
                String lastPathSegment2 = uri.getLastPathSegment();
                lastPathSegment2.getClass();
                if (lastPathSegment2.matches("\\d+")) {
                    String lastPathSegment3 = uri.getLastPathSegment();
                    lastPathSegment3.getClass();
                    identifier = Integer.parseInt(lastPathSegment3);
                }
            }
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new C21735a(1004, "URI must either use scheme rawresource or android.resource", null);
            }
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                path = path.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + StringUtils.PROCESS_POSTFIX_DELIMITER;
            }
            sb.append(str);
            sb.append(path);
            identifier = this.f153207e.getIdentifier(sb.toString(), "raw", this.f153208f);
            if (identifier == 0) {
                throw new C21735a(2005, "Resource not found.", null);
            }
        }
        m137023b(c21884jt);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f153207e.openRawResourceFd(identifier);
            this.f153210h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new C21735a(2000, "Resource is compressed: " + uri, null);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f153211i = fileInputStream;
            if (length != -1) {
                try {
                    if (c21884jt.f154285f > length) {
                        throw new C21735a(AdError.REMOTE_ADS_SERVICE_ERROR, null, null);
                    }
                } catch (C21735a e3) {
                    throw e3;
                } catch (IOException e4) {
                    throw new C21735a(2000, null, e4);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(c21884jt.f154285f + startOffset) - startOffset;
            if (jSkip != c21884jt.f154285f) {
                throw new C21735a(AdError.REMOTE_ADS_SERVICE_ERROR, null, null);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f153212j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f153212j = size;
                    if (size < 0) {
                        throw new C21735a(AdError.REMOTE_ADS_SERVICE_ERROR, null, null);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f153212j = j3;
                if (j3 < 0) {
                    throw new C21626ft(AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = c21884jt.f154286g;
            if (jMin != -1) {
                long j4 = this.f153212j;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f153212j = jMin;
            }
            this.f153213k = true;
            m137025c(c21884jt);
            long j5 = c21884jt.f154286g;
            return j5 != -1 ? j5 : this.f153212j;
        } catch (Resources.NotFoundException e5) {
            throw new C21735a(2005, null, e5);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws C21735a {
        this.f153209g = null;
        try {
            FileInputStream fileInputStream = this.f153211i;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f153211i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f153210h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f153210h = null;
                    if (this.f153213k) {
                        this.f153213k = false;
                        m137026e();
                    }
                } catch (IOException e3) {
                    throw new C21735a(2000, null, e3);
                }
            } catch (Throwable th) {
                this.f153210h = null;
                if (this.f153213k) {
                    this.f153213k = false;
                    m137026e();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new C21735a(2000, null, e4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f153209g;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws C21735a {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f153212j;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new C21735a(2000, null, e3);
            }
        }
        FileInputStream fileInputStream = this.f153211i;
        int i5 = u12.f159069a;
        int i6 = fileInputStream.read(bArr, i3, i4);
        if (i6 == -1) {
            if (this.f153212j == -1) {
                return -1;
            }
            throw new C21735a(2000, "End of stream reached having not read sufficient data.", new EOFException());
        }
        long j4 = this.f153212j;
        if (j4 != -1) {
            this.f153212j = j4 - ((long) i6);
        }
        m137024c(i6);
        return i6;
    }
}
