package io.ktor.client.call;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.call.HttpClientCall", m151441f = "HttpClientCall.kt", m151442l = {85, 88}, m151443m = "bodyNullable")
final class HttpClientCall$bodyNullable$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166402l;

    /* JADX INFO: renamed from: m */
    Object f166403m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166404n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpClientCall f166405o;

    /* JADX INFO: renamed from: p */
    int f166406p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClientCall$bodyNullable$1(HttpClientCall httpClientCall, Continuation continuation) {
        super(continuation);
        this.f166405o = httpClientCall;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166404n = obj;
        this.f166406p |= Integer.MIN_VALUE;
        return this.f166405o.m146106b(null, this);
    }
}
