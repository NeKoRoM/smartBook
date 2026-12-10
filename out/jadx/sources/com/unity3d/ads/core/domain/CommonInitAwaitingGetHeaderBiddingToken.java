package com.unity3d.ads.core.domain;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.core.misc.Utilities;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0011\u0010&\u001a\u00020'H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010(J\u001b\u0010)\u001a\u00020'2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0002J\b\u0010/\u001a\u00020'H\u0002J\u0010\u00100\u001a\u00020'2\u0006\u00101\u001a\u00020-H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u00020\"ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/GetAsyncHeaderBiddingToken;", "getHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getInitializationState", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "awaitInitialization", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "(Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/domain/AwaitInitialization;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "getAwaitInitialization", "()Lcom/unity3d/ads/core/domain/AwaitInitialization;", "didAwaitInit", "", "getGetHeaderBiddingToken", "()Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "getGetInitializationState", "()Lcom/unity3d/ads/core/domain/GetInitializationState;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ads/IUnityAdsTokenListener;", "getListener", "()Lcom/unity3d/ads/IUnityAdsTokenListener;", "setListener", "(Lcom/unity3d/ads/IUnityAdsTokenListener;)V", "getSendDiagnosticEvent", "()Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getSessionRepository", "()Lcom/unity3d/ads/core/data/repository/SessionRepository;", "startState", "Lcom/unity3d/ads/core/data/model/InitializationState;", "startTime", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "getStartTime-z9LOYto", "()J", "J", "fetchToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "(Lcom/unity3d/ads/IUnityAdsTokenListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenFailure", "reason", "", "reasonDebug", "tokenStart", "tokenSuccess", "token", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CommonInitAwaitingGetHeaderBiddingToken implements GetAsyncHeaderBiddingToken {

    @NotNull
    private final AwaitInitialization awaitInitialization;
    private boolean didAwaitInit;

    @NotNull
    private final GetHeaderBiddingToken getHeaderBiddingToken;

    @NotNull
    private final GetInitializationState getInitializationState;

    @Nullable
    private IUnityAdsTokenListener listener;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @Nullable
    private InitializationState startState;
    private final long startTime;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", m151441f = "CommonInitAwaitingGetHeaderBiddingToken.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "fetchToken")
    static final class C185351 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185351(Continuation<? super C185351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInitAwaitingGetHeaderBiddingToken.this.fetchToken(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", m151441f = "CommonInitAwaitingGetHeaderBiddingToken.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "invoke")
    static final class C185361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185361(Continuation<? super C185361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInitAwaitingGetHeaderBiddingToken.this.invoke(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$2 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$2", m151441f = "CommonInitAwaitingGetHeaderBiddingToken.kt", m151442l = {59, 63, 67}, m151443m = "invokeSuspend")
    static final class C185372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$invoke$2$WhenMappings */
        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InitializationState.values().length];
                try {
                    iArr[InitializationState.INITIALIZED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InitializationState.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InitializationState.NOT_INITIALIZED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[InitializationState.INITIALIZING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C185372(Continuation<? super C185372> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CommonInitAwaitingGetHeaderBiddingToken.this.new C185372(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185372) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0066  */
        /* JADX WARN: Code duplicated, block: B:24:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x007a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        ResultKt.m150695b(obj);
                        if (CommonInitAwaitingGetHeaderBiddingToken.this.getSessionRepository().getShouldInitialize()) {
                            commonInitAwaitingGetHeaderBiddingToken = CommonInitAwaitingGetHeaderBiddingToken.this;
                            this.label = 3;
                            if (commonInitAwaitingGetHeaderBiddingToken.fetchToken(this) == objF) {
                                return objF;
                            }
                        } else {
                            CommonInitAwaitingGetHeaderBiddingToken.this.tokenFailure("gateway", "!sessionRepository.shouldInitialize");
                        }
                    } else if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.m150695b(obj);
            } else {
                ResultKt.m150695b(obj);
                int i4 = WhenMappings.$EnumSwitchMapping$0[CommonInitAwaitingGetHeaderBiddingToken.this.getGetInitializationState().invoke().ordinal()];
                if (i4 == 1 || i4 == 2) {
                    CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken2 = CommonInitAwaitingGetHeaderBiddingToken.this;
                    this.label = 1;
                    if (commonInitAwaitingGetHeaderBiddingToken2.fetchToken(this) == objF) {
                        return objF;
                    }
                } else if (i4 == 3 || i4 == 4) {
                    CommonInitAwaitingGetHeaderBiddingToken.this.didAwaitInit = true;
                    AwaitInitialization awaitInitialization = CommonInitAwaitingGetHeaderBiddingToken.this.getAwaitInitialization();
                    this.label = 2;
                    if (AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null) == objF) {
                        return objF;
                    }
                    if (CommonInitAwaitingGetHeaderBiddingToken.this.getSessionRepository().getShouldInitialize()) {
                        CommonInitAwaitingGetHeaderBiddingToken.this.tokenFailure("gateway", "!sessionRepository.shouldInitialize");
                    } else {
                        commonInitAwaitingGetHeaderBiddingToken = CommonInitAwaitingGetHeaderBiddingToken.this;
                        this.label = 3;
                        if (commonInitAwaitingGetHeaderBiddingToken.fetchToken(this) == objF) {
                            return objF;
                        }
                    }
                }
            }
            return Unit.f175455a;
        }
    }

    public CommonInitAwaitingGetHeaderBiddingToken(@NotNull GetHeaderBiddingToken getHeaderBiddingToken, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull GetInitializationState getInitializationState, @NotNull AwaitInitialization awaitInitialization, @NotNull SessionRepository sessionRepository) {
        Intrinsics.m151744j(getHeaderBiddingToken, "getHeaderBiddingToken");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.m151744j(getInitializationState, "getInitializationState");
        Intrinsics.m151744j(awaitInitialization, "awaitInitialization");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        this.getHeaderBiddingToken = getHeaderBiddingToken;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.sessionRepository = sessionRepository;
        this.startTime = TimeSource.Monotonic.f180624a.m158198a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchToken(Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        C185351 c185351;
        CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken;
        String strRetrieveUnityCrashValue;
        String str;
        if (continuation instanceof C185351) {
            c185351 = (C185351) continuation;
            int i3 = c185351.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185351.label = i3 - Integer.MIN_VALUE;
            } else {
                c185351 = new C185351(continuation);
            }
        } else {
            c185351 = new C185351(continuation);
        }
        Object objInvoke = c185351.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185351.label;
        String str2 = null;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            try {
                GetHeaderBiddingToken getHeaderBiddingToken = this.getHeaderBiddingToken;
                c185351.L$0 = this;
                c185351.label = 1;
                objInvoke = getHeaderBiddingToken.invoke(c185351);
                if (objInvoke == objF) {
                    return objF;
                }
                commonInitAwaitingGetHeaderBiddingToken = this;
            } catch (Exception e3) {
                e = e3;
                commonInitAwaitingGetHeaderBiddingToken = this;
                strRetrieveUnityCrashValue = ExceptionExtensionsKt.retrieveUnityCrashValue(e);
                str = "uncaught_exception";
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            commonInitAwaitingGetHeaderBiddingToken = (CommonInitAwaitingGetHeaderBiddingToken) c185351.L$0;
            try {
                ResultKt.m150695b(objInvoke);
            } catch (Exception e4) {
                e = e4;
                strRetrieveUnityCrashValue = ExceptionExtensionsKt.retrieveUnityCrashValue(e);
                str = "uncaught_exception";
            }
        }
        str = null;
        str2 = (String) objInvoke;
        strRetrieveUnityCrashValue = null;
        if (str2 == null) {
            commonInitAwaitingGetHeaderBiddingToken.tokenFailure(str, strRetrieveUnityCrashValue);
        } else {
            commonInitAwaitingGetHeaderBiddingToken.tokenSuccess(str2);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tokenFailure(String reason, String reasonDebug) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double dValueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(this.startTime)));
        Map mapD = MapsKt.m151193d();
        mapD.put("sync", "false");
        mapD.put("state", String.valueOf(this.startState));
        mapD.put("complete_state", this.getInitializationState.invoke().toString());
        mapD.put("awaited_init", String.valueOf(this.didAwaitInit));
        if (reason != null) {
        }
        if (reasonDebug != null) {
            mapD.put("reason_debug", reasonDebug);
        }
        Unit unit = Unit.f175455a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_gateway_token_failure_time", dValueOf, MapsKt.m151192c(mapD), null, null, 24, null);
        Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.ads.core.domain.a
            @Override // java.lang.Runnable
            public final void run() {
                CommonInitAwaitingGetHeaderBiddingToken.tokenFailure$lambda$4(this.f131198b);
            }
        });
    }

    static /* synthetic */ void tokenFailure$default(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, String str, String str2, int i3, Object obj) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        commonInitAwaitingGetHeaderBiddingToken.tokenFailure(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tokenFailure$lambda$4(CommonInitAwaitingGetHeaderBiddingToken this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        IUnityAdsTokenListener iUnityAdsTokenListener = this$0.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(null);
        }
    }

    private final void tokenStart() {
        this.startState = this.getInitializationState.invoke();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_gateway_token_started", null, MapsKt.m151210o(TuplesKt.m150704a("sync", "false"), TuplesKt.m150704a("state", String.valueOf(this.startState))), null, null, 26, null);
    }

    private final void tokenSuccess(final String token) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_gateway_token_success_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(this.startTime))), MapsKt.m151210o(TuplesKt.m150704a("sync", "false"), TuplesKt.m150704a("state", String.valueOf(this.startState)), TuplesKt.m150704a("complete_state", this.getInitializationState.invoke().toString()), TuplesKt.m150704a("awaited_init", String.valueOf(this.didAwaitInit))), null, null, 24, null);
        Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.ads.core.domain.b
            @Override // java.lang.Runnable
            public final void run() {
                CommonInitAwaitingGetHeaderBiddingToken.tokenSuccess$lambda$0(this.f131199b, token);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tokenSuccess$lambda$0(CommonInitAwaitingGetHeaderBiddingToken this$0, String token) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(token, "$token");
        IUnityAdsTokenListener iUnityAdsTokenListener = this$0.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(token);
        }
    }

    @NotNull
    public final AwaitInitialization getAwaitInitialization() {
        return this.awaitInitialization;
    }

    @NotNull
    public final GetHeaderBiddingToken getGetHeaderBiddingToken() {
        return this.getHeaderBiddingToken;
    }

    @NotNull
    public final GetInitializationState getGetInitializationState() {
        return this.getInitializationState;
    }

    @Nullable
    public final IUnityAdsTokenListener getListener() {
        return this.listener;
    }

    @NotNull
    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return this.sendDiagnosticEvent;
    }

    @NotNull
    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    /* JADX INFO: renamed from: getStartTime-z9LOYto, reason: not valid java name and from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken
    @Nullable
    public Object invoke(@Nullable IUnityAdsTokenListener iUnityAdsTokenListener, @NotNull Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        C185361 c185361;
        CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken;
        if (continuation instanceof C185361) {
            c185361 = (C185361) continuation;
            int i3 = c185361.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185361.label = i3 - Integer.MIN_VALUE;
            } else {
                c185361 = new C185361(continuation);
            }
        } else {
            c185361 = new C185361(continuation);
        }
        Object obj = c185361.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185361.label;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            this.listener = iUnityAdsTokenListener;
            tokenStart();
            if (iUnityAdsTokenListener == null) {
                tokenFailure("listener_null", "IUnityAdsTokenListener is null");
                return Unit.f175455a;
            }
            if (!this.sessionRepository.getShouldInitialize()) {
                tokenFailure("gateway", "!sessionRepository.shouldInitialize");
                return Unit.f175455a;
            }
            long getTokenTimeoutMs = this.sessionRepository.getNativeConfiguration().getAdOperations().getGetTokenTimeoutMs();
            try {
                C185372 c185372 = new C185372(null);
                c185361.L$0 = this;
                c185361.label = 1;
                if (TimeoutKt.m158662c(getTokenTimeoutMs, c185372, c185361) == objF) {
                    return objF;
                }
            } catch (TimeoutCancellationException unused) {
                commonInitAwaitingGetHeaderBiddingToken = this;
                c185361.L$0 = null;
                c185361.label = 2;
                if (commonInitAwaitingGetHeaderBiddingToken.fetchToken(c185361) == objF) {
                    return objF;
                }
            }
        } else if (i4 == 1) {
            commonInitAwaitingGetHeaderBiddingToken = (CommonInitAwaitingGetHeaderBiddingToken) c185361.L$0;
            try {
                ResultKt.m150695b(obj);
            } catch (TimeoutCancellationException unused2) {
                c185361.L$0 = null;
                c185361.label = 2;
                if (commonInitAwaitingGetHeaderBiddingToken.fetchToken(c185361) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    public final void setListener(@Nullable IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.listener = iUnityAdsTokenListener;
    }
}
