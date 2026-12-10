package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class CachedContent {

    /* JADX INFO: renamed from: a */
    public final int f80296a;

    /* JADX INFO: renamed from: b */
    public final String f80297b;

    /* JADX INFO: renamed from: c */
    private final TreeSet f80298c;

    /* JADX INFO: renamed from: d */
    private final ArrayList f80299d;

    /* JADX INFO: renamed from: e */
    private DefaultContentMetadata f80300e;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class Range {

        /* JADX INFO: renamed from: a */
        public final long f80301a;

        /* JADX INFO: renamed from: b */
        public final long f80302b;

        public Range(long j3, long j4) {
            this.f80301a = j3;
            this.f80302b = j4;
        }

        /* JADX INFO: renamed from: a */
        public boolean m73476a(long j3, long j4) {
            long j5 = this.f80302b;
            if (j5 == -1) {
                return j3 >= this.f80301a;
            }
            if (j4 == -1) {
                return false;
            }
            long j6 = this.f80301a;
            return j6 <= j3 && j3 + j4 <= j6 + j5;
        }

        /* JADX INFO: renamed from: b */
        public boolean m73477b(long j3, long j4) {
            long j5 = this.f80301a;
            if (j5 > j3) {
                return j4 == -1 || j3 + j4 > j5;
            }
            long j6 = this.f80302b;
            return j6 == -1 || j5 + j6 > j3;
        }
    }

    public CachedContent(int i3, String str) {
        this(i3, str, DefaultContentMetadata.f80323c);
    }

    public CachedContent(int i3, String str, DefaultContentMetadata defaultContentMetadata) {
        this.f80296a = i3;
        this.f80297b = str;
        this.f80300e = defaultContentMetadata;
        this.f80298c = new TreeSet();
        this.f80299d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public void m73463a(SimpleCacheSpan simpleCacheSpan) {
        this.f80298c.add(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: b */
    public boolean m73464b(ContentMetadataMutations contentMetadataMutations) {
        DefaultContentMetadata defaultContentMetadata = this.f80300e;
        DefaultContentMetadata defaultContentMetadataM73528c = defaultContentMetadata.m73528c(contentMetadataMutations);
        this.f80300e = defaultContentMetadataM73528c;
        return !defaultContentMetadataM73528c.equals(defaultContentMetadata);
    }

    /* JADX INFO: renamed from: c */
    public long m73465c(long j3, long j4) {
        Assertions.m73582a(j3 >= 0);
        Assertions.m73582a(j4 >= 0);
        SimpleCacheSpan simpleCacheSpanM73467e = m73467e(j3, j4);
        if (simpleCacheSpanM73467e.m73454b()) {
            return -Math.min(simpleCacheSpanM73467e.m73455c() ? Long.MAX_VALUE : simpleCacheSpanM73467e.f80282d, j4);
        }
        long j5 = j3 + j4;
        long j6 = j5 >= 0 ? j5 : Long.MAX_VALUE;
        long jMax = simpleCacheSpanM73467e.f80281c + simpleCacheSpanM73467e.f80282d;
        if (jMax < j6) {
            for (SimpleCacheSpan simpleCacheSpan : this.f80298c.tailSet(simpleCacheSpanM73467e, false)) {
                long j7 = simpleCacheSpan.f80281c;
                if (j7 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j7 + simpleCacheSpan.f80282d);
                if (jMax >= j6) {
                    break;
                }
            }
        }
        return Math.min(jMax - j3, j4);
    }

    /* JADX INFO: renamed from: d */
    public DefaultContentMetadata m73466d() {
        return this.f80300e;
    }

    /* JADX INFO: renamed from: e */
    public SimpleCacheSpan m73467e(long j3, long j4) {
        SimpleCacheSpan simpleCacheSpanM73553i = SimpleCacheSpan.m73553i(this.f80297b, j3);
        SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) this.f80298c.floor(simpleCacheSpanM73553i);
        if (simpleCacheSpan != null && simpleCacheSpan.f80281c + simpleCacheSpan.f80282d > j3) {
            return simpleCacheSpan;
        }
        SimpleCacheSpan simpleCacheSpan2 = (SimpleCacheSpan) this.f80298c.ceiling(simpleCacheSpanM73553i);
        if (simpleCacheSpan2 != null) {
            long j5 = simpleCacheSpan2.f80281c - j3;
            j4 = j4 == -1 ? j5 : Math.min(j5, j4);
        }
        return SimpleCacheSpan.m73552h(this.f80297b, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CachedContent.class != obj.getClass()) {
            return false;
        }
        CachedContent cachedContent = (CachedContent) obj;
        return this.f80296a == cachedContent.f80296a && this.f80297b.equals(cachedContent.f80297b) && this.f80298c.equals(cachedContent.f80298c) && this.f80300e.equals(cachedContent.f80300e);
    }

    /* JADX INFO: renamed from: f */
    public TreeSet m73468f() {
        return this.f80298c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m73469g() {
        return this.f80298c.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public boolean m73470h(long j3, long j4) {
        for (int i3 = 0; i3 < this.f80299d.size(); i3++) {
            if (((Range) this.f80299d.get(i3)).m73476a(j3, j4)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f80296a * 31) + this.f80297b.hashCode()) * 31) + this.f80300e.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m73471i() {
        return this.f80299d.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public boolean m73472j(long j3, long j4) {
        for (int i3 = 0; i3 < this.f80299d.size(); i3++) {
            if (((Range) this.f80299d.get(i3)).m73477b(j3, j4)) {
                return false;
            }
        }
        this.f80299d.add(new Range(j3, j4));
        return true;
    }

    /* JADX INFO: renamed from: k */
    public boolean m73473k(CacheSpan cacheSpan) {
        if (!this.f80298c.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.f80284g;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public SimpleCacheSpan m73474l(SimpleCacheSpan simpleCacheSpan, long j3, boolean z2) {
        Assertions.m73588g(this.f80298c.remove(simpleCacheSpan));
        File file = (File) Assertions.m73586e(simpleCacheSpan.f80284g);
        if (z2) {
            File fileM73554j = SimpleCacheSpan.m73554j((File) Assertions.m73586e(file.getParentFile()), this.f80296a, simpleCacheSpan.f80281c, j3);
            if (file.renameTo(fileM73554j)) {
                file = fileM73554j;
            } else {
                Log.m73742i("CachedContent", "Failed to rename " + file + " to " + fileM73554j);
            }
        }
        SimpleCacheSpan simpleCacheSpanM73556d = simpleCacheSpan.m73556d(file, j3);
        this.f80298c.add(simpleCacheSpanM73556d);
        return simpleCacheSpanM73556d;
    }

    /* JADX INFO: renamed from: m */
    public void m73475m(long j3) {
        for (int i3 = 0; i3 < this.f80299d.size(); i3++) {
            if (((Range) this.f80299d.get(i3)).f80301a == j3) {
                this.f80299d.remove(i3);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
