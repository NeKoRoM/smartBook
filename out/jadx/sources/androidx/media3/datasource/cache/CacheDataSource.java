package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSink;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.PlaceholderDataSource;
import androidx.media3.datasource.PriorityDataSource;
import androidx.media3.datasource.TeeDataSource;
import androidx.media3.datasource.TransferListener;
import com.facebook.ads.AdError;
import java.io.File;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class CacheDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final Cache f40206a;

    /* JADX INFO: renamed from: b */
    private final DataSource f40207b;

    /* JADX INFO: renamed from: c */
    private final DataSource f40208c;

    /* JADX INFO: renamed from: d */
    private final DataSource f40209d;

    /* JADX INFO: renamed from: e */
    private final CacheKeyFactory f40210e;

    /* JADX INFO: renamed from: f */
    private final EventListener f40211f;

    /* JADX INFO: renamed from: g */
    private final boolean f40212g;

    /* JADX INFO: renamed from: h */
    private final boolean f40213h;

    /* JADX INFO: renamed from: i */
    private final boolean f40214i;

    /* JADX INFO: renamed from: j */
    private Uri f40215j;

    /* JADX INFO: renamed from: k */
    private DataSpec f40216k;

    /* JADX INFO: renamed from: l */
    private DataSpec f40217l;

    /* JADX INFO: renamed from: m */
    private DataSource f40218m;

    /* JADX INFO: renamed from: n */
    private long f40219n;

    /* JADX INFO: renamed from: o */
    private long f40220o;

    /* JADX INFO: renamed from: p */
    private long f40221p;

    /* JADX INFO: renamed from: q */
    private CacheSpan f40222q;

    /* JADX INFO: renamed from: r */
    private boolean f40223r;

    /* JADX INFO: renamed from: s */
    private boolean f40224s;

    /* JADX INFO: renamed from: t */
    private long f40225t;

    /* JADX INFO: renamed from: u */
    private long f40226u;

    /* JADX INFO: loaded from: classes6.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface EventListener {
        void onCacheIgnored(int i3);

        void onCachedBytesRead(long j3, long j4);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private Cache f40227a;

        /* JADX INFO: renamed from: b */
        private DataSource.Factory f40228b;

        /* JADX INFO: renamed from: c */
        private DataSink.Factory f40229c;

        /* JADX INFO: renamed from: d */
        private CacheKeyFactory f40230d;

        /* JADX INFO: renamed from: e */
        private boolean f40231e;

        /* JADX INFO: renamed from: f */
        private DataSource.Factory f40232f;

        /* JADX INFO: renamed from: g */
        private PriorityTaskManager f40233g;

        /* JADX INFO: renamed from: h */
        private int f40234h;

        /* JADX INFO: renamed from: i */
        private int f40235i;

        /* JADX INFO: renamed from: j */
        private EventListener f40236j;

        /* JADX INFO: renamed from: d */
        private CacheDataSource m33224d(DataSource dataSource, int i3, int i4) {
            DataSink dataSinkCreateDataSink;
            Cache cache = (Cache) Assertions.m32644e(this.f40227a);
            if (this.f40231e || dataSource == null) {
                dataSinkCreateDataSink = null;
            } else {
                DataSink.Factory factory = this.f40229c;
                dataSinkCreateDataSink = factory != null ? factory.createDataSink() : new CacheDataSink.Factory().m33209a(cache).createDataSink();
            }
            return new CacheDataSource(cache, dataSource, this.f40228b.createDataSource(), dataSinkCreateDataSink, this.f40230d, i3, this.f40233g, i4, this.f40236j);
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CacheDataSource createDataSource() {
            DataSource.Factory factory = this.f40232f;
            return m33224d(factory != null ? factory.createDataSource() : null, this.f40235i, this.f40234h);
        }

        /* JADX INFO: renamed from: b */
        public CacheDataSource m33226b() {
            DataSource.Factory factory = this.f40232f;
            return m33224d(factory != null ? factory.createDataSource() : null, this.f40235i | 1, -1000);
        }

        /* JADX INFO: renamed from: c */
        public CacheDataSource m33227c() {
            return m33224d(null, this.f40235i | 1, -1000);
        }

        /* JADX INFO: renamed from: e */
        public Cache m33228e() {
            return this.f40227a;
        }

        /* JADX INFO: renamed from: f */
        public CacheKeyFactory m33229f() {
            return this.f40230d;
        }

        /* JADX INFO: renamed from: g */
        public PriorityTaskManager m33230g() {
            return this.f40233g;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    private CacheDataSource(Cache cache, DataSource dataSource, DataSource dataSource2, DataSink dataSink, CacheKeyFactory cacheKeyFactory, int i3, PriorityTaskManager priorityTaskManager, int i4, EventListener eventListener) {
        this.f40206a = cache;
        this.f40207b = dataSource2;
        this.f40210e = cacheKeyFactory == null ? CacheKeyFactory.f40242a : cacheKeyFactory;
        this.f40212g = (i3 & 1) != 0;
        this.f40213h = (i3 & 2) != 0;
        this.f40214i = (i3 & 4) != 0;
        if (dataSource != null) {
            dataSource = priorityTaskManager != null ? new PriorityDataSource(dataSource, priorityTaskManager, i4) : dataSource;
            this.f40209d = dataSource;
            this.f40208c = dataSink != null ? new TeeDataSource(dataSource, dataSink) : null;
        } else {
            this.f40209d = PlaceholderDataSource.f40153a;
            this.f40208c = null;
        }
        this.f40211f = eventListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private void m33210d() {
        DataSource dataSource = this.f40218m;
        if (dataSource == null) {
            return;
        }
        try {
            dataSource.close();
        } finally {
            this.f40217l = null;
            this.f40218m = null;
            CacheSpan cacheSpan = this.f40222q;
            if (cacheSpan != null) {
                this.f40206a.mo33202g(cacheSpan);
                this.f40222q = null;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static Uri m33211g(Cache cache, String str, Uri uri) {
        Uri uriM33348b = AbstractC2563c.m33348b(cache.getContentMetadata(str));
        return uriM33348b != null ? uriM33348b : uri;
    }

    /* JADX INFO: renamed from: h */
    private void m33212h(Throwable th) {
        if (m33214j() || (th instanceof Cache.CacheException)) {
            this.f40223r = true;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m33213i() {
        return this.f40218m == this.f40209d;
    }

    /* JADX INFO: renamed from: j */
    private boolean m33214j() {
        return this.f40218m == this.f40207b;
    }

    /* JADX INFO: renamed from: k */
    private boolean m33215k() {
        return !m33214j();
    }

    /* JADX INFO: renamed from: l */
    private boolean m33216l() {
        return this.f40218m == this.f40208c;
    }

    /* JADX INFO: renamed from: m */
    private void m33217m() {
        EventListener eventListener = this.f40211f;
        if (eventListener == null || this.f40225t <= 0) {
            return;
        }
        eventListener.onCachedBytesRead(this.f40206a.getCacheSpace(), this.f40225t);
        this.f40225t = 0L;
    }

    /* JADX INFO: renamed from: n */
    private void m33218n(int i3) {
        EventListener eventListener = this.f40211f;
        if (eventListener != null) {
            eventListener.onCacheIgnored(i3);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m33219o(DataSpec dataSpec, boolean z2) throws InterruptedIOException {
        CacheSpan cacheSpanMo33196a;
        long jMin;
        DataSpec dataSpecM33130a;
        DataSource dataSource;
        String str = (String) Util.m32999i(dataSpec.f40082i);
        if (this.f40224s) {
            cacheSpanMo33196a = null;
        } else if (this.f40212g) {
            try {
                cacheSpanMo33196a = this.f40206a.mo33196a(str, this.f40220o, this.f40221p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpanMo33196a = this.f40206a.mo33199d(str, this.f40220o, this.f40221p);
        }
        if (cacheSpanMo33196a == null) {
            dataSource = this.f40209d;
            dataSpecM33130a = dataSpec.m33124a().m33137h(this.f40220o).m33136g(this.f40221p).m33130a();
        } else if (cacheSpanMo33196a.f40246f) {
            Uri uriFromFile = Uri.fromFile((File) Util.m32999i(cacheSpanMo33196a.f40247g));
            long j3 = cacheSpanMo33196a.f40244c;
            long j4 = this.f40220o - j3;
            long jMin2 = cacheSpanMo33196a.f40245d - j4;
            long j5 = this.f40221p;
            if (j5 != -1) {
                jMin2 = Math.min(jMin2, j5);
            }
            dataSpecM33130a = dataSpec.m33124a().m33138i(uriFromFile).m33140k(j3).m33137h(j4).m33136g(jMin2).m33130a();
            dataSource = this.f40207b;
        } else {
            if (cacheSpanMo33196a.m33243c()) {
                jMin = this.f40221p;
            } else {
                jMin = cacheSpanMo33196a.f40245d;
                long j6 = this.f40221p;
                if (j6 != -1) {
                    jMin = Math.min(jMin, j6);
                }
            }
            dataSpecM33130a = dataSpec.m33124a().m33137h(this.f40220o).m33136g(jMin).m33130a();
            dataSource = this.f40208c;
            if (dataSource == null) {
                dataSource = this.f40209d;
                this.f40206a.mo33202g(cacheSpanMo33196a);
                cacheSpanMo33196a = null;
            }
        }
        this.f40226u = (this.f40224s || dataSource != this.f40209d) ? Long.MAX_VALUE : this.f40220o + 102400;
        if (z2) {
            Assertions.m32646g(m33213i());
            if (dataSource == this.f40209d) {
                return;
            }
            try {
                m33210d();
            } catch (Throwable th) {
                if (!((CacheSpan) Util.m32999i(cacheSpanMo33196a)).m33242b()) {
                    throw th;
                }
                this.f40206a.mo33202g(cacheSpanMo33196a);
                throw th;
            }
        }
        if (cacheSpanMo33196a != null && cacheSpanMo33196a.m33242b()) {
            this.f40222q = cacheSpanMo33196a;
        }
        this.f40218m = dataSource;
        this.f40217l = dataSpecM33130a;
        this.f40219n = 0L;
        long jMo33106b = dataSource.mo33106b(dataSpecM33130a);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpecM33130a.f40081h == -1 && jMo33106b != -1) {
            this.f40221p = jMo33106b;
            ContentMetadataMutations.m33305g(contentMetadataMutations, this.f40220o + jMo33106b);
        }
        if (m33215k()) {
            Uri uri = dataSource.getUri();
            this.f40215j = uri;
            ContentMetadataMutations.m33306h(contentMetadataMutations, dataSpec.f40074a.equals(uri) ? null : this.f40215j);
        }
        if (m33216l()) {
            this.f40206a.mo33203h(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m33220p(String str) {
        this.f40221p = 0L;
        if (m33216l()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.m33305g(contentMetadataMutations, this.f40220o);
            this.f40206a.mo33203h(str, contentMetadataMutations);
        }
    }

    /* JADX INFO: renamed from: q */
    private int m33221q(DataSpec dataSpec) {
        if (this.f40213h && this.f40223r) {
            return 0;
        }
        return (this.f40214i && dataSpec.f40081h == -1) ? 1 : -1;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        try {
            String strMo33240a = this.f40210e.mo33240a(dataSpec);
            DataSpec dataSpecM33130a = dataSpec.m33124a().m33135f(strMo33240a).m33130a();
            this.f40216k = dataSpecM33130a;
            this.f40215j = m33211g(this.f40206a, strMo33240a, dataSpecM33130a.f40074a);
            this.f40220o = dataSpec.f40080g;
            int iM33221q = m33221q(dataSpec);
            boolean z2 = iM33221q != -1;
            this.f40224s = z2;
            if (z2) {
                m33218n(iM33221q);
            }
            if (this.f40224s) {
                this.f40221p = -1L;
            } else {
                long jM33347a = AbstractC2563c.m33347a(this.f40206a.getContentMetadata(strMo33240a));
                this.f40221p = jM33347a;
                if (jM33347a != -1) {
                    long j3 = jM33347a - dataSpec.f40080g;
                    this.f40221p = j3;
                    if (j3 < 0) {
                        throw new DataSourceException(AdError.REMOTE_ADS_SERVICE_ERROR);
                    }
                }
            }
            long jMin = dataSpec.f40081h;
            if (jMin != -1) {
                long j4 = this.f40221p;
                if (j4 != -1) {
                    jMin = Math.min(j4, jMin);
                }
                this.f40221p = jMin;
            }
            long j5 = this.f40221p;
            if (j5 > 0 || j5 == -1) {
                m33219o(dataSpecM33130a, false);
            }
            long j6 = dataSpec.f40081h;
            return j6 != -1 ? j6 : this.f40221p;
        } catch (Throwable th) {
            m33212h(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40207b.mo33107c(transferListener);
        this.f40209d.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f40216k = null;
        this.f40215j = null;
        this.f40220o = 0L;
        m33217m();
        try {
            m33210d();
        } catch (Throwable th) {
            m33212h(th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public Cache m33222e() {
        return this.f40206a;
    }

    /* JADX INFO: renamed from: f */
    public CacheKeyFactory m33223f() {
        return this.f40210e;
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        return m33215k() ? this.f40209d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.f40215j;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:9:0x001e, B:11:0x0026, B:14:0x002d, B:16:0x003d, B:18:0x0043, B:19:0x0049, B:21:0x005a, B:22:0x005e, B:24:0x0064, B:26:0x006a, B:28:0x0070, B:29:0x007c, B:35:0x0088), top: B:39:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        long j3;
        if (i4 == 0) {
            return 0;
        }
        if (this.f40221p == 0) {
            return -1;
        }
        DataSpec dataSpec = (DataSpec) Assertions.m32644e(this.f40216k);
        DataSpec dataSpec2 = (DataSpec) Assertions.m32644e(this.f40217l);
        try {
            if (this.f40220o >= this.f40226u) {
                m33219o(dataSpec, true);
            }
            int i5 = ((DataSource) Assertions.m32644e(this.f40218m)).read(bArr, i3, i4);
            if (i5 != -1) {
                if (m33214j()) {
                    this.f40225t += (long) i5;
                }
                long j4 = i5;
                this.f40220o += j4;
                this.f40219n += j4;
                long j5 = this.f40221p;
                if (j5 != -1) {
                    this.f40221p = j5 - j4;
                }
            } else {
                if (!m33215k()) {
                    j3 = this.f40221p;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m33210d();
                    m33219o(dataSpec, false);
                    return read(bArr, i3, i4);
                }
                long j6 = dataSpec2.f40081h;
                if (j6 != -1 && this.f40219n >= j6) {
                    j3 = this.f40221p;
                    if (j3 <= 0) {
                        if (j3 == -1) {
                        }
                    }
                    m33210d();
                    m33219o(dataSpec, false);
                    return read(bArr, i3, i4);
                }
                m33220p((String) Util.m32999i(dataSpec.f40082i));
            }
            return i5;
        } catch (Throwable th) {
            m33212h(th);
            throw th;
        }
    }
}
