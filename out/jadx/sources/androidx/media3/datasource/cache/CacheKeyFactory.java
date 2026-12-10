package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public interface CacheKeyFactory {

    /* JADX INFO: renamed from: a */
    public static final CacheKeyFactory f40242a = new CacheKeyFactory() { // from class: androidx.media3.datasource.cache.a
        @Override // androidx.media3.datasource.cache.CacheKeyFactory
        /* JADX INFO: renamed from: a */
        public final String mo33240a(DataSpec dataSpec) {
            return AbstractC2562b.m33346a(dataSpec);
        }
    };

    /* JADX INFO: renamed from: a */
    String mo33240a(DataSpec dataSpec);
}
