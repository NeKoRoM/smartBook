package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {

    /* JADX INFO: renamed from: a */
    private final long f40289a;

    /* JADX INFO: renamed from: b */
    private final TreeSet f40290b;

    /* JADX INFO: renamed from: c */
    private long f40291c;

    /* JADX INFO: renamed from: e */
    private void m33319e(Cache cache, long j3) {
        while (this.f40291c + j3 > this.f40289a && !this.f40290b.isEmpty()) {
            cache.mo33201f((CacheSpan) this.f40290b.first());
        }
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    /* JADX INFO: renamed from: a */
    public void mo33231a(Cache cache, String str, long j3, long j4) {
        if (j4 != -1) {
            m33319e(cache, j4);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: b */
    public void mo33204b(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        mo33206d(cache, cacheSpan);
        mo33205c(cache, cacheSpan2);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: c */
    public void mo33205c(Cache cache, CacheSpan cacheSpan) {
        this.f40290b.add(cacheSpan);
        this.f40291c += cacheSpan.f40245d;
        m33319e(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: d */
    public void mo33206d(Cache cache, CacheSpan cacheSpan) {
        this.f40290b.remove(cacheSpan);
        this.f40291c -= cacheSpan.f40245d;
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public void onCacheInitialized() {
    }
}
