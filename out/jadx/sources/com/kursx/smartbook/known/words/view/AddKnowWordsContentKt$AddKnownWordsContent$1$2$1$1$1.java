package com.kursx.smartbook.known.words.view;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.view.AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1", m151441f = "AddKnowWordsContent.kt", m151442l = {97}, m151443m = "invokeSuspend")
final class AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110888l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f110889m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f110889m = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1(this.f110889m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AddKnowWordsContentKt$AddKnownWordsContent$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110888l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = this.f110889m;
            this.f110888l = 1;
            if (function1.invoke(this) == objF) {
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
