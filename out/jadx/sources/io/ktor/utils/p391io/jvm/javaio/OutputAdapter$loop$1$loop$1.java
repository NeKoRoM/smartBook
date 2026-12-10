package io.ktor.utils.p391io.jvm.javaio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.OutputAdapter$loop$1", m151441f = "Blocking.kt", m151442l = {319, 94}, m151443m = "loop")
final class OutputAdapter$loop$1$loop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170277l;

    /* JADX INFO: renamed from: m */
    Object f170278m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170279n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ OutputAdapter$loop$1 f170280o;

    /* JADX INFO: renamed from: p */
    int f170281p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutputAdapter$loop$1$loop$1(OutputAdapter$loop$1 outputAdapter$loop$1, Continuation continuation) {
        super(continuation);
        this.f170280o = outputAdapter$loop$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170279n = obj;
        this.f170281p |= Integer.MIN_VALUE;
        return this.f170280o.mo149141j(this);
    }
}
