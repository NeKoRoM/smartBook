package io.ktor.client.plugins.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCache", m151441f = "HttpCache.kt", m151442l = {278, 283}, m151443m = "findResponse")
final class HttpCache$findResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167042l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167043m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HttpCache f167044n;

    /* JADX INFO: renamed from: o */
    int f167045o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$findResponse$1(HttpCache httpCache, Continuation continuation) {
        super(continuation);
        this.f167044n = httpCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167043m = obj;
        this.f167045o |= Integer.MIN_VALUE;
        return this.f167044n.m146486j(null, null, null, null, this);
    }
}
