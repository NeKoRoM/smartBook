package com.kursx.smartbook.load;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/load/BookLoadedInformerUseCase;", "Lcom/kursx/smartbook/load/BookLoadedInformer;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", "title", "", "f", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/api/Api;", "c", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookLoadedInformerUseCase implements BookLoadedInformer {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.load.BookLoadedInformerUseCase$invoke$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.load.BookLoadedInformerUseCase$invoke$1", m151441f = "BookLoadedInformer.kt", m151442l = {26}, m151443m = "invokeSuspend")
    static final class C149431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111006l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f111008n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149431(String str, Continuation continuation) {
            super(2, continuation);
            this.f111008n = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BookLoadedInformerUseCase.this.new C149431(this.f111008n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149431) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f111006l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    BookLoadedInformerUseCase.this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "books/loaded"));
                    Api api = BookLoadedInformerUseCase.this.api;
                    String str = "{\"titleInfo\": {\"bookTitle\": \"" + this.f111008n + "\"}}";
                    this.f111006l = 1;
                    if (api.m106210n(str, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (HttpException e4) {
                LoggerKt.m108356c(new SmartBookHttpException(e4, this.f111008n), null, 2, null);
            }
            return Unit.f175455a;
        }
    }

    public BookLoadedInformerUseCase(Api api, CoroutineScope applicationScope, AnalyticsImpl analytics) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(analytics, "analytics");
        this.api = api;
        this.applicationScope = applicationScope;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: f */
    public void m103935f(String title) {
        Intrinsics.m151744j(title, "title");
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new C149431(title, null), 3, null);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m103935f((String) obj);
        return Unit.f175455a;
    }
}
