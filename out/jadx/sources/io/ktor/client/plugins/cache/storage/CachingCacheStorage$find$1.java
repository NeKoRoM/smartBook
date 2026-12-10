package io.ktor.client.plugins.cache.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {41}, m151443m = "find")
final class CachingCacheStorage$find$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167094l;

    /* JADX INFO: renamed from: m */
    Object f167095m;

    /* JADX INFO: renamed from: n */
    Object f167096n;

    /* JADX INFO: renamed from: o */
    Object f167097o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167098p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ CachingCacheStorage f167099q;

    /* JADX INFO: renamed from: r */
    int f167100r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CachingCacheStorage$find$1(CachingCacheStorage cachingCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167099q = cachingCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167098p = obj;
        this.f167100r |= Integer.MIN_VALUE;
        return this.f167099q.mo146538b(null, null, this);
    }
}
