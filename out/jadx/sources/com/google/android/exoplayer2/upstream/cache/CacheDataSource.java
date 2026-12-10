package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.PlaceholderDataSource;
import com.google.android.exoplayer2.upstream.PriorityDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class CacheDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final Cache f80243a;

    /* JADX INFO: renamed from: b */
    private final DataSource f80244b;

    /* JADX INFO: renamed from: c */
    private final DataSource f80245c;

    /* JADX INFO: renamed from: d */
    private final DataSource f80246d;

    /* JADX INFO: renamed from: e */
    private final CacheKeyFactory f80247e;

    /* JADX INFO: renamed from: f */
    private final EventListener f80248f;

    /* JADX INFO: renamed from: g */
    private final boolean f80249g;

    /* JADX INFO: renamed from: h */
    private final boolean f80250h;

    /* JADX INFO: renamed from: i */
    private final boolean f80251i;

    /* JADX INFO: renamed from: j */
    private Uri f80252j;

    /* JADX INFO: renamed from: k */
    private DataSpec f80253k;

    /* JADX INFO: renamed from: l */
    private DataSpec f80254l;

    /* JADX INFO: renamed from: m */
    private DataSource f80255m;

    /* JADX INFO: renamed from: n */
    private long f80256n;

    /* JADX INFO: renamed from: o */
    private long f80257o;

    /* JADX INFO: renamed from: p */
    private long f80258p;

    /* JADX INFO: renamed from: q */
    private CacheSpan f80259q;

    /* JADX INFO: renamed from: r */
    private boolean f80260r;

    /* JADX INFO: renamed from: s */
    private boolean f80261s;

    /* JADX INFO: renamed from: t */
    private long f80262t;

    /* JADX INFO: renamed from: u */
    private long f80263u;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    public interface EventListener {
        void onCacheIgnored(int i3);

        void onCachedBytesRead(long j3, long j4);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private Cache f80264a;

        /* JADX INFO: renamed from: b */
        private DataSource.Factory f80265b;

        /* JADX INFO: renamed from: c */
        private DataSink.Factory f80266c;

        /* JADX INFO: renamed from: d */
        private CacheKeyFactory f80267d;

        /* JADX INFO: renamed from: e */
        private boolean f80268e;

        /* JADX INFO: renamed from: f */
        private DataSource.Factory f80269f;

        /* JADX INFO: renamed from: g */
        private PriorityTaskManager f80270g;

        /* JADX INFO: renamed from: h */
        private int f80271h;

        /* JADX INFO: renamed from: i */
        private int f80272i;

        /* JADX INFO: renamed from: j */
        private EventListener f80273j;

        /* JADX INFO: renamed from: d */
        private CacheDataSource m73436d(DataSource dataSource, int i3, int i4) {
            DataSink dataSinkCreateDataSink;
            Cache cache = (Cache) Assertions.m73586e(this.f80264a);
            if (this.f80268e || dataSource == null) {
                dataSinkCreateDataSink = null;
            } else {
                DataSink.Factory factory = this.f80266c;
                dataSinkCreateDataSink = factory != null ? factory.createDataSink() : new CacheDataSink.Factory().m73421a(cache).createDataSink();
            }
            return new CacheDataSource(cache, dataSource, this.f80265b.createDataSource(), dataSinkCreateDataSink, this.f80267d, i3, this.f80270g, i4, this.f80273j);
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CacheDataSource createDataSource() {
            DataSource.Factory factory = this.f80269f;
            return m73436d(factory != null ? factory.createDataSource() : null, this.f80272i, this.f80271h);
        }

        /* JADX INFO: renamed from: b */
        public CacheDataSource m73438b() {
            DataSource.Factory factory = this.f80269f;
            return m73436d(factory != null ? factory.createDataSource() : null, this.f80272i | 1, -1000);
        }

        /* JADX INFO: renamed from: c */
        public CacheDataSource m73439c() {
            return m73436d(null, this.f80272i | 1, -1000);
        }

        /* JADX INFO: renamed from: e */
        public Cache m73440e() {
            return this.f80264a;
        }

        /* JADX INFO: renamed from: f */
        public CacheKeyFactory m73441f() {
            return this.f80267d;
        }

        /* JADX INFO: renamed from: g */
        public PriorityTaskManager m73442g() {
            return this.f80270g;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    private CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, CacheKeyFactory cacheKeyFactory, int i3, PriorityTaskManager priorityTaskManager, int i4, EventListener eventListener) {
        this.f80243a = cache;
        this.f80244b = dataSource2;
        this.f80247e = cacheKeyFactory == null ? CacheKeyFactory.f80279a : cacheKeyFactory;
        this.f80249g = (i3 & 1) != 0;
        this.f80250h = (i3 & 2) != 0;
        this.f80251i = (i3 & 4) != 0;
        if (dataSource != null) {
            dataSource = priorityTaskManager != null ? new PriorityDataSource(dataSource, priorityTaskManager, i4) : dataSource;
            this.f80246d = dataSource;
            this.f80245c = dataSink != null ? new TeeDataSource(dataSource, dataSink) : null;
        } else {
            this.f80246d = PlaceholderDataSource.f80174a;
            this.f80245c = null;
        }
        this.f80248f = eventListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    private void m73422g() {
        DataSource dataSource = this.f80255m;
        if (dataSource == null) {
            return;
        }
        try {
            dataSource.close();
        } finally {
            this.f80254l = null;
            this.f80255m = null;
            CacheSpan cacheSpan = this.f80259q;
            if (cacheSpan != null) {
                this.f80243a.mo73418h(cacheSpan);
                this.f80259q = null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static Uri m73423k(Cache cache, String str, Uri uri) {
        Uri uriM73559b = AbstractC10204c.m73559b(cache.getContentMetadata(str));
        return uriM73559b != null ? uriM73559b : uri;
    }

    /* JADX INFO: renamed from: l */
    private void m73424l(Throwable th) {
        if (m73426n() || (th instanceof Cache.CacheException)) {
            this.f80260r = true;
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m73425m() {
        return this.f80255m == this.f80246d;
    }

    /* JADX INFO: renamed from: n */
    private boolean m73426n() {
        return this.f80255m == this.f80244b;
    }

    /* JADX INFO: renamed from: o */
    private boolean m73427o() {
        return !m73426n();
    }

    /* JADX INFO: renamed from: p */
    private boolean m73428p() {
        return this.f80255m == this.f80245c;
    }

    /* JADX INFO: renamed from: q */
    private void m73429q() {
        EventListener eventListener = this.f80248f;
        if (eventListener == null || this.f80262t <= 0) {
            return;
        }
        eventListener.onCachedBytesRead(this.f80243a.getCacheSpace(), this.f80262t);
        this.f80262t = 0L;
    }

    /* JADX INFO: renamed from: r */
    private void m73430r(int i3) {
        EventListener eventListener = this.f80248f;
        if (eventListener != null) {
            eventListener.onCacheIgnored(i3);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m73431s(DataSpec dataSpec, boolean z2) throws InterruptedIOException {
        CacheSpan cacheSpanMo73411a;
        long jMin;
        DataSpec dataSpecM73294a;
        DataSource dataSource;
        String str = (String) Util.m74036j(dataSpec.f80043i);
        if (this.f80261s) {
            cacheSpanMo73411a = null;
        } else if (this.f80249g) {
            try {
                cacheSpanMo73411a = this.f80243a.mo73411a(str, this.f80257o, this.f80258p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpanMo73411a = this.f80243a.mo73414d(str, this.f80257o, this.f80258p);
        }
        if (cacheSpanMo73411a == null) {
            dataSource = this.f80246d;
            dataSpecM73294a = dataSpec.m73289a().m73301h(this.f80257o).m73300g(this.f80258p).m73294a();
        } else if (cacheSpanMo73411a.f80283f) {
            Uri uriFromFile = Uri.fromFile((File) Util.m74036j(cacheSpanMo73411a.f80284g));
            long j3 = cacheSpanMo73411a.f80281c;
            long j4 = this.f80257o - j3;
            long jMin2 = cacheSpanMo73411a.f80282d - j4;
            long j5 = this.f80258p;
            if (j5 != -1) {
                jMin2 = Math.min(jMin2, j5);
            }
            dataSpecM73294a = dataSpec.m73289a().m73302i(uriFromFile).m73304k(j3).m73301h(j4).m73300g(jMin2).m73294a();
            dataSource = this.f80244b;
        } else {
            if (cacheSpanMo73411a.m73455c()) {
                jMin = this.f80258p;
            } else {
                jMin = cacheSpanMo73411a.f80282d;
                long j6 = this.f80258p;
                if (j6 != -1) {
                    jMin = Math.min(jMin, j6);
                }
            }
            dataSpecM73294a = dataSpec.m73289a().m73301h(this.f80257o).m73300g(jMin).m73294a();
            dataSource = this.f80245c;
            if (dataSource == null) {
                dataSource = this.f80246d;
                this.f80243a.mo73418h(cacheSpanMo73411a);
                cacheSpanMo73411a = null;
            }
        }
        this.f80263u = (this.f80261s || dataSource != this.f80246d) ? Long.MAX_VALUE : this.f80257o + 102400;
        if (z2) {
            Assertions.m73588g(m73425m());
            if (dataSource == this.f80246d) {
                return;
            }
            try {
                m73422g();
            } catch (Throwable th) {
                if (!((CacheSpan) Util.m74036j(cacheSpanMo73411a)).m73454b()) {
                    throw th;
                }
                this.f80243a.mo73418h(cacheSpanMo73411a);
                throw th;
            }
        }
        if (cacheSpanMo73411a != null && cacheSpanMo73411a.m73454b()) {
            this.f80259q = cacheSpanMo73411a;
        }
        this.f80255m = dataSource;
        this.f80254l = dataSpecM73294a;
        this.f80256n = 0L;
        long jMo70779b = dataSource.mo70779b(dataSpecM73294a);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecM73294a.f80042h == -1 && jMo70779b != -1) {
            this.f80258p = jMo70779b;
            ContentMetadataMutations.m73516g(contentMetadataMutations, this.f80257o + jMo70779b);
        }
        if (m73427o()) {
            Uri uri = dataSource.getUri();
            this.f80252j = uri;
            ContentMetadataMutations.m73517h(contentMetadataMutations, dataSpec.f80035a.equals(uri) ? null : this.f80252j);
        }
        if (m73428p()) {
            this.f80243a.mo73416f(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m73432t(String str) {
        this.f80258p = 0L;
        if (m73428p()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.m73516g(contentMetadataMutations, this.f80257o);
            this.f80243a.mo73416f(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: u */
    private int m73433u(DataSpec dataSpec) {
        if (this.f80250h && this.f80260r) {
            return 0;
        }
        return (this.f80251i && dataSpec.f80042h == -1) ? 1 : -1;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        try {
            String strMo73452a = this.f80247e.mo73452a(dataSpec);
            DataSpec dataSpecM73294a = dataSpec.m73289a().m73299f(strMo73452a).m73294a();
            this.f80253k = dataSpecM73294a;
            this.f80252j = m73423k(this.f80243a, strMo73452a, dataSpecM73294a.f80035a);
            this.f80257o = dataSpec.f80041g;
            int iM73433u = m73433u(dataSpec);
            boolean z2 = iM73433u != -1;
            this.f80261s = z2;
            if (z2) {
                m73430r(iM73433u);
            }
            if (this.f80261s) {
                this.f80258p = -1L;
            } else {
                long jM73558a = AbstractC10204c.m73558a(this.f80243a.getContentMetadata(strMo73452a));
                this.f80258p = jM73558a;
                if (jM73558a != -1) {
                    long j3 = jM73558a - dataSpec.f80041g;
                    this.f80258p = j3;
                    if (j3 < 0) {
                        throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            }
            long jMin = dataSpec.f80042h;
            if (jMin != -1) {
                long j4 = this.f80258p;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f80258p = jMin;
            }
            long j5 = this.f80258p;
            if (j5 > 0 || j5 == -1) {
                m73431s(dataSpecM73294a, false);
            }
            long j6 = dataSpec.f80042h;
            return j6 != -1 ? j6 : this.f80258p;
        } catch (Throwable th) {
            m73424l(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.f80253k = null;
        this.f80252j = null;
        this.f80257o = 0L;
        m73429q();
        try {
            m73422g();
        } catch (Throwable th) {
            m73424l(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80244b.mo70780d(transferListener);
        this.f80246d.mo70780d(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        return m73427o() ? this.f80246d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.f80252j;
    }

    /* JADX INFO: renamed from: i */
    public Cache m73434i() {
        return this.f80243a;
    }

    /* JADX INFO: renamed from: j */
    public CacheKeyFactory m73435j() {
        return this.f80247e;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:9:0x001e, B:11:0x0026, B:14:0x002d, B:16:0x003d, B:18:0x0043, B:19:0x0049, B:21:0x005a, B:22:0x005e, B:24:0x0064, B:26:0x006a, B:28:0x0070, B:29:0x007c, B:35:0x0088), top: B:39:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        long j3;
        if (i4 == 0) {
            return 0;
        }
        if (this.f80258p == 0) {
            return -1;
        }
        DataSpec dataSpec = (DataSpec) Assertions.m73586e(this.f80253k);
        DataSpec dataSpec2 = (DataSpec) Assertions.m73586e(this.f80254l);
        try {
            if (this.f80257o >= this.f80263u) {
                m73431s(dataSpec, true);
            }
            int i5 = ((DataSource) Assertions.m73586e(this.f80255m)).read(bArr, i3, i4);
            if (i5 != -1) {
                if (m73426n()) {
                    this.f80262t += (long) i5;
                }
                long j4 = i5;
                this.f80257o += j4;
                this.f80256n += j4;
                long j5 = this.f80258p;
                if (j5 != -1) {
                    this.f80258p = j5 - j4;
                }
            } else {
                if (!m73427o()) {
                    j3 = this.f80258p;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m73422g();
                    m73431s(dataSpec, false);
                    return read(bArr, i3, i4);
                }
                long j6 = dataSpec2.f80042h;
                if (j6 != -1 && this.f80256n >= j6) {
                    j3 = this.f80258p;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m73422g();
                    m73431s(dataSpec, false);
                    return read(bArr, i3, i4);
                }
                m73432t((String) Util.m74036j(dataSpec.f80043i));
            }
            return i5;
        } catch (Throwable th) {
            m73424l(th);
            throw th;
        }
    }
}
