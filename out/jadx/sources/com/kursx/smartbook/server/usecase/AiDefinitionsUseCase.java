package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.response.AiDefinitionsResponse;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u000026\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001B!\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0096B¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/AiDefinitionsUseCase;", "Lkotlin/Function5;", "Lcom/kursx/smartbook/entities/WordTranslator;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/AiDefinitionsResponse;", "", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "translator", "word", "from", "to", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AiDefinitionsUseCase implements Function5<WordTranslator, String, String, String, Continuation<? super Result<? extends AiDefinitionsResponse>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public AiDefinitionsUseCase(TranslatorApiProvider translatorApiProvider, Preferences prefs, AnalyticsImpl analytics) {
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(analytics, "analytics");
        this.translatorApiProvider = translatorApiProvider;
        this.prefs = prefs;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo15299w(WordTranslator wordTranslator, String str, String str2, String str3, Continuation continuation) {
        AiDefinitionsUseCase$invoke$1 aiDefinitionsUseCase$invoke$1;
        Object objM150685b;
        if (continuation instanceof AiDefinitionsUseCase$invoke$1) {
            aiDefinitionsUseCase$invoke$1 = (AiDefinitionsUseCase$invoke$1) continuation;
            int i3 = aiDefinitionsUseCase$invoke$1.f115073n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiDefinitionsUseCase$invoke$1.f115073n = i3 - Integer.MIN_VALUE;
            } else {
                aiDefinitionsUseCase$invoke$1 = new AiDefinitionsUseCase$invoke$1(this, continuation);
            }
        } else {
            aiDefinitionsUseCase$invoke$1 = new AiDefinitionsUseCase$invoke$1(this, continuation);
        }
        AiDefinitionsUseCase$invoke$1 aiDefinitionsUseCase$invoke$2 = aiDefinitionsUseCase$invoke$1;
        Object objM106236p = aiDefinitionsUseCase$invoke$2.f115071l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aiDefinitionsUseCase$invoke$2.f115073n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106236p);
                Result.Companion companion = Result.INSTANCE;
                String str4 = (String) CollectionsKt.m151148u0(StringsKt.m157995O0(wordTranslator.getId(), new String[]{"-"}, false, 0, 6, null));
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "translator/" + str4 + "-definitions"));
                TranslationApi translationApiM106250l = TranslatorApiProvider.m106250l(this.translatorApiProvider, null, 1, null);
                aiDefinitionsUseCase$invoke$2.f115073n = 1;
                objM106236p = translationApiM106250l.m106236p(str4, str, str2, str3, aiDefinitionsUseCase$invoke$2);
                if (objM106236p == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM106236p);
            }
            objM150685b = Result.m150685b((AiDefinitionsResponse) objM106236p);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
