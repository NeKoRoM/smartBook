package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class FileDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private RandomAccessFile f40136e;

    /* JADX INFO: renamed from: f */
    private Uri f40137f;

    /* JADX INFO: renamed from: g */
    private long f40138g;

    /* JADX INFO: renamed from: h */
    private boolean f40139h;

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api21 {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static boolean m33171b(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private TransferListener f40140a;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            TransferListener transferListener = this.f40140a;
            if (transferListener != null) {
                fileDataSource.mo33107c(transferListener);
            }
            return fileDataSource;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(String str, Throwable th, int i3) {
            super(str, th, i3);
        }

        public FileDataSourceException(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public FileDataSource() {
        super(false);
    }

    /* JADX INFO: renamed from: h */
    private static RandomAccessFile m33169h(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) Assertions.m32644e(uri.getPath()), "r");
        } catch (FileNotFoundException e3) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e3, (Util.f39943a < 21 || !Api21.m33171b(e3.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e3, 1004);
        } catch (SecurityException e4) {
            throw new FileDataSourceException(e4, 2006);
        } catch (RuntimeException e5) {
            throw new FileDataSourceException(e5, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.f40074a;
        this.f40137f = uri;
        m33115f(dataSpec);
        RandomAccessFile randomAccessFileM33169h = m33169h(uri);
        this.f40136e = randomAccessFileM33169h;
        try {
            randomAccessFileM33169h.seek(dataSpec.f40080g);
            long length = dataSpec.f40081h;
            if (length == -1) {
                length = this.f40136e.length() - dataSpec.f40080g;
            }
            this.f40138g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            this.f40139h = true;
            m33116g(dataSpec);
            return this.f40138g;
        } catch (IOException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40137f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f40136e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f40136e = null;
                if (this.f40139h) {
                    this.f40139h = false;
                    m33114e();
                }
            } catch (IOException e3) {
                throw new FileDataSourceException(e3, 2000);
            }
        } catch (Throwable th) {
            this.f40136e = null;
            if (this.f40139h) {
                this.f40139h = false;
                m33114e();
            }
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40137f;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws FileDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        if (this.f40138g == 0) {
            return -1;
        }
        try {
            int i5 = ((RandomAccessFile) Util.m32999i(this.f40136e)).read(bArr, i3, (int) Math.min(this.f40138g, i4));
            if (i5 > 0) {
                this.f40138g -= (long) i5;
                m33113d(i5);
            }
            return i5;
        } catch (IOException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }
}
