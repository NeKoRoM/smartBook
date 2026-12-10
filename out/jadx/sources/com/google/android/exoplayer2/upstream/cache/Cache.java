package com.google.android.exoplayer2.upstream.cache;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface Cache {

    /* JADX INFO: loaded from: classes11.dex */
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

    /* JADX INFO: loaded from: classes4.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo73220a(Cache cache, CacheSpan cacheSpan);

        /* JADX INFO: renamed from: c */
        void mo73221c(Cache cache, CacheSpan cacheSpan);

        /* JADX INFO: renamed from: d */
        void mo73222d(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2);
    }

    /* JADX INFO: renamed from: a */
    CacheSpan mo73411a(String str, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void mo73412b(String str);

    /* JADX INFO: renamed from: c */
    long mo73413c(String str, long j3, long j4);

    /* JADX INFO: renamed from: d */
    CacheSpan mo73414d(String str, long j3, long j4);

    /* JADX INFO: renamed from: e */
    void mo73415e(File file, long j3);

    /* JADX INFO: renamed from: f */
    void mo73416f(String str, ContentMetadataMutations contentMetadataMutations);

    /* JADX INFO: renamed from: g */
    void mo73417g(CacheSpan cacheSpan);

    long getCacheSpace();

    long getCachedLength(String str, long j3, long j4);

    ContentMetadata getContentMetadata(String str);

    /* JADX INFO: renamed from: h */
    void mo73418h(CacheSpan cacheSpan);

    File startFile(String str, long j3, long j4);
}
