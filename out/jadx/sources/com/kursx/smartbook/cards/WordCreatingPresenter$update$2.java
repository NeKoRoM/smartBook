package com.kursx.smartbook.cards;

import com.kursx.smartbook.shared.dto.WordCard;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingPresenter$update$2", m151441f = "WordCreatingPresenter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WordCreatingPresenter$update$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f106540l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingPresenter f106541m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordCard f106542n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingPresenter$update$2(WordCreatingPresenter wordCreatingPresenter, WordCard wordCard, Continuation continuation) {
        super(2, continuation);
        this.f106541m = wordCreatingPresenter;
        this.f106542n = wordCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingPresenter$update$2(this.f106541m, this.f106542n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCreatingPresenter$update$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106540l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151433a(this.f106541m.wordsRepository.mo101653b(this.f106542n));
    }
}
