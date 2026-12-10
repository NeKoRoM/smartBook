package androidx.media3.datasource.cache;

import androidx.media3.datasource.DataSpec;

/* JADX INFO: renamed from: androidx.media3.datasource.cache.b */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2562b {
    static {
        CacheKeyFactory cacheKeyFactory = CacheKeyFactory.f40242a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m33346a(DataSpec dataSpec) {
        String str = dataSpec.f40082i;
        return str != null ? str : dataSpec.f40074a.toString();
    }
}
