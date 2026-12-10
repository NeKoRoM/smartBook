package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ReadSessionKt", m151441f = "ReadSession.kt", m151442l = {123}, m151443m = "requestBufferSuspend")
final class ReadSessionKt$requestBufferSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170077l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170078m;

    /* JADX INFO: renamed from: n */
    int f170079n;

    ReadSessionKt$requestBufferSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170078m = obj;
        this.f170079n |= Integer.MIN_VALUE;
        return ReadSessionKt.m148697g(null, 0, this);
    }
}
