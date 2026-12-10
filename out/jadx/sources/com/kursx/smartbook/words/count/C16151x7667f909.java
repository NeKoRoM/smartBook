package com.kursx.smartbook.words.count;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.words.count.WordsCountViewModel$wordsCount$lambda$1$$inlined$awaitFirst$default$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$awaitFirst$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.words.count.WordsCountViewModel$wordsCount$lambda$1$$inlined$awaitFirst$default$1", m151441f = "WordsCountViewModel.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class C16151x7667f909 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f121649l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f121650m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f121651n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Continuation f121652o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16151x7667f909(Flow flow, Continuation continuation, Continuation continuation2) {
        super(2, continuation);
        this.f121651n = flow;
        this.f121652o = continuation2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C16151x7667f909 c16151x7667f909 = new C16151x7667f909(this.f121651n, continuation, this.f121652o);
        c16151x7667f909.f121650m = obj;
        return c16151x7667f909;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C16151x7667f909) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121649l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f121650m;
            Flow flow = this.f121651n;
            final Continuation continuation = this.f121652o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.words.count.WordsCountViewModel$wordsCount$lambda$1$$inlined$awaitFirst$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    continuation.resumeWith(Result.m150685b((BookWordsDto) obj2));
                    CoroutineScopeKt.m158412f(coroutineScope, null, 1, null);
                    return Unit.f175455a;
                }
            };
            this.f121649l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
