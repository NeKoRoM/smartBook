package com.applovin.impl;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.applovin.impl.li */
/* JADX INFO: loaded from: classes10.dex */
public final class C4585li extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private final Resources f56106e;

    /* JADX INFO: renamed from: f */
    private final String f56107f;

    /* JADX INFO: renamed from: g */
    private Uri f56108g;

    /* JADX INFO: renamed from: h */
    private AssetFileDescriptor f56109h;

    /* JADX INFO: renamed from: i */
    private InputStream f56110i;

    /* JADX INFO: renamed from: j */
    private long f56111j;

    /* JADX INFO: renamed from: k */
    private boolean f56112k;

    /* JADX INFO: renamed from: com.applovin.impl.li$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a extends C4462i5 {
        public a(String str, Throwable th, int i3) {
            super(str, th, i3);
        }
    }

    public C4585li(Context context) {
        super(false);
        this.f56106e = context.getResources();
        this.f56107f = context.getPackageName();
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws a {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f56111j;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new a(null, e3, 2000);
            }
        }
        int i5 = ((InputStream) AbstractC5288xp.m53932a((Object) this.f56110i)).read(bArr, i3, i4);
        if (i5 == -1) {
            if (this.f56111j == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j4 = this.f56111j;
        if (j4 != -1) {
            this.f56111j = j4 - ((long) i5);
        }
        m45736d(i5);
        return i5;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws a {
        int identifier;
        String str;
        Uri uri = c4535k5.f55699a;
        this.f56108g = uri;
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) AbstractC4198b1.m46363a((Object) uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) AbstractC4198b1.m46363a((Object) uri.getPath());
            if (strSubstring.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + StringUtils.PROCESS_POSTFIX_DELIMITER;
            }
            sb.append(str);
            sb.append(strSubstring);
            identifier = this.f56106e.getIdentifier(sb.toString(), "raw", this.f56107f);
            if (identifier == 0) {
                throw new a("Resource not found.", null, 2005);
            }
        }
        m45734b(c4535k5);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f56106e.openRawResourceFd(identifier);
            this.f56109h = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new a("Resource is compressed: " + uri, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f56110i = fileInputStream;
            if (length != -1) {
                try {
                    if (c4535k5.f55705g > length) {
                        throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                } catch (a e3) {
                    throw e3;
                } catch (IOException e4) {
                    throw new a(null, e4, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(c4535k5.f55705g + startOffset) - startOffset;
            if (jSkip != c4535k5.f55705g) {
                throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f56111j = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f56111j = size;
                    if (size < 0) {
                        throw new a(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f56111j = j3;
                if (j3 < 0) {
                    throw new C4462i5(AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = c4535k5.f55706h;
            if (jMin != -1) {
                long j4 = this.f56111j;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f56111j = jMin;
            }
            this.f56112k = true;
            m45735c(c4535k5);
            long j5 = c4535k5.f55706h;
            return j5 != -1 ? j5 : this.f56111j;
        } catch (Resources.NotFoundException e5) {
            throw new a(null, e5, 2005);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f56108g;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.applovin.impl.InterfaceC4425h5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f56108g = null;
        try {
            InputStream inputStream = this.f56110i;
            if (inputStream != null) {
                inputStream.close();
            }
            this.f56110i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f56109h;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f56109h = null;
                    if (this.f56112k) {
                        this.f56112k = false;
                        m45738g();
                    }
                } catch (IOException e3) {
                    throw new a(null, e3, 2000);
                }
            } catch (Throwable th) {
                this.f56109h = null;
                if (this.f56112k) {
                    this.f56112k = false;
                    m45738g();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new a(null, e4, 2000);
        }
    }
}
