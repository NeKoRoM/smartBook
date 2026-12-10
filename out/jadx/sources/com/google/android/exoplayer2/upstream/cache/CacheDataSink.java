package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class CacheDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private final Cache f80230a;

    /* JADX INFO: renamed from: b */
    private final long f80231b;

    /* JADX INFO: renamed from: c */
    private final int f80232c;

    /* JADX INFO: renamed from: d */
    private DataSpec f80233d;

    /* JADX INFO: renamed from: e */
    private long f80234e;

    /* JADX INFO: renamed from: f */
    private File f80235f;

    /* JADX INFO: renamed from: g */
    private OutputStream f80236g;

    /* JADX INFO: renamed from: h */
    private long f80237h;

    /* JADX INFO: renamed from: i */
    private long f80238i;

    /* JADX INFO: renamed from: j */
    private ReusableBufferedOutputStream f80239j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Factory implements DataSink.Factory {

        /* JADX INFO: renamed from: a */
        private Cache f80240a;

        /* JADX INFO: renamed from: b */
        private long f80241b = ServiceProvider.HTTP_CACHE_DISK_SIZE;

        /* JADX INFO: renamed from: c */
        private int f80242c = com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink.DEFAULT_BUFFER_SIZE;

        /* JADX INFO: renamed from: a */
        public Factory m73421a(Cache cache) {
            this.f80240a = cache;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.DataSink.Factory
        public DataSink createDataSink() {
            return new CacheDataSink((Cache) Assertions.m73586e(this.f80240a), this.f80241b, this.f80242c);
        }
    }

    public CacheDataSink(Cache cache, long j3, int i3) {
        Assertions.m73589h(j3 > 0 || j3 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j3 != -1 && j3 < 2097152) {
            Log.m73742i("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f80230a = (Cache) Assertions.m73586e(cache);
        this.f80231b = j3 == -1 ? Long.MAX_VALUE : j3;
        this.f80232c = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m73419a() {
        OutputStream outputStream = this.f80236g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            Util.m74044n(this.f80236g);
            this.f80236g = null;
            File file = (File) Util.m74036j(this.f80235f);
            this.f80235f = null;
            this.f80230a.mo73415e(file, this.f80237h);
        } catch (Throwable th) {
            Util.m74044n(this.f80236g);
            this.f80236g = null;
            File file2 = (File) Util.m74036j(this.f80235f);
            this.f80235f = null;
            file2.delete();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m73420c(DataSpec dataSpec) {
        long j3 = dataSpec.f80042h;
        this.f80235f = this.f80230a.startFile((String) Util.m74036j(dataSpec.f80043i), dataSpec.f80041g + this.f80238i, j3 != -1 ? Math.min(j3 - this.f80238i, this.f80234e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f80235f);
        if (this.f80232c > 0) {
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.f80239j;
            if (reusableBufferedOutputStream == null) {
                this.f80239j = new ReusableBufferedOutputStream(fileOutputStream, this.f80232c);
            } else {
                reusableBufferedOutputStream.m73531a(fileOutputStream);
            }
            this.f80236g = this.f80239j;
        } else {
            this.f80236g = fileOutputStream;
        }
        this.f80237h = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* JADX INFO: renamed from: b */
    public void mo73217b(DataSpec dataSpec) throws CacheDataSinkException {
        Assertions.m73586e(dataSpec.f80043i);
        if (dataSpec.f80042h == -1 && dataSpec.m73291d(2)) {
            this.f80233d = null;
            return;
        }
        this.f80233d = dataSpec;
        this.f80234e = dataSpec.m73291d(4) ? this.f80231b : Long.MAX_VALUE;
        this.f80238i = 0L;
        try {
            m73420c(dataSpec);
        } catch (IOException e3) {
            throw new CacheDataSinkException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws CacheDataSinkException {
        if (this.f80233d == null) {
            return;
        }
        try {
            m73419a();
        } catch (IOException e3) {
            throw new CacheDataSinkException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i3, int i4) throws CacheDataSinkException {
        DataSpec dataSpec = this.f80233d;
        if (dataSpec == null) {
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            try {
                if (this.f80237h == this.f80234e) {
                    m73419a();
                    m73420c(dataSpec);
                }
                int iMin = (int) Math.min(i4 - i5, this.f80234e - this.f80237h);
                ((OutputStream) Util.m74036j(this.f80236g)).write(bArr, i3 + i5, iMin);
                i5 += iMin;
                long j3 = iMin;
                this.f80237h += j3;
                this.f80238i += j3;
            } catch (IOException e3) {
                throw new CacheDataSinkException(e3);
            }
        }
    }
}
