package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiSynonymsResponse;
import com.kursx.smartbook.server.usecase.AiSynonymsUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiSynonymsResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveSynonyms$1", m151441f = "TranslatorViewModel.kt", m151442l = {76}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveSynonyms$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiSynonymsResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121035l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121036m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121037n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121038o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121039p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveSynonyms$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f121036m = translatorViewModel;
        this.f121037n = wordTranslator;
        this.f121038o = str;
        this.f121039p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveSynonyms$1(this.f121036m, this.f121037n, this.f121038o, this.f121039p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveSynonyms$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121035l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiSynonymsUseCase aiSynonymsUseCase = this.f121036m.aiSynonyms;
            WordTranslator wordTranslator = this.f121037n;
            String str = this.f121038o;
            String str2 = this.f121039p;
            this.f121035l = 1;
            obj = aiSynonymsUseCase.mo2346z(wordTranslator, str, str2, this);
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
