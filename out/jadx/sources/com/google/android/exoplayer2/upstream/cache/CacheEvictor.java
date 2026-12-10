package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public interface CacheEvictor extends Cache.Listener {
    /* JADX INFO: renamed from: b */
    void mo73443b(Cache cache, String str, long j3, long j4);

    void onCacheInitialized();
}
