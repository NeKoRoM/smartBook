package com.unity3d.ads.core.domain;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.p347om.InitializeOMSDK;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.log.DeviceLog;
import gatewayprotocol.p375v1.InitializationResponseOuterClass;
import gatewayprotocol.p375v1.NativeConfigurationOuterClass;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import gatewayprotocol.p375v1.UniversalResponseOuterClass;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0002J\u001c\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020'H\u0002J\u0011\u0010+\u001a\u00020\"H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0019\u0010-\u001a\u00020\"2\u0006\u0010)\u001a\u00020*H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010.J\u0011\u0010/\u001a\u00020\"H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010,J\b\u00100\u001a\u00020\"H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidInitializeBoldSDK;", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "initializeOM", "Lcom/unity3d/ads/core/domain/om/InitializeOMSDK;", "getInitializeRequest", "Lcom/unity3d/ads/core/domain/GetInitializationRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "clearCache", "Lcom/unity3d/ads/core/domain/ClearCache;", "handleGatewayInitializationResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "eventObservers", "Lcom/unity3d/ads/core/domain/events/EventObservers;", "triggerInitializeListener", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "storageManager", "Lcom/unity3d/ads/core/data/manager/StorageManager;", "legacyConfigurationReader", "Lcom/unity3d/services/core/configuration/ConfigurationReader;", "sdkPropertiesManager", "Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/om/InitializeOMSDK;Lcom/unity3d/ads/core/domain/GetInitializationRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/ClearCache;Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/events/EventObservers;Lcom/unity3d/ads/core/domain/TriggerInitializeListener;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/data/manager/StorageManager;Lcom/unity3d/services/core/configuration/ConfigurationReader;Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;)V", "checkCanInitialize", "", "getTags", "", "", "e", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "initializationFailure", "startTime", "Lkotlin/time/TimeMark;", "initializationStart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializationSuccess", "(Lkotlin/time/TimeMark;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "setupDiagnosticEvents", "Companion", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidInitializeBoldSDK implements InitializeBoldSDK {

    @NotNull
    public static final String MSG_GATEWAY_DENIED = "Gateway communication failure";

    @NotNull
    public static final String MSG_NETWORK = "Network";

    @NotNull
    public static final String MSG_TIMEOUT = "Timeout";

    @NotNull
    public static final String MSG_UNKNOWN = "Initialization failure";

    @NotNull
    private final ClearCache clearCache;

    @NotNull
    private final CoroutineDispatcher defaultDispatcher;

    @NotNull
    private final DiagnosticEventRepository diagnosticEventRepository;

    @NotNull
    private final EventObservers eventObservers;

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetInitializationRequest getInitializeRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final HandleGatewayInitializationResponse handleGatewayInitializationResponse;

    @NotNull
    private final InitializeOMSDK initializeOM;

    @NotNull
    private final ConfigurationReader legacyConfigurationReader;

    @NotNull
    private final SDKPropertiesManager sdkPropertiesManager;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final StorageManager storageManager;

    @NotNull
    private final TriggerInitializeListener triggerInitializeListener;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", m151441f = "AndroidInitializeBoldSDK.kt", m151442l = {92, 93, 95}, m151443m = "initializationSuccess")
    static final class C185221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185221(Continuation<? super C185221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInitializeBoldSDK.this.initializationSuccess(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2", m151441f = "AndroidInitializeBoldSDK.kt", m151442l = {58, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
    static final class C185232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1", m151441f = "AndroidInitializeBoldSDK.kt", m151442l = {59, 61, 63, 64}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AndroidInitializeBoldSDK this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidInitializeBoldSDK androidInitializeBoldSDK, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidInitializeBoldSDK;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x0070 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:25:0x008e A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws InitializationException {
                HandleGatewayInitializationResponse handleGatewayInitializationResponse;
                InitializationResponseOuterClass.InitializationResponse initializationResponse;
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.m150695b(obj);
                    } else if (i3 == 2) {
                        ResultKt.m150695b(obj);
                        RequestPolicy requestPolicyInvoke = this.this$0.getRequestPolicy.invoke();
                        GatewayClient gatewayClient = this.this$0.gatewayClient;
                        OperationType operationType = OperationType.INITIALIZATION;
                        this.label = 3;
                        obj = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke, operationType, this, 1, null);
                        if (obj == objF) {
                            return objF;
                        }
                        handleGatewayInitializationResponse = this.this$0.handleGatewayInitializationResponse;
                        initializationResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getInitializationResponse();
                        Intrinsics.m151743i(initializationResponse, "response.payload.initializationResponse");
                        this.label = 4;
                        if (handleGatewayInitializationResponse.invoke(initializationResponse, this) == objF) {
                            return objF;
                        }
                    } else if (i3 == 3) {
                        ResultKt.m150695b(obj);
                        handleGatewayInitializationResponse = this.this$0.handleGatewayInitializationResponse;
                        initializationResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getInitializationResponse();
                        Intrinsics.m151743i(initializationResponse, "response.payload.initializationResponse");
                        this.label = 4;
                        if (handleGatewayInitializationResponse.invoke(initializationResponse, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                AndroidInitializeBoldSDK androidInitializeBoldSDK = this.this$0;
                this.label = 1;
                if (androidInitializeBoldSDK.initializationStart(this) == objF) {
                    return objF;
                }
                this.this$0.checkCanInitialize();
                GetInitializationRequest getInitializationRequest = this.this$0.getInitializeRequest;
                this.label = 2;
                obj = getInitializationRequest.invoke(this);
                if (obj == objF) {
                    return objF;
                }
                RequestPolicy requestPolicyInvoke2 = this.this$0.getRequestPolicy.invoke();
                GatewayClient gatewayClient2 = this.this$0.gatewayClient;
                OperationType operationType2 = OperationType.INITIALIZATION;
                this.label = 3;
                obj = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke2, operationType2, this, 1, null);
                if (obj == objF) {
                    return objF;
                }
                handleGatewayInitializationResponse = this.this$0.handleGatewayInitializationResponse;
                initializationResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getInitializationResponse();
                Intrinsics.m151743i(initializationResponse, "response.payload.initializationResponse");
                this.label = 4;
                if (handleGatewayInitializationResponse.invoke(initializationResponse, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
        }

        C185232(Continuation<? super C185232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidInitializeBoldSDK.this.new C185232(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185232) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0050 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            long j3;
            AndroidInitializeBoldSDK androidInitializeBoldSDK;
            TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                long jM158198a = TimeSource.Monotonic.f180624a.m158198a();
                try {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidInitializeBoldSDK.this, null);
                    this.J$0 = jM158198a;
                    this.label = 1;
                    if (TimeoutKt.m158662c(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, anonymousClass1, this) == objF) {
                        return objF;
                    }
                    j3 = jM158198a;
                    androidInitializeBoldSDK = AndroidInitializeBoldSDK.this;
                    valueTimeMarkM158199b = TimeSource.Monotonic.ValueTimeMark.m158199b(j3);
                    this.label = 2;
                    if (androidInitializeBoldSDK.initializationSuccess(valueTimeMarkM158199b, this) == objF) {
                        return objF;
                    }
                } catch (Exception e3) {
                    e = e3;
                    j3 = jM158198a;
                    AndroidInitializeBoldSDK.this.initializationFailure(TimeSource.Monotonic.ValueTimeMark.m158199b(j3), InitializationException.INSTANCE.parseFrom(e));
                    return Unit.f175455a;
                }
            } else if (i3 == 1) {
                j3 = this.J$0;
                try {
                    ResultKt.m150695b(obj);
                    androidInitializeBoldSDK = AndroidInitializeBoldSDK.this;
                    valueTimeMarkM158199b = TimeSource.Monotonic.ValueTimeMark.m158199b(j3);
                    this.label = 2;
                    if (androidInitializeBoldSDK.initializationSuccess(valueTimeMarkM158199b, this) == objF) {
                        return objF;
                    }
                } catch (Exception e4) {
                    e = e4;
                    AndroidInitializeBoldSDK.this.initializationFailure(TimeSource.Monotonic.ValueTimeMark.m158199b(j3), InitializationException.INSTANCE.parseFrom(e));
                    return Unit.f175455a;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public AndroidInitializeBoldSDK(@NotNull CoroutineDispatcher defaultDispatcher, @NotNull InitializeOMSDK initializeOM, @NotNull GetInitializationRequest getInitializeRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull ClearCache clearCache, @NotNull HandleGatewayInitializationResponse handleGatewayInitializationResponse, @NotNull GatewayClient gatewayClient, @NotNull SessionRepository sessionRepository, @NotNull EventObservers eventObservers, @NotNull TriggerInitializeListener triggerInitializeListener, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull DiagnosticEventRepository diagnosticEventRepository, @NotNull StorageManager storageManager, @NotNull ConfigurationReader legacyConfigurationReader, @NotNull SDKPropertiesManager sdkPropertiesManager) {
        Intrinsics.m151744j(defaultDispatcher, "defaultDispatcher");
        Intrinsics.m151744j(initializeOM, "initializeOM");
        Intrinsics.m151744j(getInitializeRequest, "getInitializeRequest");
        Intrinsics.m151744j(getRequestPolicy, "getRequestPolicy");
        Intrinsics.m151744j(clearCache, "clearCache");
        Intrinsics.m151744j(handleGatewayInitializationResponse, "handleGatewayInitializationResponse");
        Intrinsics.m151744j(gatewayClient, "gatewayClient");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(eventObservers, "eventObservers");
        Intrinsics.m151744j(triggerInitializeListener, "triggerInitializeListener");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.m151744j(diagnosticEventRepository, "diagnosticEventRepository");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(legacyConfigurationReader, "legacyConfigurationReader");
        Intrinsics.m151744j(sdkPropertiesManager, "sdkPropertiesManager");
        this.defaultDispatcher = defaultDispatcher;
        this.initializeOM = initializeOM;
        this.getInitializeRequest = getInitializeRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.clearCache = clearCache;
        this.handleGatewayInitializationResponse = handleGatewayInitializationResponse;
        this.gatewayClient = gatewayClient;
        this.sessionRepository = sessionRepository;
        this.eventObservers = eventObservers;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.storageManager = storageManager;
        this.legacyConfigurationReader = legacyConfigurationReader;
        this.sdkPropertiesManager = sdkPropertiesManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanInitialize() throws InitializationException {
        if (!this.sessionRepository.getShouldInitialize()) {
            throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "!sessionRepository.shouldInitialize", 2, null);
        }
    }

    private final Map<String, String> getTags(InitializationException e3) {
        Map mapD = MapsKt.m151193d();
        mapD.put("operation", OperationType.INITIALIZATION.toString());
        mapD.put("reason", e3.getReason());
        if (e3.getReasonDebug() != null) {
            mapD.put("reason_debug", e3.getReasonDebug());
        }
        return MapsKt.m151192c(mapD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(TimeMark startTime, InitializationException e3) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Initialization Failure: " + e3.getMessage());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialize_task_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), getTags(e3), null, null, 24, null);
        this.sessionRepository.setInitializationState(InitializationState.FAILED);
        this.sdkPropertiesManager.setInitialized(false);
        this.triggerInitializeListener.error(UnityAds.UnityAdsInitializationError.INTERNAL_ERROR, e3.getMessage());
        setupDiagnosticEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializationStart(Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Initialization Start");
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialization_started", null, null, null, null, 30, null);
        this.sessionRepository.setInitializationState(InitializationState.INITIALIZING);
        Object objInvoke = this.eventObservers.invoke(continuation);
        return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object initializationSuccess(TimeMark timeMark, Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        C185221 c185221;
        AndroidInitializeBoldSDK androidInitializeBoldSDK;
        SessionRepository sessionRepository;
        AndroidInitializeBoldSDK androidInitializeBoldSDK2;
        if (continuation instanceof C185221) {
            c185221 = (C185221) continuation;
            int i3 = c185221.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185221.label = i3 - Integer.MIN_VALUE;
            } else {
                c185221 = new C185221(continuation);
            }
        } else {
            c185221 = new C185221(continuation);
        }
        Object obj = c185221.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185221.label;
        if (i4 != 0) {
            if (i4 == 1) {
                androidInitializeBoldSDK = (AndroidInitializeBoldSDK) c185221.L$0;
                ResultKt.m150695b(obj);
            } else if (i4 == 2) {
                androidInitializeBoldSDK = (AndroidInitializeBoldSDK) c185221.L$0;
                ResultKt.m150695b(obj);
                sessionRepository = androidInitializeBoldSDK.sessionRepository;
                c185221.L$0 = androidInitializeBoldSDK;
                c185221.label = 3;
                if (sessionRepository.persistNativeConfiguration(c185221) == objF) {
                    return objF;
                }
                androidInitializeBoldSDK2 = androidInitializeBoldSDK;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidInitializeBoldSDK2 = (AndroidInitializeBoldSDK) c185221.L$0;
                ResultKt.m150695b(obj);
            }
            androidInitializeBoldSDK2.legacyConfigurationReader.getCurrentConfiguration().deleteFromDisk();
            androidInitializeBoldSDK2.sessionRepository.setInitializationState(InitializationState.INITIALIZED);
            androidInitializeBoldSDK2.sdkPropertiesManager.setInitialized(true);
            androidInitializeBoldSDK2.triggerInitializeListener.success();
            androidInitializeBoldSDK2.setupDiagnosticEvents();
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        DeviceLog.debug("Unity Ads Initialization Success");
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialize_task_success_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(timeMark)), null, null, null, 28, null);
        this.storageManager.hasInitialized();
        InitializeOMSDK initializeOMSDK = this.initializeOM;
        c185221.L$0 = this;
        c185221.label = 1;
        if (initializeOMSDK.invoke(c185221) == objF) {
            return objF;
        }
        androidInitializeBoldSDK = this;
        ClearCache clearCache = androidInitializeBoldSDK.clearCache;
        c185221.L$0 = androidInitializeBoldSDK;
        c185221.label = 2;
        if (clearCache.invoke(c185221) == objF) {
            return objF;
        }
        sessionRepository = androidInitializeBoldSDK.sessionRepository;
        c185221.L$0 = androidInitializeBoldSDK;
        c185221.label = 3;
        if (sessionRepository.persistNativeConfiguration(c185221) == objF) {
            return objF;
        }
        androidInitializeBoldSDK2 = androidInitializeBoldSDK;
        androidInitializeBoldSDK2.legacyConfigurationReader.getCurrentConfiguration().deleteFromDisk();
        androidInitializeBoldSDK2.sessionRepository.setInitializationState(InitializationState.INITIALIZED);
        androidInitializeBoldSDK2.sdkPropertiesManager.setInitialized(true);
        androidInitializeBoldSDK2.triggerInitializeListener.success();
        androidInitializeBoldSDK2.setupDiagnosticEvents();
        return Unit.f175455a;
    }

    private final void setupDiagnosticEvents() {
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration config = this.sessionRepository.getNativeConfiguration().getDiagnosticEvents();
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        Intrinsics.m151743i(config, "config");
        diagnosticEventRepository.configure(config);
    }

    @Override // com.unity3d.ads.core.domain.InitializeBoldSDK
    @Nullable
    public Object invoke(@NotNull Continuation<? super Unit> continuation) {
        Object objM158288g = BuildersKt.m158288g(this.defaultDispatcher, new C185232(null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}
