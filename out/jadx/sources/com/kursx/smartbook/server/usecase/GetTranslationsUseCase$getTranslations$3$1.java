package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.GetTranslationsUseCase$getTranslations$3$1", m151441f = "GetTranslationsUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class GetTranslationsUseCase$getTranslations$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115162l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ GetTranslationsUseCase f115163m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f115164n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f115165o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetTranslationsUseCase$getTranslations$3$1(GetTranslationsUseCase getTranslationsUseCase, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f115163m = getTranslationsUseCase;
        this.f115164n = str;
        this.f115165o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GetTranslationsUseCase$getTranslations$3$1(this.f115163m, this.f115164n, this.f115165o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GetTranslationsUseCase$getTranslations$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strString;
        IntrinsicsKt.m151432f();
        if (this.f115162l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            Response responseExecute = TranslatorApiProvider.m106250l(this.f115163m.translatorApiProvider, null, 1, null).m106237q(this.f115164n, this.f115165o, this.f115163m.prefs.m104959v()).execute();
            int iM165519b = responseExecute.m165519b();
            ResponseBody responseBodyM165520d = responseExecute.m165520d();
            if (responseBodyM165520d == null || (strString = responseBodyM165520d.string()) == null) {
                ResponseBody responseBody = (ResponseBody) responseExecute.m165518a();
                strString = responseBody != null ? responseBody.string() : null;
            }
            String str = iM165519b + ": " + strString;
            if (!StringsKt.m157971R(str, "231", false, 2, null) && !Intrinsics.m151739e(str, "200: [{\"word\":\"Warning\",\"translator\":\"text\",\"translation\":{\"text\":[\"You have to log in. This can be done on the Settings screen\"]}}]")) {
                LoggerKt.m108356c(new IllegalStateException(str), null, 2, null);
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (HttpException e4) {
            LoggerKt.m108356c(new SmartBookHttpException(e4, "GetTranslationsUseCase IllegalStateException"), null, 2, null);
        }
        return Unit.f175455a;
    }
}
