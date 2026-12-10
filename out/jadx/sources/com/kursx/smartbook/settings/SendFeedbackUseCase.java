package com.kursx.smartbook.settings;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.gson.Gson;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.dto.FeedbackDto;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/settings/SendFeedbackUseCase;", "", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Landroid/content/Context;", "context", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/shared/AnalyticsImpl;Landroid/content/Context;)V", "Lcom/kursx/smartbook/server/dto/FeedbackDto;", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, "Lkotlin/Result;", "", "a", "(Lcom/kursx/smartbook/server/dto/FeedbackDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/Api;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SendFeedbackUseCase {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    public SendFeedbackUseCase(Api api, AnalyticsImpl analytics, Context context) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(context, "context");
        this.api = api;
        this.analytics = analytics;
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: a */
    public final Object m106710a(FeedbackDto feedbackDto, Continuation continuation) {
        SendFeedbackUseCase$invoke$1 sendFeedbackUseCase$invoke$1;
        Object objM150685b;
        if (continuation instanceof SendFeedbackUseCase$invoke$1) {
            sendFeedbackUseCase$invoke$1 = (SendFeedbackUseCase$invoke$1) continuation;
            int i3 = sendFeedbackUseCase$invoke$1.f115470o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sendFeedbackUseCase$invoke$1.f115470o = i3 - Integer.MIN_VALUE;
            } else {
                sendFeedbackUseCase$invoke$1 = new SendFeedbackUseCase$invoke$1(this, continuation);
            }
        } else {
            sendFeedbackUseCase$invoke$1 = new SendFeedbackUseCase$invoke$1(this, continuation);
        }
        Object obj = sendFeedbackUseCase$invoke$1.f115468m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sendFeedbackUseCase$invoke$1.f115470o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                Result.Companion companion = Result.INSTANCE;
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "feedback"));
                Api api = this.api;
                sendFeedbackUseCase$invoke$1.f115467l = feedbackDto;
                sendFeedbackUseCase$invoke$1.f115470o = 1;
                if (api.m106212p(feedbackDto, sendFeedbackUseCase$invoke$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feedbackDto = (FeedbackDto) sendFeedbackUseCase$invoke$1.f115467l;
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            String strM87090v = new Gson().m87090v(feedbackDto);
            Intrinsics.m151743i(strM87090v, "toJson(...)");
            LoggerKt.m108355b(thM150688e, strM87090v);
        }
        return objM150685b;
    }
}
