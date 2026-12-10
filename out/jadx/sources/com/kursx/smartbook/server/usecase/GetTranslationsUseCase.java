package com.kursx.smartbook.server.usecase;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f0\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/server/usecase/GetTranslationsUseCase;", "", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", "translatorApiProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/TranslatorApiProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", "text", "from", "Lkotlin/Result;", "", "", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/server/api/TranslatorApiProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GetTranslationsUseCase {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TranslatorApiProvider translatorApiProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public GetTranslationsUseCase(TranslatorApiProvider translatorApiProvider, Preferences prefs, AnalyticsImpl analytics) {
        Intrinsics.m151744j(translatorApiProvider, "translatorApiProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(analytics, "analytics");
        this.translatorApiProvider = translatorApiProvider;
        this.prefs = prefs;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: c */
    public final Object m106575c(String str, String str2, Continuation continuation) {
        GetTranslationsUseCase$getTranslations$1 getTranslationsUseCase$getTranslations$1;
        GetTranslationsUseCase getTranslationsUseCase;
        Object objM150685b;
        if (continuation instanceof GetTranslationsUseCase$getTranslations$1) {
            getTranslationsUseCase$getTranslations$1 = (GetTranslationsUseCase$getTranslations$1) continuation;
            int i3 = getTranslationsUseCase$getTranslations$1.f115161q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                getTranslationsUseCase$getTranslations$1.f115161q = i3 - Integer.MIN_VALUE;
            } else {
                getTranslationsUseCase$getTranslations$1 = new GetTranslationsUseCase$getTranslations$1(this, continuation);
            }
        } else {
            getTranslationsUseCase$getTranslations$1 = new GetTranslationsUseCase$getTranslations$1(this, continuation);
        }
        Object objM106238r = getTranslationsUseCase$getTranslations$1.f115159o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = getTranslationsUseCase$getTranslations$1.f115161q;
        if (i4 == 0) {
            ResultKt.m150695b(objM106238r);
            try {
                Result.Companion companion = Result.INSTANCE;
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "translator/translations"));
                TranslationApi translationApiM106250l = TranslatorApiProvider.m106250l(this.translatorApiProvider, null, 1, null);
                String strM104959v = this.prefs.m104959v();
                getTranslationsUseCase$getTranslations$1.f115156l = this;
                getTranslationsUseCase$getTranslations$1.f115157m = str;
                getTranslationsUseCase$getTranslations$1.f115158n = str2;
                getTranslationsUseCase$getTranslations$1.f115161q = 1;
                objM106238r = translationApiM106250l.m106238r(str, str2, strM104959v, getTranslationsUseCase$getTranslations$1);
                if (objM106238r == objF) {
                    return objF;
                }
                getTranslationsUseCase = this;
            } catch (Throwable th) {
                th = th;
                getTranslationsUseCase = this;
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = getTranslationsUseCase$getTranslations$1.f115156l;
                ResultKt.m150695b(objM106238r);
                return obj;
            }
            str2 = (String) getTranslationsUseCase$getTranslations$1.f115158n;
            str = (String) getTranslationsUseCase$getTranslations$1.f115157m;
            getTranslationsUseCase = (GetTranslationsUseCase) getTranslationsUseCase$getTranslations$1.f115156l;
            try {
                ResultKt.m150695b(objM106238r);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion3 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
        }
        objM150685b = Result.m150685b((Map) objM106238r);
        String str3 = str2;
        String str4 = str;
        Object obj2 = objM150685b;
        Throwable thM150688e = Result.m150688e(obj2);
        if (thM150688e == null || !(thM150688e instanceof IllegalStateException)) {
            return obj2;
        }
        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
        GetTranslationsUseCase$getTranslations$3$1 getTranslationsUseCase$getTranslations$3$1 = new GetTranslationsUseCase$getTranslations$3$1(getTranslationsUseCase, str4, str3, null);
        getTranslationsUseCase$getTranslations$1.f115156l = obj2;
        getTranslationsUseCase$getTranslations$1.f115157m = null;
        getTranslationsUseCase$getTranslations$1.f115158n = null;
        getTranslationsUseCase$getTranslations$1.f115161q = 2;
        return BuildersKt.m158288g(coroutineDispatcherM158454b, getTranslationsUseCase$getTranslations$3$1, getTranslationsUseCase$getTranslations$1) == objF ? objF : obj2;
    }
}
