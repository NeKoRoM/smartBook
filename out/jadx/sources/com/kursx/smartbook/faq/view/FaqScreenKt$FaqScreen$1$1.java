package com.kursx.smartbook.faq.view;

import com.google.api.Service;
import com.kursx.smartbook.faq.FaqComponent;
import com.kursx.smartbook.faq.FaqStore;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.faq.view.FaqScreenKt$FaqScreen$1$1", m151441f = "FaqScreen.kt", m151442l = {Service.MONITORING_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class FaqScreenKt$FaqScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109519l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FaqComponent f109520m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f109521n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function0 f109522o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function0 f109523p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function1 f109524q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function0 f109525r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function0 f109526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaqScreenKt$FaqScreen$1$1(FaqComponent faqComponent, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function0 function4, Function0 function5, Continuation continuation) {
        super(2, continuation);
        this.f109520m = faqComponent;
        this.f109521n = function0;
        this.f109522o = function1;
        this.f109523p = function2;
        this.f109524q = function3;
        this.f109525r = function4;
        this.f109526s = function5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FaqScreenKt$FaqScreen$1$1(this.f109520m, this.f109521n, this.f109522o, this.f109523p, this.f109524q, this.f109525r, this.f109526s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FaqScreenKt$FaqScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f109519l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow labels = this.f109520m.getLabels();
            final Function0 function0 = this.f109521n;
            final Function0 function1 = this.f109522o;
            final Function0 function2 = this.f109523p;
            final Function1 function3 = this.f109524q;
            final Function0 function4 = this.f109525r;
            final Function0 function5 = this.f109526s;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.faq.view.FaqScreenKt$FaqScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(FaqStore.Effect effect, Continuation continuation) {
                    if (effect instanceof FaqStore.Effect.Close) {
                        function0.invoke();
                    } else if (effect instanceof FaqStore.Effect.ShowAbout) {
                        function1.invoke();
                    } else if (effect instanceof FaqStore.Effect.ShowSupport) {
                        function2.invoke();
                    } else if (effect instanceof FaqStore.Effect.OpenUri) {
                        function3.invoke(((FaqStore.Effect.OpenUri) effect).getUrl());
                    } else if (effect instanceof FaqStore.Effect.OpenMail) {
                        function4.invoke();
                    } else {
                        if (!(effect instanceof FaqStore.Effect.OpenTelegram)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        function5.invoke();
                    }
                    return Unit.f175455a;
                }
            };
            this.f109519l = 1;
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
