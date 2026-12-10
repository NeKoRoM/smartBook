package io.ktor.client.plugins.cache.storage;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.CachingCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {C24020c9.f164483J, 36}, m151443m = "store")
final class CachingCacheStorage$store$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167107l;

    /* JADX INFO: renamed from: m */
    Object f167108m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167109n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CachingCacheStorage f167110o;

    /* JADX INFO: renamed from: p */
    int f167111p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CachingCacheStorage$store$1(CachingCacheStorage cachingCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167110o = cachingCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167109n = obj;
        this.f167111p |= Integer.MIN_VALUE;
        return this.f167110o.mo146537a(null, null, this);
    }
}
