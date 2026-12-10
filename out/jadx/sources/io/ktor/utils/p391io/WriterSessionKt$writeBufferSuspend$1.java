package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.WriterSessionKt", m151441f = "WriterSession.kt", m151442l = {90}, m151443m = "writeBufferSuspend")
final class WriterSessionKt$writeBufferSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170087l;

    /* JADX INFO: renamed from: m */
    int f170088m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170089n;

    /* JADX INFO: renamed from: o */
    int f170090o;

    WriterSessionKt$writeBufferSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170089n = obj;
        this.f170090o |= Integer.MIN_VALUE;
        return WriterSessionKt.m148705h(null, 0, this);
    }
}
