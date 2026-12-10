package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.p211db.table.RecommendationEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$deleteRecommendation$1", m151441f = "DictionaryFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DictionaryFragment$deleteRecommendation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108490l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DictionaryFragment f108491m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f108492n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryFragment$deleteRecommendation$1(DictionaryFragment dictionaryFragment, int i3, Continuation continuation) {
        super(2, continuation);
        this.f108491m = dictionaryFragment;
        this.f108492n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DictionaryFragment$deleteRecommendation$1(this.f108491m, this.f108492n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionaryFragment$deleteRecommendation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f108490l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Object obj2 = this.f108491m.m102080B0().getWords().get(this.f108492n);
        Intrinsics.m151743i(obj2, "get(...)");
        this.f108491m.m102080B0().getWords().remove(this.f108492n);
        this.f108491m.m102109z0().mo102157v((RecommendationEntity) obj2);
        this.f108491m.m102080B0().notifyItemRemoved(this.f108492n);
        return Unit.f175455a;
    }
}
