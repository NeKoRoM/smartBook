package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookies", m151441f = "HttpCookies.kt", m151442l = {69}, m151443m = "saveCookiesFrom$ktor_client_core")
final class HttpCookies$saveCookiesFrom$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167258l;

    /* JADX INFO: renamed from: m */
    Object f167259m;

    /* JADX INFO: renamed from: n */
    Object f167260n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167261o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpCookies f167262p;

    /* JADX INFO: renamed from: q */
    int f167263q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$saveCookiesFrom$1(HttpCookies httpCookies, Continuation continuation) {
        super(continuation);
        this.f167262p = httpCookies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167261o = obj;
        this.f167263q |= Integer.MIN_VALUE;
        return this.f167262p.m146592e(null, this);
    }
}
