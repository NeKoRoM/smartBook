package io.ktor.client.statement;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.statement.HttpResponseKt", m151441f = "HttpResponse.kt", m151442l = {97}, m151443m = "bodyAsChannel")
final class HttpResponseKt$bodyAsChannel$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167542l;

    /* JADX INFO: renamed from: m */
    int f167543m;

    HttpResponseKt$bodyAsChannel$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167542l = obj;
        this.f167543m |= Integer.MIN_VALUE;
        return HttpResponseKt.m146800a(null, this);
    }
}
