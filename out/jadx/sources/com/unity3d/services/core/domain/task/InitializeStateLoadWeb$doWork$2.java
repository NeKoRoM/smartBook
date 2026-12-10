package com.unity3d.services.core.domain.task;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.extensions.TaskExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$LoadWebResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2", m151441f = "InitializeStateLoadWeb.kt", m151442l = {46, 64, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class InitializeStateLoadWeb$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends InitializeStateLoadWeb.LoadWebResult>>, Object> {
    final /* synthetic */ InitializeStateLoadWeb.Params $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeStateLoadWeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InitializeStateLoadWeb$doWork$2(InitializeStateLoadWeb.Params params, InitializeStateLoadWeb initializeStateLoadWeb, Continuation<? super InitializeStateLoadWeb$doWork$2> continuation) {
        super(2, continuation);
        this.$params = params;
        this.this$0 = initializeStateLoadWeb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InitializeStateLoadWeb$doWork$2 initializeStateLoadWeb$doWork$2 = new InitializeStateLoadWeb$doWork$2(this.$params, this.this$0, continuation);
        initializeStateLoadWeb$doWork$2.L$0 = obj;
        return initializeStateLoadWeb$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<InitializeStateLoadWeb.LoadWebResult>> continuation) {
        return ((InitializeStateLoadWeb$doWork$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x016e A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0190 A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01da A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0204  */
    /* JADX WARN: Code duplicated, block: B:73:0x0209  */
    /* JADX WARN: Code duplicated, block: B:75:0x020f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.unity3d.services.core.network.model.HttpRequest] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM150685b;
        Object objM150685b2;
        ?? r2;
        Object objM158288g;
        Throwable thM150688e;
        InitializeStateLoadWeb.Params params;
        String string;
        String webViewHash;
        HttpRequest httpRequest;
        HttpRequest httpRequest2;
        InitializeStateLoadWeb initializeStateLoadWeb;
        Object objWithRetry;
        Object objM150685b3;
        HttpRequest httpRequest3;
        Object objMo168457invokegIAlus;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.label;
        ?? r3 = 1;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        httpRequest2 = (HttpRequest) this.L$3;
                        initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$2;
                        params = (InitializeStateLoadWeb.Params) this.L$1;
                        try {
                            ResultKt.m150695b(obj);
                            objWithRetry = obj;
                            httpRequest2 = httpRequest2;
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion = Result.INSTANCE;
                            objM150685b3 = Result.m150685b(ResultKt.m150694a(th));
                            httpRequest3 = httpRequest2;
                        }
                    } else if (i3 == 2) {
                        HttpRequest httpRequest4 = (HttpRequest) this.L$2;
                        initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$1;
                        params = (InitializeStateLoadWeb.Params) this.L$0;
                        ResultKt.m150695b(obj);
                        objMo168457invokegIAlus = ((Result) obj).getValue();
                        r3 = httpRequest4;
                        objM150685b2 = Result.m150685b(Result.m150684a(objMo168457invokegIAlus));
                        r2 = r3;
                        if (Result.m150691i(objM150685b2)) {
                            throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                        }
                        CoroutineDispatcher io2 = initializeStateLoadWeb.dispatchers.getIo();
                        InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$1 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r2, null);
                        this.L$0 = params;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 3;
                        objM158288g = BuildersKt.m158288g(io2, initializeStateLoadWeb$doWork$2$1$webViewData$1, this);
                        if (objM158288g == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InitializeStateLoadWeb.Params params2 = (InitializeStateLoadWeb.Params) this.L$0;
                        ResultKt.m150695b(obj);
                        params = params2;
                        objM158288g = obj;
                    }
                    string = (String) objM158288g;
                    webViewHash = params.getConfig().getWebViewHash();
                    if (webViewHash != null && !Intrinsics.m151739e(Utilities.Sha256(string), webViewHash)) {
                        throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
                    }
                    if (webViewHash != null) {
                        Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
                    }
                    objM150685b = Result.m150685b(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
                    if (Result.m150691i(objM150685b)) {
                        objM150685b = Result.m150685b(objM150685b);
                    } else {
                        thM150688e = Result.m150688e(objM150685b);
                        if (thM150688e != null) {
                            objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
                        }
                    }
                    return Result.m150684a(objM150685b);
                }
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                InitializeStateLoadWeb.Params params3 = this.$params;
                InitializeStateLoadWeb initializeStateLoadWeb2 = this.this$0;
                Result.Companion companion2 = Result.INSTANCE;
                DeviceLog.info("Unity Ads init: loading webapp from " + params3.getConfig().getWebViewUrl());
                String webViewUrl = params3.getConfig().getWebViewUrl();
                Intrinsics.m151743i(webViewUrl, "params.config.webViewUrl");
                HttpRequest httpRequest5 = new HttpRequest(webViewUrl, null, RequestType.GET, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 131066, null);
                try {
                    int maxRetries = params3.getConfig().getMaxRetries();
                    double retryScalingFactor = params3.getConfig().getRetryScalingFactor();
                    long retryDelay = params3.getConfig().getRetryDelay();
                    InitializationException initializationException = new InitializationException(ErrorState.NetworkWebviewRequest, new Exception(), params3.getConfig());
                    InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 = new InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1(initializeStateLoadWeb2, httpRequest5, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = params3;
                    this.L$2 = initializeStateLoadWeb2;
                    this.L$3 = httpRequest5;
                    this.label = 1;
                    httpRequest = httpRequest5;
                    try {
                        objWithRetry = TaskExtensionsKt.withRetry(retryDelay, maxRetries, retryScalingFactor, initializationException, initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1, this);
                        if (objWithRetry == objF) {
                            return objF;
                        }
                        httpRequest2 = httpRequest;
                        params = params3;
                        initializeStateLoadWeb = initializeStateLoadWeb2;
                    } catch (Throwable th2) {
                        th = th2;
                        httpRequest2 = httpRequest;
                        params = params3;
                        initializeStateLoadWeb = initializeStateLoadWeb2;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM150685b3 = Result.m150685b(ResultKt.m150694a(th));
                        httpRequest3 = httpRequest2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpRequest = httpRequest5;
                }
                objM150685b3 = Result.m150685b((HttpResponse) objWithRetry);
                httpRequest3 = httpRequest2;
                if (Result.m150690g(objM150685b3)) {
                    InitializeStateNetworkError initializeStateNetworkError = initializeStateLoadWeb.initializeStateNetworkError;
                    InitializeStateNetworkError.Params params4 = new InitializeStateNetworkError.Params(params.getConfig());
                    this.L$0 = params;
                    this.L$1 = initializeStateLoadWeb;
                    this.L$2 = httpRequest3;
                    this.L$3 = null;
                    this.label = 2;
                    objMo168457invokegIAlus = initializeStateNetworkError.mo168457invokegIAlus(params4, this);
                    r3 = httpRequest3;
                    if (objMo168457invokegIAlus == objF) {
                        return objF;
                    }
                    objM150685b2 = Result.m150685b(Result.m150684a(objMo168457invokegIAlus));
                    r2 = r3;
                    if (Result.m150691i(objM150685b2)) {
                        throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                    }
                    CoroutineDispatcher io3 = initializeStateLoadWeb.dispatchers.getIo();
                    InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$2 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r2, null);
                    this.L$0 = params;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objM158288g = BuildersKt.m158288g(io3, initializeStateLoadWeb$doWork$2$1$webViewData$2, this);
                    if (objM158288g == objF) {
                        return objF;
                    }
                    string = (String) objM158288g;
                } else {
                    ResultKt.m150695b(objM150685b3);
                    string = ((HttpResponse) objM150685b3).getBody().toString();
                }
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM150685b2 = Result.m150685b(ResultKt.m150694a(th4));
                r2 = r3;
            }
            webViewHash = params.getConfig().getWebViewHash();
            if (webViewHash != null) {
                throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
            }
            if (webViewHash != null) {
                Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
            }
            objM150685b = Result.m150685b(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th5) {
            Result.Companion companion5 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th5));
        }
        if (Result.m150691i(objM150685b)) {
            objM150685b = Result.m150685b(objM150685b);
        } else {
            thM150688e = Result.m150688e(objM150685b);
            if (thM150688e != null) {
                objM150685b = Result.m150685b(ResultKt.m150694a(thM150688e));
            }
        }
        return Result.m150684a(objM150685b);
    }
}
