package io.ktor.util.pipeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.pipeline.DebugPipelineContext", m151441f = "DebugPipelineContext.kt", m151442l = {80}, m151443m = "proceedLoop")
final class DebugPipelineContext$proceedLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169365l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f169366m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DebugPipelineContext f169367n;

    /* JADX INFO: renamed from: o */
    int f169368o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DebugPipelineContext$proceedLoop$1(DebugPipelineContext debugPipelineContext, Continuation continuation) {
        super(continuation);
        this.f169367n = debugPipelineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169366m = obj;
        this.f169368o |= Integer.MIN_VALUE;
        return this.f169367n.m148228i(this);
    }
}
