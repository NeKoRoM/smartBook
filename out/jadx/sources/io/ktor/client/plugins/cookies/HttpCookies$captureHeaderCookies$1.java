package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookies", m151441f = "HttpCookies.kt", m151442l = {50}, m151443m = "captureHeaderCookies$ktor_client_core")
final class HttpCookies$captureHeaderCookies$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167243l;

    /* JADX INFO: renamed from: m */
    Object f167244m;

    /* JADX INFO: renamed from: n */
    Object f167245n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167246o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpCookies f167247p;

    /* JADX INFO: renamed from: q */
    int f167248q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$captureHeaderCookies$1(HttpCookies httpCookies, Continuation continuation) {
        super(continuation);
        this.f167247p = httpCookies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167246o = obj;
        this.f167248q |= Integer.MIN_VALUE;
        return this.f167247p.m146591d(null, this);
    }
}
