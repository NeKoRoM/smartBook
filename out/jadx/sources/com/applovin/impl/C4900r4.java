package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.ads.AdError;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.applovin.impl.r4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C4900r4 extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private final ContentResolver f57668e;

    /* JADX INFO: renamed from: f */
    private Uri f57669f;

    /* JADX INFO: renamed from: g */
    private AssetFileDescriptor f57670g;

    /* JADX INFO: renamed from: h */
    private FileInputStream f57671h;

    /* JADX INFO: renamed from: i */
    private long f57672i;

    /* JADX INFO: renamed from: j */
    private boolean f57673j;

    /* JADX INFO: renamed from: com.applovin.impl.r4$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a {
        /* JADX INFO: renamed from: a */
        public static void m51104a(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", p40.m50635a().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r4$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b extends C4462i5 {
        public b(IOException iOException, int i3) {
            super(iOException, i3);
        }
    }

    public C4900r4(Context context) {
        super(false);
        this.f57668e = context.getContentResolver();
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws b {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f57672i;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new b(e3, 2000);
            }
        }
        int i5 = ((FileInputStream) AbstractC5288xp.m53932a((Object) this.f57671h)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f57672i;
        if (j4 != -1) {
            this.f57672i = j4 - ((long) i5);
        }
        m45736d(i5);
        return i5;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws b {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = c4535k5.f55699a;
            this.f57669f = uri;
            m45734b(c4535k5);
            if ("content".equals(c4535k5.f55699a.getScheme())) {
                Bundle bundle = new Bundle();
                if (AbstractC5288xp.f60487a >= 31) {
                    a.m51104a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = this.f57668e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f57668e.openAssetFileDescriptor(uri, "r");
            }
            this.f57670g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new b(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f57671h = fileInputStream;
            if (length != -1 && c4535k5.f55705g > length) {
                throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(c4535k5.f55705g + startOffset) - startOffset;
            if (jSkip != c4535k5.f55705g) {
                throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f57672i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f57672i = jPosition;
                    if (jPosition < 0) {
                        throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f57672i = j3;
                if (j3 < 0) {
                    throw new b(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = c4535k5.f55706h;
            if (jMin != -1) {
                long j4 = this.f57672i;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f57672i = jMin;
            }
            this.f57673j = true;
            m45735c(c4535k5);
            long j5 = c4535k5.f55706h;
            return j5 != -1 ? j5 : this.f57672i;
        } catch (b e3) {
            throw e3;
        } catch (IOException e4) {
            throw new b(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f57669f;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.applovin.impl.InterfaceC4425h5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f57669f = null;
        try {
            FileInputStream fileInputStream = this.f57671h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f57671h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f57670g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f57670g = null;
                    if (this.f57673j) {
                        this.f57673j = false;
                        m45738g();
                    }
                } catch (IOException e3) {
                    throw new b(e3, 2000);
                }
            } catch (Throwable th) {
                this.f57670g = null;
                if (this.f57673j) {
                    this.f57673j = false;
                    m45738g();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new b(e4, 2000);
        }
    }
}
