package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSpec;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class CacheDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private final Cache f40193a;

    /* JADX INFO: renamed from: b */
    private final long f40194b;

    /* JADX INFO: renamed from: c */
    private final int f40195c;

    /* JADX INFO: renamed from: d */
    private DataSpec f40196d;

    /* JADX INFO: renamed from: e */
    private long f40197e;

    /* JADX INFO: renamed from: f */
    private File f40198f;

    /* JADX INFO: renamed from: g */
    private OutputStream f40199g;

    /* JADX INFO: renamed from: h */
    private long f40200h;

    /* JADX INFO: renamed from: i */
    private long f40201i;

    /* JADX INFO: renamed from: j */
    private ReusableBufferedOutputStream f40202j;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Factory implements DataSink.Factory {

        /* JADX INFO: renamed from: a */
        private Cache f40203a;

        /* JADX INFO: renamed from: b */
        private long f40204b = ServiceProvider.HTTP_CACHE_DISK_SIZE;

        /* JADX INFO: renamed from: c */
        private int f40205c = com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink.DEFAULT_BUFFER_SIZE;

        /* JADX INFO: renamed from: a */
        public Factory m33209a(Cache cache) {
            this.f40203a = cache;
            return this;
        }

        @Override // androidx.media3.datasource.DataSink.Factory
        public DataSink createDataSink() {
            return new CacheDataSink((Cache) Assertions.m32644e(this.f40203a), this.f40204b, this.f40205c);
        }
    }

    public CacheDataSink(Cache cache, long j3, int i3) {
        Assertions.m32647h(j3 > 0 || j3 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j3 != -1 && j3 < 2097152) {
            Log.m32767i("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f40193a = (Cache) Assertions.m32644e(cache);
        this.f40194b = j3 == -1 ? Long.MAX_VALUE : j3;
        this.f40195c = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m33207a() {
        OutputStream outputStream = this.f40199g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.m33011m(this.f40199g);
            this.f40199g = null;
            File file = (File) Util.m32999i(this.f40198f);
            this.f40198f = null;
            this.f40193a.mo33200e(file, this.f40200h);
        } catch (Throwable th) {
            Util.m33011m(this.f40199g);
            this.f40199g = null;
            File file2 = (File) Util.m32999i(this.f40198f);
            this.f40198f = null;
            file2.delete();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m33208c(DataSpec dataSpec) {
        long j3 = dataSpec.f40081h;
        this.f40198f = this.f40193a.startFile((String) Util.m32999i(dataSpec.f40082i), dataSpec.f40080g + this.f40201i, j3 != -1 ? Math.min(j3 - this.f40201i, this.f40197e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f40198f);
        if (this.f40195c > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.f40202j;
            if (reusableBufferedOutputStream == null) {
                this.f40202j = new ReusableBufferedOutputStream(fileOutputStream, this.f40195c);
            } else {
                reusableBufferedOutputStream.m33320a(fileOutputStream);
            }
            this.f40199g = this.f40202j;
        } else {
            this.f40199g = fileOutputStream;
        }
        this.f40200h = 0L;
    }

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: b */
    public void mo33105b(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.m32644e(dataSpec.f40082i);
        if (dataSpec.f40081h == -1 && dataSpec.m33126d(2)) {
            this.f40196d = null;
            return;
        }
        this.f40196d = dataSpec;
        this.f40197e = dataSpec.m33126d(4) ? this.f40194b : Long.MAX_VALUE;
        this.f40201i = 0L;
        try {
            m33208c(dataSpec);
        } catch (IOException e3) {
            throw new CacheDataSinkException(e3);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public void close() throws CacheDataSinkException {
        if (this.f40196d == null) {
            return;
        }
        try {
            m33207a();
        } catch (IOException e3) {
            throw new CacheDataSinkException(e3);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i3, int i4) throws CacheDataSinkException {
        DataSpec dataSpec = this.f40196d;
        if (dataSpec == null) {
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            try {
                if (this.f40200h == this.f40197e) {
                    m33207a();
                    m33208c(dataSpec);
                }
                int iMin = (int) Math.min(i4 - i5, this.f40197e - this.f40200h);
                ((OutputStream) Util.m32999i(this.f40199g)).write(bArr, i3 + i5, iMin);
                i5 += iMin;
                long j3 = iMin;
                this.f40200h += j3;
                this.f40201i += j3;
            } catch (IOException e3) {
                throw new CacheDataSinkException(e3);
            }
        }
    }
}
