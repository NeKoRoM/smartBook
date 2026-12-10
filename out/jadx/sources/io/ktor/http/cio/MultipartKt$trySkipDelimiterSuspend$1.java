package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {575}, m151443m = "trySkipDelimiterSuspend")
final class MultipartKt$trySkipDelimiterSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168240l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168241m;

    /* JADX INFO: renamed from: n */
    int f168242n;

    MultipartKt$trySkipDelimiterSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168241m = obj;
        this.f168242n |= Integer.MIN_VALUE;
        return MultipartKt.m147407v(null, null, this);
    }
}
