package com.kursx.smartbook.trial.view;

import com.google.protobuf.DescriptorProtos;
import com.kursx.smartbook.trial.TrialComponent;
import com.kursx.smartbook.trial.TrialStore;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.trial.view.TrialScreenKt$TrialScreen$1$1", m151441f = "TrialScreen.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class TrialScreenKt$TrialScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f121176l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TrialComponent f121177m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f121178n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f121179o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function0 f121180p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TrialScreenKt$TrialScreen$1$1(TrialComponent trialComponent, Function0 function0, Function1 function1, Function0 function2, Continuation continuation) {
        super(2, continuation);
        this.f121177m = trialComponent;
        this.f121178n = function0;
        this.f121179o = function1;
        this.f121180p = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TrialScreenKt$TrialScreen$1$1(this.f121177m, this.f121178n, this.f121179o, this.f121180p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TrialScreenKt$TrialScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121176l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow labels = this.f121177m.getLabels();
            final Function0 function0 = this.f121178n;
            final Function1 function1 = this.f121179o;
            final Function0 function2 = this.f121180p;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.trial.view.TrialScreenKt$TrialScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(TrialStore.Effect effect, Continuation continuation) {
                    if (effect instanceof TrialStore.Effect.Close) {
                        function0.invoke();
                    } else if (effect instanceof TrialStore.Effect.ShowMessage) {
                        function1.invoke(((TrialStore.Effect.ShowMessage) effect).getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String());
                    } else {
                        if (!(effect instanceof TrialStore.Effect.ShowStore)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        function2.invoke();
                    }
                    return Unit.f175455a;
                }
            };
            this.f121176l = 1;
            if (labels.collect(flowCollector, this) == objF) {
                return objF;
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
