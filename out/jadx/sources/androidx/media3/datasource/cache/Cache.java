package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface Cache {

    /* JADX INFO: loaded from: classes5.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }

        public CacheException(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface Listener {
        /* JADX INFO: renamed from: b */
        void mo33204b(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2);

        /* JADX INFO: renamed from: c */
        void mo33205c(Cache cache, CacheSpan cacheSpan);

        /* JADX INFO: renamed from: d */
        void mo33206d(Cache cache, CacheSpan cacheSpan);
    }

    /* JADX INFO: renamed from: a */
    CacheSpan mo33196a(String str, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void mo33197b(String str);

    /* JADX INFO: renamed from: c */
    long mo33198c(String str, long j3, long j4);

    /* JADX INFO: renamed from: d */
    CacheSpan mo33199d(String str, long j3, long j4);

    /* JADX INFO: renamed from: e */
    void mo33200e(File file, long j3);

    /* JADX INFO: renamed from: f */
    void mo33201f(CacheSpan cacheSpan);

    /* JADX INFO: renamed from: g */
    void mo33202g(CacheSpan cacheSpan);

    long getCacheSpace();

    long getCachedLength(String str, long j3, long j4);

    ContentMetadata getContentMetadata(String str);

    /* JADX INFO: renamed from: h */
    void mo33203h(String str, ContentMetadataMutations contentMetadataMutations);

    File startFile(String str, long j3, long j4);
}
