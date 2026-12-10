package io.ktor.utils.p391io.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.SequentialCopyToKt", m151441f = "SequentialCopyTo.kt", m151442l = {27, 32, 40}, m151443m = "copyToSequentialImpl")
final class SequentialCopyToKt$copyToSequentialImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170220l;

    /* JADX INFO: renamed from: m */
    Object f170221m;

    /* JADX INFO: renamed from: n */
    long f170222n;

    /* JADX INFO: renamed from: o */
    long f170223o;

    /* JADX INFO: renamed from: p */
    long f170224p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f170225q;

    /* JADX INFO: renamed from: r */
    int f170226r;

    SequentialCopyToKt$copyToSequentialImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170225q = obj;
        this.f170226r |= Integer.MIN_VALUE;
        return SequentialCopyToKt.m149114b(null, null, 0L, this);
    }
}
