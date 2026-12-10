package com.yandex.mobile.ads.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rp */
/* JADX INFO: loaded from: classes13.dex */
public final class C22392rp extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    private final ContentResolver f157867e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Uri f157868f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private AssetFileDescriptor f157869g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private FileInputStream f157870h;

    /* JADX INFO: renamed from: i */
    private long f157871i;

    /* JADX INFO: renamed from: j */
    private boolean f157872j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rp$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static class a extends C21626ft {
        public a(@Nullable IOException iOException, int i3) {
            super(iOException, i3);
        }
    }

    public C22392rp(Context context) {
        super(false);
        this.f157867e = context.getContentResolver();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws a {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = c21884jt.f154280a;
            this.f157868f = uri;
            m137023b(c21884jt);
            if ("content".equals(c21884jt.f154280a.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f157867e.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f157867e.openAssetFileDescriptor(uri, "r");
            }
            this.f157869g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new a(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f157870h = fileInputStream;
            if (length != -1 && c21884jt.f154285f > length) {
                throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(c21884jt.f154285f + startOffset) - startOffset;
            if (jSkip != c21884jt.f154285f) {
                throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f157871i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f157871i = jPosition;
                    if (jPosition < 0) {
                        throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f157871i = j3;
                if (j3 < 0) {
                    throw new a(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = c21884jt.f154286g;
            if (jMin != -1) {
                long j4 = this.f157871i;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f157871i = jMin;
            }
            this.f157872j = true;
            m137025c(c21884jt);
            long j5 = c21884jt.f154286g;
            return j5 != -1 ? j5 : this.f157871i;
        } catch (a e3) {
            throw e3;
        } catch (IOException e4) {
            throw new a(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws a {
        this.f157868f = null;
        try {
            FileInputStream fileInputStream = this.f157870h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f157870h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f157869g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f157869g = null;
                    if (this.f157872j) {
                        this.f157872j = false;
                        m137026e();
                    }
                } catch (IOException e3) {
                    throw new a(e3, 2000);
                }
            } catch (Throwable th) {
                this.f157869g = null;
                if (this.f157872j) {
                    this.f157872j = false;
                    m137026e();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new a(e4, 2000);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f157868f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws a {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f157871i;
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
        FileInputStream fileInputStream = this.f157870h;
        int i5 = u12.f159069a;
        int i6 = fileInputStream.read(bArr, i3, i4);
        if (i6 == -1) {
            return -1;
        }
        long j4 = this.f157871i;
        if (j4 != -1) {
            this.f157871i = j4 - ((long) i6);
        }
        m137024c(i6);
        return i6;
    }
}
