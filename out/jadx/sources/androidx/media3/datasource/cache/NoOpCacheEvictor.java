package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class NoOpCacheEvictor implements CacheEvictor {
    @Override // androidx.media3.datasource.cache.CacheEvictor
    /* JADX INFO: renamed from: a */
    public void mo33231a(Cache cache, String str, long j3, long j4) {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: b */
    public void mo33204b(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: c */
    public void mo33205c(Cache cache, CacheSpan cacheSpan) {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: d */
    public void mo33206d(Cache cache, CacheSpan cacheSpan) {
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    public void onCacheInitialized() {
    }
}
