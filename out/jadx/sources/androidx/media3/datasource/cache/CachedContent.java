package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
final class CachedContent {

    /* JADX INFO: renamed from: a */
    public final int f40259a;

    /* JADX INFO: renamed from: b */
    public final String f40260b;

    /* JADX INFO: renamed from: c */
    private final TreeSet f40261c;

    /* JADX INFO: renamed from: d */
    private final ArrayList f40262d;

    /* JADX INFO: renamed from: e */
    private DefaultContentMetadata f40263e;

    private static final class Range {

        /* JADX INFO: renamed from: a */
        public final long f40264a;

        /* JADX INFO: renamed from: b */
        public final long f40265b;

        public Range(long j3, long j4) {
            this.f40264a = j3;
            this.f40265b = j4;
        }

        /* JADX INFO: renamed from: a */
        public boolean m33265a(long j3, long j4) {
            long j5 = this.f40265b;
            if (j5 == -1) {
                return j3 >= this.f40264a;
            }
            if (j4 == -1) {
                return false;
            }
            long j6 = this.f40264a;
            return j6 <= j3 && j3 + j4 <= j6 + j5;
        }

        /* JADX INFO: renamed from: b */
        public boolean m33266b(long j3, long j4) {
            long j5 = this.f40264a;
            if (j5 > j3) {
                return j4 == -1 || j3 + j4 > j5;
            }
            long j6 = this.f40265b;
            return j6 == -1 || j5 + j6 > j3;
        }
    }

    public CachedContent(int i3, String str) {
        this(i3, str, DefaultContentMetadata.f40286c);
    }

    public CachedContent(int i3, String str, DefaultContentMetadata defaultContentMetadata) {
        this.f40259a = i3;
        this.f40260b = str;
        this.f40263e = defaultContentMetadata;
        this.f40261c = new TreeSet();
        this.f40262d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public void m33252a(SimpleCacheSpan simpleCacheSpan) {
        this.f40261c.add(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: b */
    public boolean m33253b(ContentMetadataMutations contentMetadataMutations) {
        DefaultContentMetadata defaultContentMetadata = this.f40263e;
        DefaultContentMetadata defaultContentMetadataM33317c = defaultContentMetadata.m33317c(contentMetadataMutations);
        this.f40263e = defaultContentMetadataM33317c;
        return !defaultContentMetadataM33317c.equals(defaultContentMetadata);
    }

    /* JADX INFO: renamed from: c */
    public long m33254c(long j3, long j4) {
        Assertions.m32640a(j3 >= 0);
        Assertions.m32640a(j4 >= 0);
        SimpleCacheSpan simpleCacheSpanM33256e = m33256e(j3, j4);
        if (simpleCacheSpanM33256e.m33242b()) {
            return -Math.min(simpleCacheSpanM33256e.m33243c() ? Long.MAX_VALUE : simpleCacheSpanM33256e.f40245d, j4);
        }
        long j5 = j3 + j4;
        long j6 = j5 >= 0 ? j5 : Long.MAX_VALUE;
        long jMax = simpleCacheSpanM33256e.f40244c + simpleCacheSpanM33256e.f40245d;
        if (jMax < j6) {
            for (SimpleCacheSpan simpleCacheSpan : this.f40261c.tailSet(simpleCacheSpanM33256e, false)) {
                long j7 = simpleCacheSpan.f40244c;
                if (j7 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j7 + simpleCacheSpan.f40245d);
                if (jMax >= j6) {
                    break;
                }
            }
        }
        return Math.min(jMax - j3, j4);
    }

    /* JADX INFO: renamed from: d */
    public DefaultContentMetadata m33255d() {
        return this.f40263e;
    }

    /* JADX INFO: renamed from: e */
    public SimpleCacheSpan m33256e(long j3, long j4) {
        SimpleCacheSpan simpleCacheSpanM33342i = SimpleCacheSpan.m33342i(this.f40260b, j3);
        SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) this.f40261c.floor(simpleCacheSpanM33342i);
        if (simpleCacheSpan != null && simpleCacheSpan.f40244c + simpleCacheSpan.f40245d > j3) {
            return simpleCacheSpan;
        }
        SimpleCacheSpan simpleCacheSpan2 = (SimpleCacheSpan) this.f40261c.ceiling(simpleCacheSpanM33342i);
        if (simpleCacheSpan2 != null) {
            long j5 = simpleCacheSpan2.f40244c - j3;
            j4 = j4 == -1 ? j5 : Math.min(j5, j4);
        }
        return SimpleCacheSpan.m33341h(this.f40260b, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CachedContent.class != obj.getClass()) {
            return false;
        }
        CachedContent cachedContent = (CachedContent) obj;
        return this.f40259a == cachedContent.f40259a && this.f40260b.equals(cachedContent.f40260b) && this.f40261c.equals(cachedContent.f40261c) && this.f40263e.equals(cachedContent.f40263e);
    }

    /* JADX INFO: renamed from: f */
    public TreeSet m33257f() {
        return this.f40261c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m33258g() {
        return this.f40261c.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public boolean m33259h(long j3, long j4) {
        for (int i3 = 0; i3 < this.f40262d.size(); i3++) {
            if (((Range) this.f40262d.get(i3)).m33265a(j3, j4)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f40259a * 31) + this.f40260b.hashCode()) * 31) + this.f40263e.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m33260i() {
        return this.f40262d.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public boolean m33261j(long j3, long j4) {
        for (int i3 = 0; i3 < this.f40262d.size(); i3++) {
            if (((Range) this.f40262d.get(i3)).m33266b(j3, j4)) {
                return false;
            }
        }
        this.f40262d.add(new Range(j3, j4));
        return true;
    }

    /* JADX INFO: renamed from: k */
    public boolean m33262k(CacheSpan cacheSpan) {
        if (!this.f40261c.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.f40247g;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public SimpleCacheSpan m33263l(SimpleCacheSpan simpleCacheSpan, long j3, boolean z2) {
        Assertions.m32646g(this.f40261c.remove(simpleCacheSpan));
        File file = (File) Assertions.m32644e(simpleCacheSpan.f40247g);
        if (z2) {
            File fileM33343j = SimpleCacheSpan.m33343j((File) Assertions.m32644e(file.getParentFile()), this.f40259a, simpleCacheSpan.f40244c, j3);
            if (file.renameTo(fileM33343j)) {
                file = fileM33343j;
            } else {
                Log.m32767i("CachedContent", "Failed to rename " + file + " to " + fileM33343j);
            }
        }
        SimpleCacheSpan simpleCacheSpanM33345d = simpleCacheSpan.m33345d(file, j3);
        this.f40261c.add(simpleCacheSpanM33345d);
        return simpleCacheSpanM33345d;
    }

    /* JADX INFO: renamed from: m */
    public void m33264m(long j3) {
        for (int i3 = 0; i3 < this.f40262d.size(); i3++) {
            if (((Range) this.f40262d.get(i3)).f40264a == j3) {
                this.f40262d.remove(i3);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
