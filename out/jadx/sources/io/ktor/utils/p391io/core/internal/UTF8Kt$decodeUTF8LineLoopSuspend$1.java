package io.ktor.utils.p391io.core.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.core.internal.UTF8Kt", m151441f = "UTF8.kt", m151442l = {36}, m151443m = "decodeUTF8LineLoopSuspend")
final class UTF8Kt$decodeUTF8LineLoopSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170158l;

    /* JADX INFO: renamed from: m */
    Object f170159m;

    /* JADX INFO: renamed from: n */
    Object f170160n;

    /* JADX INFO: renamed from: o */
    Object f170161o;

    /* JADX INFO: renamed from: p */
    Object f170162p;

    /* JADX INFO: renamed from: q */
    Object f170163q;

    /* JADX INFO: renamed from: r */
    Object f170164r;

    /* JADX INFO: renamed from: s */
    int f170165s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f170166t;

    /* JADX INFO: renamed from: u */
    int f170167u;

    UTF8Kt$decodeUTF8LineLoopSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170166t = obj;
        this.f170167u |= Integer.MIN_VALUE;
        return UTF8Kt.m149018b(null, 0, null, null, this);
    }
}
