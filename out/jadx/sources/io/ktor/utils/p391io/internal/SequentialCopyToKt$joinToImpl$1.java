package io.ktor.utils.p391io.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.SequentialCopyToKt", m151441f = "SequentialCopyTo.kt", m151442l = {8}, m151443m = "joinToImpl")
final class SequentialCopyToKt$joinToImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170232l;

    /* JADX INFO: renamed from: m */
    boolean f170233m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170234n;

    /* JADX INFO: renamed from: o */
    int f170235o;

    SequentialCopyToKt$joinToImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170234n = obj;
        this.f170235o |= Integer.MIN_VALUE;
        return SequentialCopyToKt.m149116d(null, null, false, this);
    }
}
