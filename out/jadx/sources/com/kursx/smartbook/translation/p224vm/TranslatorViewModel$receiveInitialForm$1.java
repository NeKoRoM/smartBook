package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiInitialFormResponse;
import com.kursx.smartbook.server.usecase.AiInitialFormUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiInitialFormResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveInitialForm$1", m151441f = "TranslatorViewModel.kt", m151442l = {104}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveInitialForm$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiInitialFormResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121030l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121031m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121032n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121033o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121034p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveInitialForm$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f121031m = translatorViewModel;
        this.f121032n = wordTranslator;
        this.f121033o = str;
        this.f121034p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveInitialForm$1(this.f121031m, this.f121032n, this.f121033o, this.f121034p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveInitialForm$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121030l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiInitialFormUseCase aiInitialFormUseCase = this.f121031m.aiInitialForm;
            WordTranslator wordTranslator = this.f121032n;
            String str = this.f121033o;
            String str2 = this.f121034p;
            this.f121030l = 1;
            obj = aiInitialFormUseCase.mo2346z(wordTranslator, str, str2, this);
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
