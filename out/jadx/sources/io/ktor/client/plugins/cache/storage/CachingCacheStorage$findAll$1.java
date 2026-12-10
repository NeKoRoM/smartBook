package io.ktor.client.plugins.cache.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {49}, m151443m = "findAll")
final class CachingCacheStorage$findAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167101l;

    /* JADX INFO: renamed from: m */
    Object f167102m;

    /* JADX INFO: renamed from: n */
    Object f167103n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167104o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CachingCacheStorage f167105p;

    /* JADX INFO: renamed from: q */
    int f167106q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CachingCacheStorage$findAll$1(CachingCacheStorage cachingCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167105p = cachingCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167104o = obj;
        this.f167106q |= Integer.MIN_VALUE;
        return this.f167105p.mo146539c(null, this);
    }
}
