package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.response.AiInitialFormResponse;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u000020\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001B\u0019\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0096B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/AiInitialFormUseCase;", "Lkotlin/Function4;", "Lcom/kursx/smartbook/entities/WordTranslator;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiInitialFormResponse;", "", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "translator", "word", "language", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "c", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AiInitialFormUseCase implements Function4<WordTranslator, String, String, Continuation<? super Result<? extends AiInitialFormResponse>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public AiInitialFormUseCase(TranslatorApiProvider translatorApiProvider, AnalyticsImpl analytics) {
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(analytics, "analytics");
        this.translatorApiProvider = translatorApiProvider;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo2346z(WordTranslator wordTranslator, String str, String str2, Continuation continuation) {
        AiInitialFormUseCase$invoke$1 aiInitialFormUseCase$invoke$1;
        Object objM150685b;
        if (continuation instanceof AiInitialFormUseCase$invoke$1) {
            aiInitialFormUseCase$invoke$1 = (AiInitialFormUseCase$invoke$1) continuation;
            int i3 = aiInitialFormUseCase$invoke$1.f115115n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiInitialFormUseCase$invoke$1.f115115n = i3 - Integer.MIN_VALUE;
            } else {
                aiInitialFormUseCase$invoke$1 = new AiInitialFormUseCase$invoke$1(this, continuation);
            }
        } else {
            aiInitialFormUseCase$invoke$1 = new AiInitialFormUseCase$invoke$1(this, continuation);
        }
        Object objM106235o = aiInitialFormUseCase$invoke$1.f115113l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aiInitialFormUseCase$invoke$1.f115115n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106235o);
                Result.Companion companion = Result.INSTANCE;
                String str3 = (String) CollectionsKt.m151148u0(StringsKt.m157995O0(wordTranslator.getId(), new String[]{"-"}, false, 0, 6, null));
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "translator/" + str3 + "-initial"));
                TranslationApi translationApiM106250l = TranslatorApiProvider.m106250l(this.translatorApiProvider, null, 1, null);
                aiInitialFormUseCase$invoke$1.f115115n = 1;
                objM106235o = translationApiM106250l.m106235o(str3, str, str2, aiInitialFormUseCase$invoke$1);
                if (objM106235o == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM106235o);
            }
            objM150685b = Result.m150685b((AiInitialFormResponse) objM106235o);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
