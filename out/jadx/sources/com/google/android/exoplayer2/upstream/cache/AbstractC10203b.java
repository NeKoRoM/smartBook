package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;

/* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10203b {
    static {
        CacheKeyFactory cacheKeyFactory = CacheKeyFactory.f80279a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m73557a(DataSpec dataSpec) {
        String str = dataSpec.f80043i;
        return str != null ? str : dataSpec.f80035a.toString();
    }
}
