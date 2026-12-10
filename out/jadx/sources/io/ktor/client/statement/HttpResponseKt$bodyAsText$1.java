package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.HttpResponseKt", m151441f = "HttpResponse.kt", m151442l = {97}, m151443m = "bodyAsText")
final class HttpResponseKt$bodyAsText$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167544l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f167545m;

    /* JADX INFO: renamed from: n */
    int f167546n;

    HttpResponseKt$bodyAsText$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167545m = obj;
        this.f167546n |= Integer.MIN_VALUE;
        return HttpResponseKt.m146801b(null, null, this);
    }
}
