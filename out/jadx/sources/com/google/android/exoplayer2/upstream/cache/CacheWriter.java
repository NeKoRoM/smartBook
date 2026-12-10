package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class CacheWriter {

    /* JADX INFO: renamed from: a */
    private final CacheDataSource f80286a;

    /* JADX INFO: renamed from: b */
    private final Cache f80287b;

    /* JADX INFO: renamed from: c */
    private final DataSpec f80288c;

    /* JADX INFO: renamed from: d */
    private final String f80289d;

    /* JADX INFO: renamed from: e */
    private final byte[] f80290e;

    /* JADX INFO: renamed from: f */
    private final ProgressListener f80291f;

    /* JADX INFO: renamed from: g */
    private long f80292g;

    /* JADX INFO: renamed from: h */
    private long f80293h;

    /* JADX INFO: renamed from: i */
    private long f80294i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f80295j;

    /* JADX INFO: loaded from: classes13.dex */
    public interface ProgressListener {
        /* JADX INFO: renamed from: a */
        void mo70590a(long j3, long j4, long j5);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, byte[] bArr, ProgressListener progressListener) {
        this.f80286a = cacheDataSource;
        this.f80287b = cacheDataSource.m73434i();
        this.f80288c = dataSpec;
        this.f80290e = bArr == null ? new byte[131072] : bArr;
        this.f80291f = progressListener;
        this.f80289d = cacheDataSource.m73435j().mo73452a(dataSpec);
        this.f80292g = dataSpec.f80041g;
    }

    /* JADX INFO: renamed from: c */
    private long m73456c() {
        long j3 = this.f80293h;
        if (j3 == -1) {
            return -1L;
        }
        return j3 - this.f80288c.f80041g;
    }

    /* JADX INFO: renamed from: d */
    private void m73457d(long j3) {
        this.f80294i += j3;
        ProgressListener progressListener = this.f80291f;
        if (progressListener != null) {
            progressListener.mo70590a(m73456c(), this.f80294i, j3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m73458e(long j3) {
        if (this.f80293h == j3) {
            return;
        }
        this.f80293h = j3;
        ProgressListener progressListener = this.f80291f;
        if (progressListener != null) {
            progressListener.mo70590a(m73456c(), this.f80294i, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    private long m73459f(long j3, long j4) throws IOException {
        long jMo70779b;
        boolean z2 = true;
        boolean z3 = j3 + j4 == this.f80293h || j4 == -1;
        if (j4 != -1) {
            try {
                jMo70779b = this.f80286a.mo70779b(this.f80288c.m73289a().m73301h(j3).m73300g(j4).m73294a());
            } catch (IOException unused) {
                DataSourceUtil.m73287a(this.f80286a);
                jMo70779b = -1;
                z2 = false;
            }
        } else {
            jMo70779b = -1;
            z2 = false;
        }
        if (!z2) {
            m73460g();
            try {
                jMo70779b = this.f80286a.mo70779b(this.f80288c.m73289a().m73301h(j3).m73300g(-1L).m73294a());
            } catch (IOException e3) {
                DataSourceUtil.m73287a(this.f80286a);
                throw e3;
            }
        }
        if (z3 && jMo70779b != -1) {
            try {
                m73458e(jMo70779b + j3);
            } catch (IOException e4) {
                DataSourceUtil.m73287a(this.f80286a);
                throw e4;
            }
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 != -1) {
            m73460g();
            CacheDataSource cacheDataSource = this.f80286a;
            byte[] bArr = this.f80290e;
            i3 = cacheDataSource.read(bArr, 0, bArr.length);
            if (i3 != -1) {
                m73457d(i3);
                i4 += i3;
            }
        }
        if (z3) {
            m73458e(j3 + ((long) i4));
        }
        this.f80286a.close();
        return i4;
    }

    /* JADX INFO: renamed from: g */
    private void m73460g() throws InterruptedIOException {
        if (this.f80295j) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m73461a() throws InterruptedIOException {
        m73460g();
        Cache cache = this.f80287b;
        String str = this.f80289d;
        DataSpec dataSpec = this.f80288c;
        this.f80294i = cache.mo73413c(str, dataSpec.f80041g, dataSpec.f80042h);
        DataSpec dataSpec2 = this.f80288c;
        long j3 = dataSpec2.f80042h;
        if (j3 != -1) {
            this.f80293h = dataSpec2.f80041g + j3;
        } else {
            long jM73558a = AbstractC10204c.m73558a(this.f80287b.getContentMetadata(this.f80289d));
            if (jM73558a == -1) {
                jM73558a = -1;
            }
            this.f80293h = jM73558a;
        }
        ProgressListener progressListener = this.f80291f;
        if (progressListener != null) {
            progressListener.mo70590a(m73456c(), this.f80294i, 0L);
        }
        while (true) {
            long j4 = this.f80293h;
            if (j4 != -1 && this.f80292g >= j4) {
                return;
            }
            m73460g();
            long j5 = this.f80293h;
            long cachedLength = this.f80287b.getCachedLength(this.f80289d, this.f80292g, j5 == -1 ? Long.MAX_VALUE : j5 - this.f80292g);
            if (cachedLength > 0) {
                this.f80292g += cachedLength;
            } else {
                long j6 = -cachedLength;
                if (j6 == Long.MAX_VALUE) {
                    j6 = -1;
                }
                long j7 = this.f80292g;
                this.f80292g = j7 + m73459f(j7, j6);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m73462b() {
        this.f80295j = true;
    }
}
