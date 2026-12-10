package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookies", m151441f = "HttpCookies.kt", m151442l = {36, 37}, m151443m = "get")
final class HttpCookies$get$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167249l;

    /* JADX INFO: renamed from: m */
    Object f167250m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167251n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCookies f167252o;

    /* JADX INFO: renamed from: p */
    int f167253p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$get$1(HttpCookies httpCookies, Continuation continuation) {
        super(continuation);
        this.f167252o = httpCookies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167251n = obj;
        this.f167253p |= Integer.MIN_VALUE;
        return this.f167252o.m146590P0(null, this);
    }
}
