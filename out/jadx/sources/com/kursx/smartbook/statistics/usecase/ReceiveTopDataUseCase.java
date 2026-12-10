package com.kursx.smartbook.statistics.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.response.TopResponse;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.statistics.TopResponseDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/statistics/usecase/ReceiveTopDataUseCase;", "Lcom/kursx/smartbook/statistics/usecase/ReceiveTopData;", "Lcom/kursx/smartbook/server/api/Api;", "api", "", "email", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Ljava/lang/String;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Lkotlin/Result;", "Lcom/kursx/smartbook/statistics/TopResponseDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/api/Api;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "statistics_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReceiveTopDataUseCase implements ReceiveTopData {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String email;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.statistics.usecase.ReceiveTopDataUseCase$invoke$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.statistics.usecase.ReceiveTopDataUseCase", m151441f = "ReceiveTopDataUseCase.kt", m151442l = {19}, m151443m = "invoke-IoAF18A")
    static final class C157401 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f118765l;

        /* JADX INFO: renamed from: n */
        int f118767n;

        C157401(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f118765l = obj;
            this.f118767n |= Integer.MIN_VALUE;
            return ReceiveTopDataUseCase.this.invoke(this);
        }
    }

    public ReceiveTopDataUseCase(Api api, String str, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.email = str;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(Continuation continuation) {
        C157401 c157401;
        Object objM150685b;
        if (continuation instanceof C157401) {
            c157401 = (C157401) continuation;
            int i3 = c157401.f118767n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c157401.f118767n = i3 - Integer.MIN_VALUE;
            } else {
                c157401 = new C157401(continuation);
            }
        } else {
            c157401 = new C157401(continuation);
        }
        Object objM106205i = c157401.f118765l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c157401.f118767n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM106205i);
                Result.Companion companion = Result.INSTANCE;
                this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "statistics/top"));
                Api api = this.api;
                String str = this.email;
                if (str == null) {
                    throw new IllegalStateException();
                }
                c157401.f118767n = 1;
                objM106205i = api.m106205i(str, c157401);
                if (objM106205i == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM106205i);
            }
            TopResponse topResponse = (TopResponse) objM106205i;
            objM150685b = Result.m150685b(new TopResponseDto(topResponse.getTop100(), topResponse.getUserTop(), topResponse.getResults()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
