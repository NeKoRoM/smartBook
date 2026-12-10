package com.kursx.smartbook.translation.p224vm;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiExamplesResponse;
import com.kursx.smartbook.server.usecase.AiExamplesUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiExamplesResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveExamples$1", m151441f = "TranslatorViewModel.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveExamples$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiExamplesResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121015l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121016m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121017n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121018o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121019p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveExamples$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.f121016m = translatorViewModel;
        this.f121017n = wordTranslator;
        this.f121018o = str;
        this.f121019p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveExamples$1(this.f121016m, this.f121017n, this.f121018o, this.f121019p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveExamples$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121015l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiExamplesUseCase aiExamplesUseCase = this.f121016m.aiExamples;
            WordTranslator wordTranslator = this.f121017n;
            String str = this.f121018o;
            String str2 = this.f121019p;
            this.f121015l = 1;
            obj = aiExamplesUseCase.mo2346z(wordTranslator, str, str2, this);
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
