package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class FileDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: e */
    private RandomAccessFile f80121e;

    /* JADX INFO: renamed from: f */
    private Uri f80122f;

    /* JADX INFO: renamed from: g */
    private long f80123g;

    /* JADX INFO: renamed from: h */
    private boolean f80124h;

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static final class Api21 {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static boolean m73347b(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private TransferListener f80125a;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            TransferListener transferListener = this.f80125a;
            if (transferListener != null) {
                fileDataSource.mo70780d(transferListener);
            }
            return fileDataSource;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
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

    /* JADX INFO: renamed from: m */
    private static RandomAccessFile m73345m(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) Assertions.m73586e(uri.getPath()), "r");
        } catch (FileNotFoundException e3) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e3, (Util.f80617a < 21 || !Api21.m73347b(e3.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e3, 1004);
        } catch (SecurityException e4) {
            throw new FileDataSourceException(e4, 2006);
        } catch (RuntimeException e5) {
            throw new FileDataSourceException(e5, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.f80035a;
        this.f80122f = uri;
        m73215k(dataSpec);
        RandomAccessFile randomAccessFileM73345m = m73345m(uri);
        this.f80121e = randomAccessFileM73345m;
        try {
            randomAccessFileM73345m.seek(dataSpec.f80041g);
            long length = dataSpec.f80042h;
            if (length == -1) {
                length = this.f80121e.length() - dataSpec.f80041g;
            }
            this.f80123g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            this.f80124h = true;
            m73216l(dataSpec);
            return this.f80123g;
        } catch (IOException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80122f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f80121e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f80121e = null;
                if (this.f80124h) {
                    this.f80124h = false;
                    m73214j();
                }
            } catch (IOException e3) {
                throw new FileDataSourceException(e3, 2000);
            }
        } catch (Throwable th) {
            this.f80121e = null;
            if (this.f80124h) {
                this.f80124h = false;
                m73214j();
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80122f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws FileDataSourceException {
        if (i4 == 0) {
            return 0;
        }
        if (this.f80123g == 0) {
            return -1;
        }
        try {
            int i5 = ((RandomAccessFile) Util.m74036j(this.f80121e)).read(bArr, i3, (int) Math.min(this.f80123g, i4));
            if (i5 > 0) {
                this.f80123g -= (long) i5;
                m73213i(i5);
            }
            return i5;
        } catch (IOException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }
}
