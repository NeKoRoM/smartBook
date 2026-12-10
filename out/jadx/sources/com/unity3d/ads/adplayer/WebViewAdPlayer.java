package com.unity3d.ads.adplayer;

import android.util.Base64;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.protobuf.ByteString;
import com.json.C13467f5;
import com.json.C13588if;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.adplayer.model.OnActivityDestroyedEvent;
import com.unity3d.ads.adplayer.model.OnAllowedPiiChangeEvent;
import com.unity3d.ads.adplayer.model.OnBroadcastEvent;
import com.unity3d.ads.adplayer.model.OnFocusChangeEvent;
import com.unity3d.ads.adplayer.model.OnMuteChangeEvent;
import com.unity3d.ads.adplayer.model.OnPrivacyFsmChangeEvent;
import com.unity3d.ads.adplayer.model.OnStorageEvent;
import com.unity3d.ads.adplayer.model.OnUserConsentChangeEvent;
import com.unity3d.ads.adplayer.model.OnVisibilityChangeEvent;
import com.unity3d.ads.adplayer.model.OnVolumeChangeEvent;
import com.unity3d.ads.adplayer.model.OnWebRequestComplete;
import com.unity3d.ads.adplayer.model.OnWebRequestFailed;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEventInfo;
import com.unity3d.services.core.network.mapper.HttpResponseHeaderToJSONArrayKt;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import gatewayprotocol.p375v1.AllowedPiiOuterClass;
import gatewayprotocol.p375v1.DynamicDeviceInfoOuterClass;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\b\u00102\u001a\u00020\u001eH\u0016J\u0019\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u00105J\u0019\u00106\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u00108J)\u00109\u001a\u00020\u001e2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010<\u0018\u00010;H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010=J\u0011\u0010>\u001a\u00020\u001eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010?J\u001f\u0010@\u001a\u00020\u001e2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010DJ\u0019\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010GJ\u0019\u0010H\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010GJ\u0019\u0010J\u001a\u00020\u001e2\u0006\u00104\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u00105J\u0019\u0010K\u001a\u00020\u001e2\u0006\u00104\u001a\u00020-H\u0096@ø\u0001\u0000¢\u0006\u0002\u00105J\u0019\u0010L\u001a\u00020\u001e2\u0006\u0010M\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010GJ\u0019\u0010N\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020PH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010QR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0)X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,0\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006R"}, m150671d2 = {"Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "bridge", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "executeAdViewerRequest", "Lcom/unity3d/ads/core/domain/ExecuteAdViewerRequest;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "webViewContainer", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "adPlayerScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/ExecuteAdViewerRequest;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/adplayer/WebViewContainer;Lkotlinx/coroutines/CoroutineScope;)V", "isCompletedManually", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "onBroadcastEvents", "Lkotlinx/coroutines/flow/Flow;", "", "onLoadEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "getOnLoadEvent", "()Lkotlinx/coroutines/flow/Flow;", "onRequestEvents", "", "getOnRequestEvents", "onShowEvent", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "getOnShowEvent", "scope", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "scopeCancellationHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "storageEventCallback", "Lkotlin/Function1;", "Lcom/unity3d/services/core/device/StorageEventInfo;", "updateCampaignState", "Lkotlin/Pair;", "", "", "getUpdateCampaignState", "getWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "dispatchShowCompleted", "onAllowedPiiChange", "value", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBroadcastEvent", NotificationCompat.CATEGORY_EVENT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestShow", "unityAdsShowOptions", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendActivityDestroyed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEvent", "getEvent", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendFocusChange", "isFocused", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMuteChange", "isMuted", "sendPrivacyFsmChange", "sendUserConsentChange", "sendVisibilityChange", C13588if.f100689k, "sendVolumeChange", "volume", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WebViewAdPlayer implements AdPlayer {

    @NotNull
    private final WebViewBridge bridge;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private final ExecuteAdViewerRequest executeAdViewerRequest;

    @NotNull
    private final MutableStateFlow<Boolean> isCompletedManually;

    @NotNull
    private final Flow<String> onBroadcastEvents;

    @NotNull
    private final Flow<LoadEvent> onLoadEvent;

    @NotNull
    private final Flow<Unit> onRequestEvents;

    @NotNull
    private final Flow<ShowEvent> onShowEvent;

    @NotNull
    private final CoroutineScope scope;

    @NotNull
    private final CoroutineExceptionHandler scopeCancellationHandler;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final Function1<StorageEventInfo, Unit> storageEventCallback;

    @NotNull
    private final Flow<Pair<byte[], Integer>> updateCampaignState;

    @NotNull
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class C184341 extends FunctionReferenceImpl implements Function2<String, Continuation<? super Unit>, Object>, SuspendFunction {
        C184341(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$2 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    /* synthetic */ class C184352 extends FunctionReferenceImpl implements Function2<String, Continuation<? super Unit>, Object>, SuspendFunction {
        C184352(Object obj) {
            super(2, obj, WebViewAdPlayer.class, "onBroadcastEvent", "onBroadcastEvent(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
            return ((WebViewAdPlayer) this.receiver).onBroadcastEvent(str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$requestShow$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer", m151441f = "WebViewAdPlayer.kt", m151442l = {213, 214, 229}, m151443m = "requestShow")
    static final class C184381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C184381(Continuation<? super C184381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.requestShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer", m151441f = "WebViewAdPlayer.kt", m151442l = {241, 255}, m151443m = "sendEvent")
    static final class C184401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C184401(Continuation<? super C184401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.sendEvent(null, this);
        }
    }

    public WebViewAdPlayer(@NotNull WebViewBridge bridge, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull ExecuteAdViewerRequest executeAdViewerRequest, @NotNull CoroutineDispatcher dispatcher, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull WebViewContainer webViewContainer, @NotNull CoroutineScope adPlayerScope) {
        Intrinsics.m151744j(bridge, "bridge");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(executeAdViewerRequest, "executeAdViewerRequest");
        Intrinsics.m151744j(dispatcher, "dispatcher");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.m151744j(webViewContainer, "webViewContainer");
        Intrinsics.m151744j(adPlayerScope, "adPlayerScope");
        this.bridge = bridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.executeAdViewerRequest = executeAdViewerRequest;
        this.dispatcher = dispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.webViewContainer = webViewContainer;
        MutableStateFlow<Boolean> mutableStateFlowM159308a = StateFlowKt.m159308a(Boolean.FALSE);
        this.isCompletedManually = mutableStateFlowM159308a;
        Function1<StorageEventInfo, Unit> function1 = new Function1<StorageEventInfo, Unit>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1$1 */
            /* JADX INFO: loaded from: classes4.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$storageEventCallback$1$1", m151441f = "WebViewAdPlayer.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
            static final class C184571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ StorageEventInfo $it;
                int label;
                final /* synthetic */ WebViewAdPlayer this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C184571(WebViewAdPlayer webViewAdPlayer, StorageEventInfo storageEventInfo, Continuation<? super C184571> continuation) {
                    super(2, continuation);
                    this.this$0 = webViewAdPlayer;
                    this.$it = storageEventInfo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C184571(this.this$0, this.$it, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C184571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.label;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        WebViewBridge webViewBridge = this.this$0.bridge;
                        OnStorageEvent onStorageEvent = new OnStorageEvent(this.$it.getEventType(), this.$it.getStorageType(), this.$it.getValue());
                        this.label = 1;
                        if (webViewBridge.sendEvent(onStorageEvent, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StorageEventInfo) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull StorageEventInfo it) {
                Intrinsics.m151744j(it, "it");
                BuildersKt__Builders_commonKt.m158294d(this.this$0.getScope(), null, null, new C184571(this.this$0, it, null), 3, null);
            }
        };
        this.storageEventCallback = function1;
        WebViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1 webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1 = new WebViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE, this);
        this.scopeCancellationHandler = webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = CoroutineScopeKt.m158416j(CoroutineScopeKt.m158416j(CoroutineScopeKt.m158416j(adPlayerScope, dispatcher), new CoroutineName("WebViewAdPlayer")), webViewAdPlayer$special$$inlined$CoroutineExceptionHandler$1);
        final SharedFlow<Invocation> onInvocation = bridge.getOnInvocation();
        final Flow<Invocation> flow = new Flow<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2 */
            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184472<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes5.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2", m151441f = "WebViewAdPlayer.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184472.this.emit(null, this);
                    }
                }

                public C184472(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (ArraysKt.m150978h0(WebViewAdPlayerKt.SHOW_EVENTS, ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = onInvocation.collect(new C184472(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.onShowEvent = FlowKt.m159075G(new Flow<ShowEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes12.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184522<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes7.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2", m151441f = "WebViewAdPlayer.kt", m151442l = {244, 223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184522.this.emit(null, this);
                    }
                }

                public C184522(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:50:0x00f5 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    ShowEvent completed;
                    ShowEvent showEvent;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            showEvent = (ShowEvent) anonymousClass1.L$1;
                            flowCollector = (FlowCollector) anonymousClass1.L$0;
                            ResultKt.m150695b(obj2);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj2);
                    flowCollector = this.$this_unsafeFlow;
                    Invocation invocation = (Invocation) obj;
                    String location = invocation.getLocation();
                    switch (location) {
                        case "com.unity3d.services.ads.api.AdViewer.cancelShowTimeout":
                            completed = ShowEvent.CancelTimeout.INSTANCE;
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.completed":
                            Object objP0 = ArraysKt.m150994p0(invocation.getParameters());
                            String str = objP0 instanceof String ? (String) objP0 : null;
                            completed = new ShowEvent.Completed(Intrinsics.m151739e(str, "COMPLETED") ? ShowStatus.COMPLETED : Intrinsics.m151739e(str, "SKIPPED") ? ShowStatus.SKIPPED : ShowStatus.ERROR);
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.leftApplication":
                            completed = ShowEvent.LeftApplication.INSTANCE;
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.clicked":
                            completed = ShowEvent.Clicked.INSTANCE;
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.started":
                            completed = ShowEvent.Started.INSTANCE;
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        case "com.unity3d.services.ads.api.AdViewer.failed":
                            Object objP1 = ArraysKt.m150994p0(invocation.getParameters());
                            Intrinsics.m151742h(objP1, "null cannot be cast to non-null type org.json.JSONObject");
                            JSONObject jSONObject = (JSONObject) objP1;
                            int iOptInt = jSONObject.optInt("code");
                            String errorMessage = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                            Intrinsics.m151743i(errorMessage, "errorMessage");
                            completed = new ShowEvent.Error(errorMessage, iOptInt, "adviewer");
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = completed;
                            anonymousClass1.label = 1;
                            if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                return objF;
                            }
                            showEvent = completed;
                            break;
                        default:
                            if (location.equals(ExposedFunctionLocation.CANCEL_SHOW_TIMEOUT)) {
                                completed = ShowEvent.CancelTimeout.INSTANCE;
                                anonymousClass1.L$0 = flowCollector;
                                anonymousClass1.L$1 = completed;
                                anonymousClass1.label = 1;
                                if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                                    return objF;
                                }
                                showEvent = completed;
                                break;
                            }
                            throw new IllegalStateException("Unexpected location: " + invocation.getLocation());
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(showEvent, anonymousClass1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow.collect(new C184522(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }, mutableStateFlowM159308a, new WebViewAdPlayer$onShowEvent$3(null));
        final SharedFlow<Invocation> onInvocation2 = bridge.getOnInvocation();
        final Flow<Invocation> flow2 = new Flow<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2 */
            /* JADX INFO: loaded from: classes2.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184482<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes10.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2", m151441f = "WebViewAdPlayer.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184482.this.emit(null, this);
                    }
                }

                public C184482(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (ArraysKt.m150978h0(WebViewAdPlayerKt.LOAD_EVENTS, ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = onInvocation2.collect(new C184482(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.onLoadEvent = FlowKt.m159096a0(FlowKt.m159091W(new Flow<LoadEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2 */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184532<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes9.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2", m151441f = "WebViewAdPlayer.kt", m151442l = {224, 223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184532.this.emit(null, this);
                    }
                }

                public C184532(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Invocation invocation;
                    Object error;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            flowCollector = (FlowCollector) anonymousClass1.L$0;
                            ResultKt.m150695b(obj2);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj2);
                    flowCollector = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = flowCollector;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    if (Intrinsics.m151739e(invocation.getLocation(), ExposedFunctionLocation.LOAD_ERROR)) {
                        Object objP0 = ArraysKt.m150994p0(invocation.getParameters());
                        Intrinsics.m151742h(objP0, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject = (JSONObject) objP0;
                        int iOptInt = jSONObject.optInt("code");
                        String errorMessage = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                        Intrinsics.m151743i(errorMessage, "errorMessage");
                        error = new LoadEvent.Error(errorMessage, iOptInt);
                    } else {
                        error = LoadEvent.Completed.INSTANCE;
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(error, anonymousClass1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow2.collect(new C184532(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }, getScope(), SharingStarted.INSTANCE.m159297c(), 1), 1);
        final SharedFlow<Invocation> onInvocation3 = bridge.getOnInvocation();
        final Flow<Invocation> flow3 = new Flow<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2 */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184492<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes7.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2", m151441f = "WebViewAdPlayer.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184492.this.emit(null, this);
                    }
                }

                public C184492(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (Intrinsics.m151739e(((Invocation) obj).getLocation(), ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE)) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = onInvocation3.collect(new C184492(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.updateCampaignState = new Flow<Pair<? extends byte[], ? extends Integer>>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2 */
            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184542<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes5.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2", m151441f = "WebViewAdPlayer.kt", m151442l = {224, 223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184542.this.emit(null, this);
                    }
                }

                public C184542(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Invocation invocation;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            flowCollector = (FlowCollector) anonymousClass1.L$0;
                            ResultKt.m150695b(obj2);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj2);
                    flowCollector = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = flowCollector;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    Object objP0 = ArraysKt.m150994p0(invocation.getParameters());
                    Intrinsics.m151742h(objP0, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject = (JSONObject) objP0;
                    String data = jSONObject.optString("data");
                    Intrinsics.m151743i(data, "data");
                    byte[] bytes = data.getBytes(Charsets.ISO_8859_1);
                    Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
                    Pair pairM150704a = TuplesKt.m150704a(bytes, Boxing.m151437e(jSONObject.optInt("dataVersion")));
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(pairM150704a, anonymousClass1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow3.collect(new C184542(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        final SharedFlow<Invocation> onInvocation4 = bridge.getOnInvocation();
        final Flow<Invocation> flow4 = new Flow<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2 */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184502<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes9.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2", m151441f = "WebViewAdPlayer.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184502.this.emit(null, this);
                    }
                }

                public C184502(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (Intrinsics.m151739e(((Invocation) obj).getLocation(), ExposedFunctionLocation.BROADCAST_EVENT)) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = onInvocation4.collect(new C184502(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        Flow<String> flow5 = new Flow<String>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2 */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184552<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes2.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2", m151441f = "WebViewAdPlayer.kt", m151442l = {224, 223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184552.this.emit(null, this);
                    }
                }

                public C184552(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Invocation invocation;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            invocation = (Invocation) anonymousClass1.L$1;
                            flowCollector = (FlowCollector) anonymousClass1.L$0;
                            ResultKt.m150695b(obj2);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj2);
                    flowCollector = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = flowCollector;
                    anonymousClass1.L$1 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    String string = ArraysKt.m150994p0(invocation.getParameters()).toString();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(string, anonymousClass1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow4.collect(new C184552(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.onBroadcastEvents = flow5;
        final SharedFlow<Invocation> onInvocation5 = bridge.getOnInvocation();
        final Flow<Invocation> flow6 = new Flow<Invocation>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2 */
            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184512<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes6.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2", m151441f = "WebViewAdPlayer.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184512.this.emit(null, this);
                    }
                }

                public C184512(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (ArraysKt.m150978h0(WebViewAdPlayerKt.REQUEST_EVENTS, ((Invocation) obj).getLocation())) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = onInvocation5.collect(new C184512(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        Flow<Unit> flow7 = new Flow<Unit>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2 */
            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C184562<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ WebViewAdPlayer this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes7.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2", m151441f = "WebViewAdPlayer.kt", m151442l = {224, 237, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C184562.this.emit(null, this);
                    }
                }

                public C184562(FlowCollector flowCollector, WebViewAdPlayer webViewAdPlayer) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = webViewAdPlayer;
                }

                /* JADX WARN: Code duplicated, block: B:51:0x011e A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:52:0x011f  */
                /* JADX WARN: Code duplicated, block: B:55:0x012a A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:53:0x0120, B:55:0x012a, B:62:0x0141, B:58:0x0131, B:60:0x0135), top: B:83:0x0120 }] */
                /* JADX WARN: Code duplicated, block: B:58:0x0131 A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:53:0x0120, B:55:0x012a, B:62:0x0141, B:58:0x0131, B:60:0x0135), top: B:83:0x0120 }] */
                /* JADX WARN: Code duplicated, block: B:60:0x0135 A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:53:0x0120, B:55:0x012a, B:62:0x0141, B:58:0x0131, B:60:0x0135), top: B:83:0x0120 }] */
                /* JADX WARN: Code duplicated, block: B:61:0x0140  */
                /* JADX WARN: Code duplicated, block: B:64:0x0183 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:65:0x0184  */
                /* JADX WARN: Code duplicated, block: B:71:0x0191  */
                /* JADX WARN: Code duplicated, block: B:74:0x01b8 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
                /* JADX WARN: Code duplicated, block: B:78:0x01cc A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:7:0x001c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    Invocation invocation;
                    C184562<T> c184562;
                    String str;
                    String str2;
                    RequestType requestType;
                    C184562<T> c184563;
                    String str3;
                    String str4;
                    Object body;
                    String str5;
                    WebViewBridge webViewBridge;
                    OnWebRequestComplete onWebRequestComplete;
                    FlowCollector flowCollector2;
                    String message;
                    WebViewBridge webViewBridge2;
                    OnWebRequestFailed onWebRequestFailed;
                    Object obj2;
                    FlowCollector flowCollector3;
                    Unit unit;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object objInvoke = anonymousClass1.result;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                String str6 = (String) anonymousClass1.L$3;
                                String str7 = (String) anonymousClass1.L$2;
                                FlowCollector flowCollector4 = (FlowCollector) anonymousClass1.L$1;
                                C184562<T> c184564 = (C184562) anonymousClass1.L$0;
                                try {
                                    ResultKt.m150695b(objInvoke);
                                    str2 = str7;
                                    flowCollector = flowCollector4;
                                    str = str6;
                                    c184563 = c184564;
                                    try {
                                        HttpResponse httpResponse = (HttpResponse) objInvoke;
                                        body = httpResponse.getBody();
                                        if (body instanceof String) {
                                            str5 = (String) body;
                                        } else if (body instanceof byte[]) {
                                            str5 = new String((byte[]) body, Charsets.UTF_8);
                                        } else {
                                            str5 = null;
                                        }
                                        List listQ = CollectionsKt.m151045q(str, httpResponse.getUrlString(), str5, Boxing.m151437e(httpResponse.getStatusCode()), HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(httpResponse.getHeaders()));
                                        webViewBridge = c184563.this$0.bridge;
                                        onWebRequestComplete = new OnWebRequestComplete(listQ);
                                        anonymousClass1.L$0 = c184563;
                                        anonymousClass1.L$1 = flowCollector;
                                        anonymousClass1.L$2 = str2;
                                        anonymousClass1.L$3 = str;
                                        anonymousClass1.label = 3;
                                        if (webViewBridge.sendEvent(onWebRequestComplete, anonymousClass1) == objF) {
                                            return objF;
                                        }
                                        flowCollector2 = flowCollector;
                                        flowCollector3 = flowCollector2;
                                        obj2 = null;
                                        unit = Unit.f175455a;
                                        anonymousClass1.L$0 = obj2;
                                        anonymousClass1.L$1 = obj2;
                                        anonymousClass1.L$2 = obj2;
                                        anonymousClass1.L$3 = obj2;
                                        anonymousClass1.label = 5;
                                        if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                            return objF;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        str3 = str;
                                        str4 = str2;
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "";
                                        }
                                        List listQ2 = CollectionsKt.m151045q(str3, str4, message);
                                        webViewBridge2 = c184563.this$0.bridge;
                                        onWebRequestFailed = new OnWebRequestFailed(listQ2);
                                        anonymousClass1.L$0 = flowCollector;
                                        obj2 = null;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 4;
                                        if (webViewBridge2.sendEvent(onWebRequestFailed, anonymousClass1) == objF) {
                                            return objF;
                                        }
                                        flowCollector3 = flowCollector;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str6;
                                    str4 = str7;
                                    flowCollector = flowCollector4;
                                    c184563 = c184564;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    List listQ3 = CollectionsKt.m151045q(str3, str4, message);
                                    webViewBridge2 = c184563.this$0.bridge;
                                    onWebRequestFailed = new OnWebRequestFailed(listQ3);
                                    anonymousClass1.L$0 = flowCollector;
                                    obj2 = null;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 4;
                                    if (webViewBridge2.sendEvent(onWebRequestFailed, anonymousClass1) == objF) {
                                        return objF;
                                    }
                                    flowCollector3 = flowCollector;
                                }
                            } else if (i4 == 3) {
                                str3 = (String) anonymousClass1.L$3;
                                str4 = (String) anonymousClass1.L$2;
                                flowCollector2 = (FlowCollector) anonymousClass1.L$1;
                                c184563 = (C184562) anonymousClass1.L$0;
                                try {
                                    ResultKt.m150695b(objInvoke);
                                    flowCollector3 = flowCollector2;
                                    obj2 = null;
                                } catch (Exception e5) {
                                    e = e5;
                                    flowCollector = flowCollector2;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    List listQ4 = CollectionsKt.m151045q(str3, str4, message);
                                    webViewBridge2 = c184563.this$0.bridge;
                                    onWebRequestFailed = new OnWebRequestFailed(listQ4);
                                    anonymousClass1.L$0 = flowCollector;
                                    obj2 = null;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 4;
                                    if (webViewBridge2.sendEvent(onWebRequestFailed, anonymousClass1) == objF) {
                                        return objF;
                                    }
                                    flowCollector3 = flowCollector;
                                }
                                unit = Unit.f175455a;
                                anonymousClass1.L$0 = obj2;
                                anonymousClass1.L$1 = obj2;
                                anonymousClass1.L$2 = obj2;
                                anonymousClass1.L$3 = obj2;
                                anonymousClass1.label = 5;
                                if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                    return objF;
                                }
                            } else if (i4 == 4) {
                                flowCollector3 = (FlowCollector) anonymousClass1.L$0;
                                ResultKt.m150695b(objInvoke);
                                obj2 = null;
                                unit = Unit.f175455a;
                                anonymousClass1.L$0 = obj2;
                                anonymousClass1.L$1 = obj2;
                                anonymousClass1.L$2 = obj2;
                                anonymousClass1.L$3 = obj2;
                                anonymousClass1.label = 5;
                                if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                    return objF;
                                }
                            } else {
                                if (i4 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m150695b(objInvoke);
                            }
                            message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            List listQ5 = CollectionsKt.m151045q(str3, str4, message);
                            webViewBridge2 = c184563.this$0.bridge;
                            onWebRequestFailed = new OnWebRequestFailed(listQ5);
                            anonymousClass1.L$0 = flowCollector;
                            obj2 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 4;
                            if (webViewBridge2.sendEvent(onWebRequestFailed, anonymousClass1) == objF) {
                                return objF;
                            }
                            flowCollector3 = flowCollector;
                            unit = Unit.f175455a;
                            anonymousClass1.L$0 = obj2;
                            anonymousClass1.L$1 = obj2;
                            anonymousClass1.L$2 = obj2;
                            anonymousClass1.L$3 = obj2;
                            anonymousClass1.label = 5;
                            if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                return objF;
                            }
                        } else {
                            invocation = (Invocation) anonymousClass1.L$2;
                            flowCollector = (FlowCollector) anonymousClass1.L$1;
                            c184562 = (C184562) anonymousClass1.L$0;
                            ResultKt.m150695b(objInvoke);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(objInvoke);
                    flowCollector = this.$this_unsafeFlow;
                    invocation = (Invocation) obj;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = flowCollector;
                    anonymousClass1.L$2 = invocation;
                    anonymousClass1.label = 1;
                    if (Invocation.handle$default(invocation, null, anonymousClass1, 1, null) == objF) {
                        return objF;
                    }
                    c184562 = this;
                    Object objP0 = ArraysKt.m150994p0(invocation.getParameters());
                    Intrinsics.m151742h(objP0, "null cannot be cast to non-null type kotlin.String");
                    str = (String) objP0;
                    str2 = (String) ArraysKt.m151012y0(invocation.getParameters(), 1);
                    String location = invocation.getLocation();
                    int iHashCode = location.hashCode();
                    if (iHashCode == -934922905) {
                        if (location.equals(ExposedFunctionLocation.REQUEST_HEAD)) {
                            requestType = RequestType.HEAD;
                            ExecuteAdViewerRequest executeAdViewerRequest = c184562.this$0.executeAdViewerRequest;
                            Object[] parameters = invocation.getParameters();
                            anonymousClass1.L$0 = c184562;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 2;
                            objInvoke = executeAdViewerRequest.invoke(requestType, parameters, anonymousClass1);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            c184563 = c184562;
                            HttpResponse httpResponse2 = (HttpResponse) objInvoke;
                            body = httpResponse2.getBody();
                            if (body instanceof String) {
                                str5 = (String) body;
                            } else if (body instanceof byte[]) {
                                str5 = new String((byte[]) body, Charsets.UTF_8);
                            } else {
                                str5 = null;
                            }
                            List listQ6 = CollectionsKt.m151045q(str, httpResponse2.getUrlString(), str5, Boxing.m151437e(httpResponse2.getStatusCode()), HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(httpResponse2.getHeaders()));
                            webViewBridge = c184563.this$0.bridge;
                            onWebRequestComplete = new OnWebRequestComplete(listQ6);
                            anonymousClass1.L$0 = c184563;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 3;
                            if (webViewBridge.sendEvent(onWebRequestComplete, anonymousClass1) == objF) {
                                return objF;
                            }
                            flowCollector2 = flowCollector;
                            flowCollector3 = flowCollector2;
                            obj2 = null;
                            unit = Unit.f175455a;
                            anonymousClass1.L$0 = obj2;
                            anonymousClass1.L$1 = obj2;
                            anonymousClass1.L$2 = obj2;
                            anonymousClass1.L$3 = obj2;
                            anonymousClass1.label = 5;
                            if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                        throw new IllegalStateException("Unexpected location: " + invocation.getLocation());
                    }
                    if (iHashCode == -934674393) {
                        if (location.equals(ExposedFunctionLocation.REQUEST_POST)) {
                            requestType = RequestType.POST;
                            ExecuteAdViewerRequest executeAdViewerRequest2 = c184562.this$0.executeAdViewerRequest;
                            Object[] parameters2 = invocation.getParameters();
                            anonymousClass1.L$0 = c184562;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 2;
                            objInvoke = executeAdViewerRequest2.invoke(requestType, parameters2, anonymousClass1);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            c184563 = c184562;
                            HttpResponse httpResponse3 = (HttpResponse) objInvoke;
                            body = httpResponse3.getBody();
                            if (body instanceof String) {
                                str5 = (String) body;
                            } else if (body instanceof byte[]) {
                                str5 = new String((byte[]) body, Charsets.UTF_8);
                            } else {
                                str5 = null;
                            }
                            List listQ7 = CollectionsKt.m151045q(str, httpResponse3.getUrlString(), str5, Boxing.m151437e(httpResponse3.getStatusCode()), HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(httpResponse3.getHeaders()));
                            webViewBridge = c184563.this$0.bridge;
                            onWebRequestComplete = new OnWebRequestComplete(listQ7);
                            anonymousClass1.L$0 = c184563;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 3;
                            if (webViewBridge.sendEvent(onWebRequestComplete, anonymousClass1) == objF) {
                                return objF;
                            }
                            flowCollector2 = flowCollector;
                            flowCollector3 = flowCollector2;
                            obj2 = null;
                            unit = Unit.f175455a;
                            anonymousClass1.L$0 = obj2;
                            anonymousClass1.L$1 = obj2;
                            anonymousClass1.L$2 = obj2;
                            anonymousClass1.L$3 = obj2;
                            anonymousClass1.label = 5;
                            if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                        throw new IllegalStateException("Unexpected location: " + invocation.getLocation());
                    }
                    if (iHashCode == -445801745 && location.equals(ExposedFunctionLocation.REQUEST_GET)) {
                        requestType = RequestType.GET;
                        try {
                            ExecuteAdViewerRequest executeAdViewerRequest3 = c184562.this$0.executeAdViewerRequest;
                            Object[] parameters3 = invocation.getParameters();
                            anonymousClass1.L$0 = c184562;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 2;
                            objInvoke = executeAdViewerRequest3.invoke(requestType, parameters3, anonymousClass1);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            c184563 = c184562;
                            HttpResponse httpResponse4 = (HttpResponse) objInvoke;
                            body = httpResponse4.getBody();
                            if (body instanceof String) {
                                str5 = (String) body;
                            } else if (body instanceof byte[]) {
                                str5 = new String((byte[]) body, Charsets.UTF_8);
                            } else {
                                str5 = null;
                            }
                            List listQ8 = CollectionsKt.m151045q(str, httpResponse4.getUrlString(), str5, Boxing.m151437e(httpResponse4.getStatusCode()), HttpResponseHeaderToJSONArrayKt.toResponseHeadersMap(httpResponse4.getHeaders()));
                            webViewBridge = c184563.this$0.bridge;
                            onWebRequestComplete = new OnWebRequestComplete(listQ8);
                            anonymousClass1.L$0 = c184563;
                            anonymousClass1.L$1 = flowCollector;
                            anonymousClass1.L$2 = str2;
                            anonymousClass1.L$3 = str;
                            anonymousClass1.label = 3;
                            if (webViewBridge.sendEvent(onWebRequestComplete, anonymousClass1) == objF) {
                                return objF;
                            }
                            flowCollector2 = flowCollector;
                            flowCollector3 = flowCollector2;
                            obj2 = null;
                            unit = Unit.f175455a;
                            anonymousClass1.L$0 = obj2;
                            anonymousClass1.L$1 = obj2;
                            anonymousClass1.L$2 = obj2;
                            anonymousClass1.L$3 = obj2;
                            anonymousClass1.label = 5;
                            if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                return objF;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            c184563 = c184562;
                            str3 = str;
                            str4 = str2;
                            message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            List listQ9 = CollectionsKt.m151045q(str3, str4, message);
                            webViewBridge2 = c184563.this$0.bridge;
                            onWebRequestFailed = new OnWebRequestFailed(listQ9);
                            anonymousClass1.L$0 = flowCollector;
                            obj2 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 4;
                            if (webViewBridge2.sendEvent(onWebRequestFailed, anonymousClass1) == objF) {
                                return objF;
                            }
                            flowCollector3 = flowCollector;
                            unit = Unit.f175455a;
                            anonymousClass1.L$0 = obj2;
                            anonymousClass1.L$1 = obj2;
                            anonymousClass1.L$2 = obj2;
                            anonymousClass1.L$3 = obj2;
                            anonymousClass1.label = 5;
                            if (flowCollector3.emit(unit, anonymousClass1) == objF) {
                                return objF;
                            }
                            return Unit.f175455a;
                        }
                    }
                    throw new IllegalStateException("Unexpected location: " + invocation.getLocation());
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = flow6.collect(new C184562(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.onRequestEvents = flow7;
        Storage.INSTANCE.addStorageEventCallback(function1);
        AdPlayer.Companion companion = AdPlayer.INSTANCE;
        FlowKt.m159080L(FlowKt.m159085Q(flow5, new C184341(companion.getBroadcastEventChannel())), getScope());
        FlowKt.m159080L(flow7, getScope());
        FlowKt.m159080L(FlowKt.m159085Q(companion.getBroadcastEventChannel(), new C184352(this)), getScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object sendEvent(Function0<? extends WebViewEvent> function0, Continuation<? super Unit> continuation) {
        C184401 c184401;
        Function0<? extends WebViewEvent> function1;
        WebViewAdPlayer webViewAdPlayer;
        if (continuation instanceof C184401) {
            c184401 = (C184401) continuation;
            int i3 = c184401.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c184401.label = i3 - Integer.MIN_VALUE;
            } else {
                c184401 = new C184401(continuation);
            }
        } else {
            c184401 = new C184401(continuation);
        }
        Object objM159092X = c184401.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c184401.label;
        if (i4 != 0) {
            if (i4 == 1) {
                function1 = (Function0) c184401.L$1;
                webViewAdPlayer = (WebViewAdPlayer) c184401.L$0;
                ResultKt.m150695b(objM159092X);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM159092X);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM159092X);
        Flow<LoadEvent> onLoadEvent = getOnLoadEvent();
        c184401.L$0 = this;
        function1 = function0;
        c184401.L$1 = function1;
        c184401.label = 1;
        objM159092X = FlowKt.m159092X(onLoadEvent, c184401);
        if (objM159092X == objF) {
            return objF;
        }
        webViewAdPlayer = this;
        LoadEvent loadEvent = (LoadEvent) objM159092X;
        if (loadEvent instanceof LoadEvent.Error) {
            LoadEvent.Error error = (LoadEvent.Error) loadEvent;
            SendDiagnosticEvent.DefaultImpls.invoke$default(webViewAdPlayer.sendDiagnosticEvent, "bridge_send_event_failed", null, MapsKt.m151210o(TuplesKt.m150704a("reason", "adviewer"), TuplesKt.m150704a("reason_debug", error.getMessage()), TuplesKt.m150704a("reason_code", String.valueOf(error.getErrorCode()))), null, null, 26, null);
            return Unit.f175455a;
        }
        WebViewEvent webViewEvent = (WebViewEvent) function1.invoke();
        WebViewBridge webViewBridge = webViewAdPlayer.bridge;
        c184401.L$0 = null;
        c184401.L$1 = null;
        c184401.label = 2;
        if (webViewBridge.sendEvent(webViewEvent, c184401) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @CallSuper
    @Nullable
    public Object destroy(@NotNull Continuation<? super Unit> continuation) {
        return AdPlayer.DefaultImpls.destroy(this, continuation);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.isCompletedManually.setValue(Boolean.TRUE);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public Flow<LoadEvent> getOnLoadEvent() {
        return this.onLoadEvent;
    }

    @NotNull
    public final Flow<Unit> getOnRequestEvents() {
        return this.onRequestEvents;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public Flow<ShowEvent> getOnShowEvent() {
        return this.onShowEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public CoroutineScope getScope() {
        return this.scope;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public Flow<Pair<byte[], Integer>> getUpdateCampaignState() {
        return this.updateCampaignState;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object onAllowedPiiChange(@NotNull final byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.onAllowedPiiChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                Intrinsics.m151743i(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnAllowedPiiChangeEvent(strEncodeToString);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object onBroadcastEvent(@NotNull final String str, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.onBroadcastEvent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject(str);
                String eventType = jSONObject.getString("eventType");
                String strOptString = jSONObject.optString("data");
                Intrinsics.m151743i(eventType, "eventType");
                return new OnBroadcastEvent(eventType, strOptString);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x0138  */
    /* JADX WARN: Code duplicated, block: B:40:0x015c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object requestShow(@Nullable Map<String, ? extends Object> map, @NotNull Continuation<? super Unit> continuation) throws JSONException {
        C184381 c184381;
        JSONObject jSONObject;
        String str;
        WebViewAdPlayer webViewAdPlayer;
        Map<String, ? extends Object> map2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        Map<String, ? extends Object> map3;
        WebViewAdPlayer webViewAdPlayer2;
        String str2;
        JSONObject jSONObject6;
        WebViewBridge webViewBridge;
        Object[] objArr;
        LinkedHashMap linkedHashMap;
        if (continuation instanceof C184381) {
            c184381 = (C184381) continuation;
            int i3 = c184381.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c184381.label = i3 - Integer.MIN_VALUE;
            } else {
                c184381 = new C184381(continuation);
            }
        } else {
            c184381 = new C184381(continuation);
        }
        Object privacy = c184381.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c184381.label;
        if (i4 != 0) {
            if (i4 == 1) {
                jSONObject2 = (JSONObject) c184381.L$5;
                String str3 = (String) c184381.L$4;
                JSONObject jSONObject7 = (JSONObject) c184381.L$3;
                jSONObject3 = (JSONObject) c184381.L$2;
                map2 = (Map) c184381.L$1;
                webViewAdPlayer = (WebViewAdPlayer) c184381.L$0;
                ResultKt.m150695b(privacy);
                str = str3;
                jSONObject = jSONObject7;
            } else if (i4 == 2) {
                jSONObject6 = (JSONObject) c184381.L$5;
                str2 = (String) c184381.L$4;
                jSONObject4 = (JSONObject) c184381.L$3;
                jSONObject5 = (JSONObject) c184381.L$2;
                map3 = (Map) c184381.L$1;
                webViewAdPlayer2 = (WebViewAdPlayer) c184381.L$0;
                ResultKt.m150695b(privacy);
                jSONObject6.put(str2, ProtobufExtensionsKt.toBase64((ByteString) privacy));
                ByteString byteString = ((AllowedPiiOuterClass.AllowedPii) webViewAdPlayer2.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
                Intrinsics.m151743i(byteString, "deviceInfoRepository.all…dPii.value.toByteString()");
                jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64(byteString));
                if (map3 != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
                        if (!Intrinsics.m151739e(entry.getKey(), "objectId")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        jSONObject4.put("showOptions", new JSONObject(linkedHashMap));
                    }
                }
                webViewBridge = webViewAdPlayer2.bridge;
                objArr = new Object[]{jSONObject5};
                c184381.L$0 = null;
                c184381.L$1 = null;
                c184381.L$2 = null;
                c184381.L$3 = null;
                c184381.L$4 = null;
                c184381.L$5 = null;
                c184381.label = 3;
                if (webViewBridge.request(C14170v8.h.f104145K, C13467f5.f100134u, objArr, c184381) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(privacy);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(privacy);
        DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo = this.deviceInfoRepository.getDynamicDeviceInfo();
        jSONObject = new JSONObject();
        jSONObject.put("orientation", this.deviceInfoRepository.getOrientation());
        jSONObject.put(C14170v8.i.f104277t, this.deviceInfoRepository.getConnectionTypeStr());
        jSONObject.put("isMuted", this.deviceInfoRepository.getRingerMode() != 2);
        jSONObject.put("volume", dynamicDeviceInfo.getAndroid().getVolume());
        SessionRepository sessionRepository = this.sessionRepository;
        c184381.L$0 = this;
        c184381.L$1 = map;
        c184381.L$2 = jSONObject;
        c184381.L$3 = jSONObject;
        str = "privacy";
        c184381.L$4 = "privacy";
        c184381.L$5 = jSONObject;
        c184381.label = 1;
        privacy = sessionRepository.getPrivacy(c184381);
        if (privacy == objF) {
            return objF;
        }
        webViewAdPlayer = this;
        map2 = map;
        jSONObject2 = jSONObject;
        jSONObject3 = jSONObject2;
        jSONObject2.put(str, ProtobufExtensionsKt.toBase64((ByteString) privacy));
        SessionRepository sessionRepository2 = webViewAdPlayer.sessionRepository;
        c184381.L$0 = webViewAdPlayer;
        c184381.L$1 = map2;
        c184381.L$2 = jSONObject3;
        c184381.L$3 = jSONObject;
        c184381.L$4 = "privacyFsm";
        c184381.L$5 = jSONObject;
        c184381.label = 2;
        Object privacyFsm = sessionRepository2.getPrivacyFsm(c184381);
        if (privacyFsm == objF) {
            return objF;
        }
        jSONObject4 = jSONObject;
        jSONObject5 = jSONObject3;
        map3 = map2;
        webViewAdPlayer2 = webViewAdPlayer;
        str2 = "privacyFsm";
        privacy = privacyFsm;
        jSONObject6 = jSONObject4;
        jSONObject6.put(str2, ProtobufExtensionsKt.toBase64((ByteString) privacy));
        ByteString byteString2 = ((AllowedPiiOuterClass.AllowedPii) webViewAdPlayer2.deviceInfoRepository.getAllowedPii().getValue()).toByteString();
        Intrinsics.m151743i(byteString2, "deviceInfoRepository.all…dPii.value.toByteString()");
        jSONObject4.put("allowedPii", ProtobufExtensionsKt.toBase64(byteString2));
        if (map3 != null) {
            linkedHashMap = new LinkedHashMap();
            while (r14.hasNext()) {
                if (!Intrinsics.m151739e(entry.getKey(), "objectId")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                jSONObject4.put("showOptions", new JSONObject(linkedHashMap));
            }
        }
        webViewBridge = webViewAdPlayer2.bridge;
        objArr = new Object[]{jSONObject5};
        c184381.L$0 = null;
        c184381.L$1 = null;
        c184381.L$2 = null;
        c184381.L$3 = null;
        c184381.L$4 = null;
        c184381.L$5 = null;
        c184381.label = 3;
        if (webViewBridge.request(C14170v8.h.f104145K, C13467f5.f100134u, objArr, c184381) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendActivityDestroyed(@NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendActivityDestroyed.2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                return new OnActivityDestroyedEvent();
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendFocusChange(final boolean z2, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendFocusChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                return new OnFocusChangeEvent(z2);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendMuteChange(final boolean z2, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendMuteChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                return new OnMuteChangeEvent(z2);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendPrivacyFsmChange(@NotNull final byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendPrivacyFsmChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                Intrinsics.m151743i(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnPrivacyFsmChangeEvent(strEncodeToString);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendUserConsentChange(@NotNull final byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendUserConsentChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                Intrinsics.m151743i(strEncodeToString, "encodeToString(value, Base64.NO_WRAP)");
                return new OnUserConsentChangeEvent(strEncodeToString);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendVisibilityChange(final boolean z2, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendVisibilityChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                return new OnVisibilityChangeEvent(z2);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendVolumeChange(final double d3, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0<WebViewEvent>() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer.sendVolumeChange.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WebViewEvent invoke() {
                return new OnVolumeChangeEvent(d3);
            }
        }, continuation);
        return objSendEvent == IntrinsicsKt.m151432f() ? objSendEvent : Unit.f175455a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(@NotNull ShowOptions showOptions) {
        AdPlayer.DefaultImpls.show(this, showOptions);
    }
}
