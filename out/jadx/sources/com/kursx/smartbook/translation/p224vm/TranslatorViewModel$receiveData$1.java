package com.kursx.smartbook.translation.p224vm;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveData$1", m151441f = "TranslatorViewModel.kt", m151442l = {40}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class TranslatorViewModel$receiveData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f120999l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f121000m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslatorViewModel f121001n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f121002o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveData$1(Function1 function1, TranslatorViewModel translatorViewModel, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.f121000m = function1;
        this.f121001n = translatorViewModel;
        this.f121002o = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final TranslatorEffect m110867k(Throwable th) {
        return new TranslatorEffect.ShowAiError(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final TranslatorEffect m110868o(Function1 function1, Object obj) {
        return new TranslatorEffect.ShowAiResponse((CharSequence) function1.invoke(obj));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslatorViewModel$receiveData$1(this.f121000m, this.f121001n, this.f121002o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslatorViewModel$receiveData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120999l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = this.f121000m;
            this.f120999l = 1;
            obj = function1.invoke(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        final Object value = ((Result) obj).getValue();
        TranslatorViewModel translatorViewModel = this.f121001n;
        final Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            translatorViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.translation.vm.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorViewModel$receiveData$1.m110867k(thM150688e);
                }
            });
        }
        TranslatorViewModel translatorViewModel2 = this.f121001n;
        final Function1 function2 = this.f121002o;
        if (Result.m150691i(value)) {
            translatorViewModel2.m108183k(new Function0() { // from class: com.kursx.smartbook.translation.vm.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorViewModel$receiveData$1.m110868o(function2, value);
                }
            });
        }
        return Unit.f175455a;
    }
}
