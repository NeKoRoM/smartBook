package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class CacheWriter {

    /* JADX INFO: renamed from: a */
    private final CacheDataSource f40249a;

    /* JADX INFO: renamed from: b */
    private final Cache f40250b;

    /* JADX INFO: renamed from: c */
    private final DataSpec f40251c;

    /* JADX INFO: renamed from: d */
    private final String f40252d;

    /* JADX INFO: renamed from: e */
    private final byte[] f40253e;

    /* JADX INFO: renamed from: f */
    private final ProgressListener f40254f;

    /* JADX INFO: renamed from: g */
    private long f40255g;

    /* JADX INFO: renamed from: h */
    private long f40256h;

    /* JADX INFO: renamed from: i */
    private long f40257i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f40258j;

    public interface ProgressListener {
        /* JADX INFO: renamed from: a */
        void mo33251a(long j3, long j4, long j5);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, byte[] bArr, ProgressListener progressListener) {
        this.f40249a = cacheDataSource;
        this.f40250b = cacheDataSource.m33222e();
        this.f40251c = dataSpec;
        this.f40253e = bArr == null ? new byte[131072] : bArr;
        this.f40254f = progressListener;
        this.f40252d = cacheDataSource.m33223f().mo33240a(dataSpec);
        this.f40255g = dataSpec.f40080g;
    }

    /* JADX INFO: renamed from: c */
    private long m33244c() {
        long j3 = this.f40256h;
        if (j3 == -1) {
            return -1L;
        }
        return j3 - this.f40251c.f40080g;
    }

    /* JADX INFO: renamed from: d */
    private void m33245d(long j3) {
        this.f40257i += j3;
        ProgressListener progressListener = this.f40254f;
        if (progressListener != null) {
            progressListener.mo33251a(m33244c(), this.f40257i, j3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m33246e(long j3) {
        if (this.f40256h == j3) {
            return;
        }
        this.f40256h = j3;
        ProgressListener progressListener = this.f40254f;
        if (progressListener != null) {
            progressListener.mo33251a(m33244c(), this.f40257i, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    private long m33247f(long j3, long j4) throws IOException {
        long jMo33106b;
        boolean z2 = true;
        boolean z3 = j3 + j4 == this.f40256h || j4 == -1;
        if (j4 != -1) {
            try {
                jMo33106b = this.f40249a.mo33106b(this.f40251c.m33124a().m33137h(j3).m33136g(j4).m33130a());
            } catch (IOException unused) {
                DataSourceUtil.m33122a(this.f40249a);
                jMo33106b = -1;
                z2 = false;
            }
        } else {
            jMo33106b = -1;
            z2 = false;
        }
        if (!z2) {
            m33248g();
            try {
                jMo33106b = this.f40249a.mo33106b(this.f40251c.m33124a().m33137h(j3).m33136g(-1L).m33130a());
            } catch (IOException e3) {
                DataSourceUtil.m33122a(this.f40249a);
                throw e3;
            }
        }
        if (z3 && jMo33106b != -1) {
            try {
                m33246e(jMo33106b + j3);
            } catch (IOException e4) {
                DataSourceUtil.m33122a(this.f40249a);
                throw e4;
            }
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 != -1) {
            m33248g();
            CacheDataSource cacheDataSource = this.f40249a;
            byte[] bArr = this.f40253e;
            i3 = cacheDataSource.read(bArr, 0, bArr.length);
            if (i3 != -1) {
                m33245d(i3);
                i4 += i3;
            }
        }
        if (z3) {
            m33246e(j3 + ((long) i4));
        }
        this.f40249a.close();
        return i4;
    }

    /* JADX INFO: renamed from: g */
    private void m33248g() throws InterruptedIOException {
        if (this.f40258j) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33249a() throws InterruptedIOException {
        m33248g();
        Cache cache = this.f40250b;
        String str = this.f40252d;
        DataSpec dataSpec = this.f40251c;
        this.f40257i = cache.mo33198c(str, dataSpec.f40080g, dataSpec.f40081h);
        DataSpec dataSpec2 = this.f40251c;
        long j3 = dataSpec2.f40081h;
        if (j3 != -1) {
            this.f40256h = dataSpec2.f40080g + j3;
        } else {
            long jM33347a = AbstractC2563c.m33347a(this.f40250b.getContentMetadata(this.f40252d));
            if (jM33347a == -1) {
                jM33347a = -1;
            }
            this.f40256h = jM33347a;
        }
        ProgressListener progressListener = this.f40254f;
        if (progressListener != null) {
            progressListener.mo33251a(m33244c(), this.f40257i, 0L);
        }
        while (true) {
            long j4 = this.f40256h;
            if (j4 != -1 && this.f40255g >= j4) {
                return;
            }
            m33248g();
            long j5 = this.f40256h;
            long cachedLength = this.f40250b.getCachedLength(this.f40252d, this.f40255g, j5 == -1 ? Long.MAX_VALUE : j5 - this.f40255g);
            if (cachedLength > 0) {
                this.f40255g += cachedLength;
            } else {
                long j6 = -cachedLength;
                if (j6 == Long.MAX_VALUE) {
                    j6 = -1;
                }
                long j7 = this.f40255g;
                this.f40255g = j7 + m33247f(j7, j6);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33250b() {
        this.f40258j = true;
    }
}
