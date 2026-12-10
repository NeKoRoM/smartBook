package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiExplanationResponse;
import com.kursx.smartbook.server.usecase.AiExplanationUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiExplanationResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveExplanation$1", m151441f = "TranslatorViewModel.kt", m151442l = {97}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveExplanation$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiExplanationResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121020l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121021m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121022n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121023o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121024p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveExplanation$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f121021m = translatorViewModel;
        this.f121022n = wordTranslator;
        this.f121023o = str;
        this.f121024p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveExplanation$1(this.f121021m, this.f121022n, this.f121023o, this.f121024p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveExplanation$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121020l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiExplanationUseCase aiExplanationUseCase = this.f121021m.aiExplanation;
            WordTranslator wordTranslator = this.f121022n;
            String str = this.f121023o;
            String str2 = this.f121024p;
            this.f121020l = 1;
            obj = aiExplanationUseCase.mo2346z(wordTranslator, str, str2, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
