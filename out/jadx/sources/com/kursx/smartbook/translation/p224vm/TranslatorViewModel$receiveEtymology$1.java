package com.kursx.smartbook.translation.p224vm;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiEtymologyResponse;
import com.kursx.smartbook.server.usecase.AiEtymologyUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiEtymologyResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveEtymology$1", m151441f = "TranslatorViewModel.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveEtymology$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiEtymologyResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121009l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121010m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121011n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121012o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121013p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f121014q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveEtymology$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, String str3, Continuation continuation) {
        super(1, continuation);
        this.f121010m = translatorViewModel;
        this.f121011n = wordTranslator;
        this.f121012o = str;
        this.f121013p = str2;
        this.f121014q = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveEtymology$1(this.f121010m, this.f121011n, this.f121012o, this.f121013p, this.f121014q, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveEtymology$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121009l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiEtymologyUseCase aiEtymologyUseCase = this.f121010m.aiEtymology;
            WordTranslator wordTranslator = this.f121011n;
            String str = this.f121012o;
            String str2 = this.f121013p;
            String str3 = this.f121014q;
            this.f121009l = 1;
            obj = aiEtymologyUseCase.mo15299w(wordTranslator, str, str2, str3, this);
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
