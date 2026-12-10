package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.WriterSessionKt", m151441f = "WriterSession.kt", m151442l = {80}, m151443m = "completeWritingFallback")
final class WriterSessionKt$completeWritingFallback$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170080l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170081m;

    /* JADX INFO: renamed from: n */
    int f170082n;

    WriterSessionKt$completeWritingFallback$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170081m = obj;
        this.f170082n |= Integer.MIN_VALUE;
        return WriterSessionKt.m148701d(null, null, this);
    }
}
