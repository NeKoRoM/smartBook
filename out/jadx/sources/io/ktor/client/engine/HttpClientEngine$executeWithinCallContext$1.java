package io.ktor.client.engine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.HttpClientEngine$DefaultImpls", m151441f = "HttpClientEngine.kt", m151442l = {91, 100}, m151443m = "executeWithinCallContext")
final class HttpClientEngine$executeWithinCallContext$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166436l;

    /* JADX INFO: renamed from: m */
    Object f166437m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166438n;

    /* JADX INFO: renamed from: o */
    int f166439o;

    HttpClientEngine$executeWithinCallContext$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166438n = obj;
        this.f166439o |= Integer.MIN_VALUE;
        return HttpClientEngine.DefaultImpls.m146141e(null, null, this);
    }
}
