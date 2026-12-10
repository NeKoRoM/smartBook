package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookiesKt", m151441f = "HttpCookies.kt", m151442l = {133}, m151443m = "cookies")
final class HttpCookiesKt$cookies$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f167270l;

    /* JADX INFO: renamed from: m */
    int f167271m;

    HttpCookiesKt$cookies$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167270l = obj;
        this.f167271m |= Integer.MIN_VALUE;
        return HttpCookiesKt.m146602c(null, null, this);
    }
}
