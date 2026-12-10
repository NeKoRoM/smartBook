package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ContentDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final ContentResolver f80017e;

    /* JADX INFO: renamed from: f */
    private Uri f80018f;

    /* JADX INFO: renamed from: g */
    private AssetFileDescriptor f80019g;

    /* JADX INFO: renamed from: h */
    private FileInputStream f80020h;

    /* JADX INFO: renamed from: i */
    private long f80021i;

    /* JADX INFO: renamed from: j */
    private boolean f80022j;

    /* JADX INFO: loaded from: classes.dex */
    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i3) {
            super(iOException, i3);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f80017e = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = dataSpec.f80035a.normalizeScheme();
            this.f80018f = uriNormalizeScheme;
            m73215k(dataSpec);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f80017e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f80017e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f80019g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f80020h = fileInputStream;
            if (length != -1 && dataSpec.f80041g > length) {
                throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f80041g + startOffset) - startOffset;
            if (jSkip != dataSpec.f80041g) {
                throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f80021i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f80021i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f80021i = j3;
                if (j3 < 0) {
                    throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = dataSpec.f80042h;
            if (jMin != -1) {
                long j4 = this.f80021i;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f80021i = jMin;
            }
            this.f80022j = true;
            m73216l(dataSpec);
            long j5 = dataSpec.f80042h;
            return j5 != -1 ? j5 : this.f80021i;
        } catch (ContentDataSourceException e3) {
            throw e3;
        } catch (IOException e4) {
            throw new ContentDataSourceException(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // com.google.android.exoplayer2.upstream.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f80018f = null;
        try {
            FileInputStream fileInputStream = this.f80020h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f80020h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f80019g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f80019g = null;
                    if (this.f80022j) {
                        this.f80022j = false;
                        m73214j();
                    }
                } catch (IOException e3) {
                    throw new ContentDataSourceException(e3, 2000);
                }
            } catch (Throwable th) {
                this.f80019g = null;
                if (this.f80022j) {
                    this.f80022j = false;
                    m73214j();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new ContentDataSourceException(e4, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80018f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws ContentDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f80021i;
        if (j3 == 0) {
            return -1;
        }
        if (j3 != -1) {
            try {
                i4 = (int) Math.min(j3, i4);
            } catch (IOException e3) {
                throw new ContentDataSourceException(e3, 2000);
            }
        }
        int i5 = ((FileInputStream) Util.m74036j(this.f80020h)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f80021i;
        if (j4 != -1) {
            this.f80021i = j4 - ((long) i5);
        }
        m73213i(i5);
        return i5;
    }
}
