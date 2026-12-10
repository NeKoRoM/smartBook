package io.ktor.client.plugins.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCache", m151441f = "HttpCache.kt", m151442l = {295, 295}, m151443m = "findResponse")
final class HttpCache$findResponse$4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167046l;

    /* JADX INFO: renamed from: m */
    Object f167047m;

    /* JADX INFO: renamed from: n */
    Object f167048n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167049o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpCache f167050p;

    /* JADX INFO: renamed from: q */
    int f167051q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$findResponse$4(HttpCache httpCache, Continuation continuation) {
        super(continuation);
        this.f167050p = httpCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167049o = obj;
        this.f167051q |= Integer.MIN_VALUE;
        return this.f167050p.m146487k(null, null, this);
    }
}
