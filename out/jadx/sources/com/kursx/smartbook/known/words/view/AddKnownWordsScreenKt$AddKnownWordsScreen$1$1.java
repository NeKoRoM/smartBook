package com.kursx.smartbook.known.words.view;

import com.google.protobuf.DescriptorProtos;
import com.kursx.smartbook.known.words.add.AddKnownWordsStore;
import com.kursx.smartbook.known.words.component.AddKnownWordsComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.view.AddKnownWordsScreenKt$AddKnownWordsScreen$1$1", m151441f = "AddKnownWordsScreen.kt", m151442l = {DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "invokeSuspend")
final class AddKnownWordsScreenKt$AddKnownWordsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110890l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AddKnownWordsComponent f110891m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(AddKnownWordsComponent addKnownWordsComponent, Continuation continuation) {
        super(2, continuation);
        this.f110891m = addKnownWordsComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddKnownWordsScreenKt$AddKnownWordsScreen$1$1(this.f110891m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AddKnownWordsScreenKt$AddKnownWordsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110890l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow labels = this.f110891m.getLabels();
            final AddKnownWordsComponent addKnownWordsComponent = this.f110891m;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.known.words.view.AddKnownWordsScreenKt$AddKnownWordsScreen$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AddKnownWordsStore.Label label, Continuation continuation) {
                    if (!(label instanceof AddKnownWordsStore.Label.RefreshWords)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    addKnownWordsComponent.m103774i(new AddKnownWordsComponent.Output.RefreshWords(((AddKnownWordsStore.Label.RefreshWords) label).getDirection().getFrom()));
                    return Unit.f175455a;
                }
            };
            this.f110890l = 1;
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
