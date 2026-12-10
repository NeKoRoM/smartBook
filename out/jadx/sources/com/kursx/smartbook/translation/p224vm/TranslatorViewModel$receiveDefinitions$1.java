package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiDefinitionsResponse;
import com.kursx.smartbook.server.usecase.AiDefinitionsUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiDefinitionsResponse;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.vm.TranslatorViewModel$receiveDefinitions$1", m151441f = "TranslatorViewModel.kt", m151442l = {48}, m151443m = "invokeSuspend")
final class TranslatorViewModel$receiveDefinitions$1 extends SuspendLambda implements Function1<Continuation<? super Result<? extends AiDefinitionsResponse>>, Object> {

    /* JADX INFO: renamed from: l */
    int f121003l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslatorViewModel f121004m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordTranslator f121005n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f121006o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f121007p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f121008q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslatorViewModel$receiveDefinitions$1(TranslatorViewModel translatorViewModel, WordTranslator wordTranslator, String str, String str2, String str3, Continuation continuation) {
        super(1, continuation);
        this.f121004m = translatorViewModel;
        this.f121005n = wordTranslator;
        this.f121006o = str;
        this.f121007p = str2;
        this.f121008q = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TranslatorViewModel$receiveDefinitions$1(this.f121004m, this.f121005n, this.f121006o, this.f121007p, this.f121008q, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TranslatorViewModel$receiveDefinitions$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121003l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AiDefinitionsUseCase aiDefinitionsUseCase = this.f121004m.aiDefinitions;
            WordTranslator wordTranslator = this.f121005n;
            String str = this.f121006o;
            String str2 = this.f121007p;
            String str3 = this.f121008q;
            this.f121003l = 1;
            obj = aiDefinitionsUseCase.mo15299w(wordTranslator, str, str2, str3, this);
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
