package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

/* JADX INFO: loaded from: classes3.dex */
public interface CacheEvictor extends Cache.Listener {
    void onCacheInitialized();

    void onStartFile(Cache cache, String str, long j3, long j4);
}
