package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class ContentDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private final ContentResolver f40056e;

    /* JADX INFO: renamed from: f */
    private Uri f40057f;

    /* JADX INFO: renamed from: g */
    private AssetFileDescriptor f40058g;

    /* JADX INFO: renamed from: h */
    private FileInputStream f40059h;

    /* JADX INFO: renamed from: i */
    private long f40060i;

    /* JADX INFO: renamed from: j */
    private boolean f40061j;

    /* JADX INFO: loaded from: classes5.dex */
    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i3) {
            super(iOException, i3);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f40056e = context.getContentResolver();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = dataSpec.f40074a.normalizeScheme();
            this.f40057f = uriNormalizeScheme;
            m33115f(dataSpec);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f40056e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f40056e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f40058g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f40059h = fileInputStream;
            if (length != -1 && dataSpec.f40080g > length) {
                throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.f40080g + startOffset) - startOffset;
            if (jSkip != dataSpec.f40080g) {
                throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f40060i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f40060i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f40060i = j3;
                if (j3 < 0) {
                    throw new ContentDataSourceException(null, AdError.REMOTE_ADS_SERVICE_ERROR);
                }
            }
            long jMin = dataSpec.f40081h;
            if (jMin != -1) {
                long j4 = this.f40060i;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f40060i = jMin;
            }
            this.f40061j = true;
            m33116g(dataSpec);
            long j5 = dataSpec.f40081h;
            return j5 != -1 ? j5 : this.f40060i;
        } catch (ContentDataSourceException e3) {
            throw e3;
        } catch (IOException e4) {
            throw new ContentDataSourceException(e4, e4 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f40057f = null;
        try {
            FileInputStream fileInputStream = this.f40059h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f40059h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f40058g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f40058g = null;
                    if (this.f40061j) {
                        this.f40061j = false;
                        m33114e();
                    }
                } catch (IOException e3) {
                    throw new ContentDataSourceException(e3, 2000);
                }
            } catch (Throwable th) {
                this.f40058g = null;
                if (this.f40061j) {
                    this.f40061j = false;
                    m33114e();
                }
                throw th;
            }
        } catch (IOException e4) {
            throw new ContentDataSourceException(e4, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40057f;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws ContentDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f40060i;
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
        int i5 = ((FileInputStream) Util.m32999i(this.f40059h)).read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        long j4 = this.f40060i;
        if (j4 != -1) {
            this.f40060i = j4 - ((long) i5);
        }
        m33113d(i5);
        return i5;
    }
}
