package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public interface CacheKeyFactory {

    /* JADX INFO: renamed from: a */
    public static final CacheKeyFactory f80279a = new CacheKeyFactory() { // from class: com.google.android.exoplayer2.upstream.cache.a
        @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
        /* JADX INFO: renamed from: a */
        public final String mo73452a(DataSpec dataSpec) {
            return AbstractC10203b.m73557a(dataSpec);
        }
    };

    /* JADX INFO: renamed from: a */
    String mo73452a(DataSpec dataSpec);
}
