package io.ktor.utils.p391io;

import com.google.api.Service;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.utils.io.WriterSessionKt", m151441f = "WriterSession.kt", m151442l = {21, Service.MONITORING_FIELD_NUMBER, Service.MONITORING_FIELD_NUMBER}, m151443m = "write")
final class WriterSessionKt$write$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170083l;

    /* JADX INFO: renamed from: m */
    Object f170084m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170085n;

    /* JADX INFO: renamed from: o */
    int f170086o;

    WriterSessionKt$write$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170085n = obj;
        this.f170086o |= Integer.MIN_VALUE;
        return WriterSessionKt.m148703f(null, 0, null, this);
    }
}
