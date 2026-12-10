package io.ktor.client.plugins.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCache", m151441f = "HttpCache.kt", m151442l = {265, 267}, m151443m = "findAndRefresh")
final class HttpCache$findAndRefresh$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167035l;

    /* JADX INFO: renamed from: m */
    Object f167036m;

    /* JADX INFO: renamed from: n */
    Object f167037n;

    /* JADX INFO: renamed from: o */
    Object f167038o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167039p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ HttpCache f167040q;

    /* JADX INFO: renamed from: r */
    int f167041r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$findAndRefresh$1(HttpCache httpCache, Continuation continuation) {
        super(continuation);
        this.f167040q = httpCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167039p = obj;
        this.f167041r |= Integer.MIN_VALUE;
        return this.f167040q.m146485i(null, null, this);
    }
}
