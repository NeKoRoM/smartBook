package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public interface CacheEvictor extends Cache.Listener {
    /* JADX INFO: renamed from: a */
    void mo33231a(Cache cache, String str, long j3, long j4);

    void onCacheInitialized();
}
