package com.google.android.exoplayer2.upstream.cache;

import java.util.TreeSet;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {

    /* JADX INFO: renamed from: a */
    private final long f80326a;

    /* JADX INFO: renamed from: b */
    private final TreeSet f80327b;

    /* JADX INFO: renamed from: c */
    private long f80328c;

    /* JADX INFO: renamed from: e */
    private void m73530e(Cache cache, long j3) {
        while (this.f80328c + j3 > this.f80326a && !this.f80327b.isEmpty()) {
            cache.mo73417g((CacheSpan) this.f80327b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: a */
    public void mo73220a(Cache cache, CacheSpan cacheSpan) {
        this.f80327b.add(cacheSpan);
        this.f80328c += cacheSpan.f80282d;
        m73530e(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    /* JADX INFO: renamed from: b */
    public void mo73443b(Cache cache, String str, long j3, long j4) {
        if (j4 != -1) {
            m73530e(cache, j4);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: c */
    public void mo73221c(Cache cache, CacheSpan cacheSpan) {
        this.f80327b.remove(cacheSpan);
        this.f80328c -= cacheSpan.f80282d;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.Listener
    /* JADX INFO: renamed from: d */
    public void mo73222d(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        mo73221c(cache, cacheSpan);
        mo73220a(cache, cacheSpan2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheEvictor
    public void onCacheInitialized() {
    }
}
