package io.ktor.client.plugins.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.AcceptAllCookiesStorage", m151441f = "AcceptAllCookiesStorage.kt", m151442l = {66}, m151443m = "addCookie")
final class AcceptAllCookiesStorage$addCookie$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167210l;

    /* JADX INFO: renamed from: m */
    Object f167211m;

    /* JADX INFO: renamed from: n */
    Object f167212n;

    /* JADX INFO: renamed from: o */
    Object f167213o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167214p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ AcceptAllCookiesStorage f167215q;

    /* JADX INFO: renamed from: r */
    int f167216r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AcceptAllCookiesStorage$addCookie$1(AcceptAllCookiesStorage acceptAllCookiesStorage, Continuation continuation) {
        super(continuation);
        this.f167215q = acceptAllCookiesStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167214p = obj;
        this.f167216r |= Integer.MIN_VALUE;
        return this.f167215q.mo146582S1(null, null, this);
    }
}
