package io.ktor.util.pipeline;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u0010\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "TSubject", "", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "subject"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 176)
@DebugMetadata(m151440c = "io.ktor.util.pipeline.PipelineKt$intercept$1", m151441f = "Pipeline.kt", m151442l = {494}, m151443m = "invokeSuspend")
public final class PipelineKt$intercept$1 extends SuspendLambda implements Function3<PipelineContext<? extends Object, Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169386l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f169387m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169388n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f169389o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineKt$intercept$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.f169389o = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        PipelineKt$intercept$1 pipelineKt$intercept$1 = new PipelineKt$intercept$1(this.f169389o, continuation);
        pipelineKt$intercept$1.f169387m = pipelineContext;
        pipelineKt$intercept$1.f169388n = obj;
        return pipelineKt$intercept$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169386l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.f169387m;
            Object obj2 = this.f169388n;
            Intrinsics.m151750p(3, "TSubject");
            if (!(obj2 instanceof Object)) {
                return Unit.f175455a;
            }
            if (!(pipelineContext instanceof PipelineContext)) {
                pipelineContext = null;
            }
            if (pipelineContext != null) {
                Function3 function3 = this.f169389o;
                this.f169387m = null;
                this.f169386l = 1;
                if (function3.invoke(pipelineContext, obj2, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
