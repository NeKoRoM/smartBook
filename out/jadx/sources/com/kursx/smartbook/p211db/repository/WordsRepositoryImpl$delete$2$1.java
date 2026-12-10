package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.shared.dto.WordCard;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.WordsRepositoryImpl$delete$2$1", m151441f = "WordsRepository.kt", m151442l = {102}, m151443m = "invokeSuspend")
final class WordsRepositoryImpl$delete$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108164l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordsRepositoryImpl f108165m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordCard f108166n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsRepositoryImpl$delete$2$1(WordsRepositoryImpl wordsRepositoryImpl, WordCard wordCard, Continuation continuation) {
        super(2, continuation);
        this.f108165m = wordsRepositoryImpl;
        this.f108166n = wordCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordsRepositoryImpl$delete$2$1(this.f108165m, this.f108166n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordsRepositoryImpl$delete$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108164l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordsRepositoryImpl wordsRepositoryImpl = this.f108165m;
            WordCard wordCard = this.f108166n;
            this.f108164l = 1;
            if (wordsRepositoryImpl.m101664m(wordCard, this) == objF) {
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
