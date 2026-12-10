package io.ktor.client.plugins;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpCallValidator", m151441f = "HttpCallValidator.kt", m151442l = {47}, m151443m = "validateResponse")
final class HttpCallValidator$validateResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f166780l;

    /* JADX INFO: renamed from: m */
    Object f166781m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166782n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCallValidator f166783o;

    /* JADX INFO: renamed from: p */
    int f166784p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidator$validateResponse$1(HttpCallValidator httpCallValidator, Continuation continuation) {
        super(continuation);
        this.f166783o = httpCallValidator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f166782n = obj;
        this.f166784p |= Integer.MIN_VALUE;
        return this.f166783o.m146300f(null, this);
    }
}
