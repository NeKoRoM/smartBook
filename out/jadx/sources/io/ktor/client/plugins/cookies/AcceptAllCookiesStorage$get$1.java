package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", m151441f = "AcceptAllCookiesStorage.kt", m151442l = {66}, m151443m = "get")
final class AcceptAllCookiesStorage$get$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167220l;

    /* JADX INFO: renamed from: m */
    Object f167221m;

    /* JADX INFO: renamed from: n */
    Object f167222n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f167223o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AcceptAllCookiesStorage f167224p;

    /* JADX INFO: renamed from: q */
    int f167225q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AcceptAllCookiesStorage$get$1(AcceptAllCookiesStorage acceptAllCookiesStorage, Continuation continuation) {
        super(continuation);
        this.f167224p = acceptAllCookiesStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167223o = obj;
        this.f167225q |= Integer.MIN_VALUE;
        return this.f167224p.mo146581P0(null, this);
    }
}
