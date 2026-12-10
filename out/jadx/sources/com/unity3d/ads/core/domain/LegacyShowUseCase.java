package com.unity3d.ads.core.domain;

import android.content.Context;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.protobuf.ByteString;
import com.json.C13467f5;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.EmbeddableAdPlayer;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.FlowExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.ShowStatusExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import gatewayprotocol.p375v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.p375v1.OperativeEventErrorDataKt;
import gatewayprotocol.p375v1.OperativeEventRequestOuterClass;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 B2\u00020\u0001:\u0001BB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J5\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170$2\u0006\u0010%\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010)J\u0011\u0010*\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010+J5\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0086Bø\u0001\u0000¢\u0006\u0002\u0010/J)\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u00104J)\u00105\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106J1\u00107\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00108\u001a\u0002092\u0006\u0010\u001f\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010:J`\u0010;\u001a:\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010<2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0002\u0010?J\u0011\u0010@\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010+J)\u0010A\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0002\u00106R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006C"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", C13467f5.f100134u, "Lcom/unity3d/ads/core/domain/Show;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getInitializationState", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/Show;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "hasStarted", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "placement", "", "timeoutCancellationRequested", "unityAdsShowOptions", "Lcom/unity3d/ads/UnityAdsShowOptions;", "bannerLeftApplication", "", "startTime", "Lkotlin/time/TimeMark;", "listeners", "Lcom/unity3d/ads/core/data/model/Listeners;", "cancelTimeout", "getOpportunityId", "getTags", "", "diagnosticReason", "code", "", "debugMessage", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/Map;", "getTmpAdObject", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;Lcom/unity3d/ads/core/data/model/Listeners;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendOperativeError", "operativeEvent", "Lgatewayprotocol/v1/OperativeEventRequestOuterClass$OperativeEventErrorType;", "operativeMessage", "(Lgatewayprotocol/v1/OperativeEventRequestOuterClass$OperativeEventErrorType;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showClicked", "(Lkotlin/time/TimeMark;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/Listeners;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showCompleted", "status", "Lcom/unity3d/ads/adplayer/model/ShowStatus;", "(Lkotlin/time/TimeMark;Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ShowStatus;Lcom/unity3d/ads/core/data/model/Listeners;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showError", "Lkotlin/Function6;", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/time/TimeMark;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/Listeners;)Lkotlin/jvm/functions/Function6;", "showStart", "showStarted", "Companion", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LegacyShowUseCase {

    @NotNull
    public static final String KEY_OBJECT_ID = "objectId";

    @NotNull
    public static final String MESSAGE_AD_PLAYER_UNAVAILABLE = "Ad player is unavailable.";

    @NotNull
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";

    @NotNull
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";

    @NotNull
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";

    @NotNull
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";

    @NotNull
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";

    @NotNull
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    private static volatile boolean isFullscreenAdShowing;

    @Nullable
    private AdObject adObject;

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private final GetInitializationState getInitializationState;

    @NotNull
    private final GetOperativeEventApi getOperativeEventApi;

    @NotNull
    private final MutableStateFlow<Boolean> hasStarted;

    @Nullable
    private String placement;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final Show show;

    @NotNull
    private final MutableStateFlow<Boolean> timeoutCancellationRequested;

    @Nullable
    private UnityAdsShowOptions unityAdsShowOptions;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$getTmpAdObject$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase", m151441f = "LegacyShowUseCase.kt", m151442l = {291}, m151443m = "getTmpAdObject")
    static final class C185441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185441(Continuation<? super C185441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.getTmpAdObject(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase", m151441f = "LegacyShowUseCase.kt", m151442l = {80, 85, 90, 96, 101, 104, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 116, 121, 152}, m151443m = "invoke")
    static final class C185451 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C185451(Continuation<? super C185451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.invoke(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2 */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Lkotlin/Function0;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2", m151441f = "LegacyShowUseCase.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_E_AC3, 141, 142}, m151443m = "invokeSuspend")
    static final class C185462 extends SuspendLambda implements Function2<Function0<? extends Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ String $placement;
        final /* synthetic */ Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> $reportShowError;
        final /* synthetic */ boolean $useTimeout;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C185462(boolean z2, AdObject adObject, boolean z3, Function6<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> function6, String str, Continuation<? super C185462> continuation) {
            super(2, continuation);
            this.$isBanner = z2;
            this.$adObject = adObject;
            this.$useTimeout = z3;
            this.$reportShowError = function6;
            this.$placement = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C185462 c185462 = LegacyShowUseCase.this.new C185462(this.$isBanner, this.$adObject, this.$useTimeout, this.$reportShowError, this.$placement, continuation);
            c185462.L$0 = obj;
            return c185462;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull Function0<Unit> function0, @Nullable Continuation<? super Unit> continuation) {
            return ((C185462) create(function0, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Function0 function0;
            Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> function6;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String str;
            Function0 function1;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    function0 = (Function0) this.L$0;
                    ResultKt.m150695b(obj);
                } else if (i3 == 2) {
                    function0 = (Function0) this.L$0;
                    ResultKt.m150695b(obj);
                    function6 = this.$reportShowError;
                    unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                    str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                    this.L$0 = function0;
                    this.label = 3;
                    if (function6.invoke("timeout", unityAdsShowError, str, null, null, this) == objF) {
                        return objF;
                    }
                    function1 = function0;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function1 = (Function0) this.L$0;
                    ResultKt.m150695b(obj);
                }
                function1.invoke();
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            function0 = (Function0) this.L$0;
            if (((Boolean) LegacyShowUseCase.this.hasStarted.getValue()).booleanValue() || ((Boolean) LegacyShowUseCase.this.timeoutCancellationRequested.getValue()).booleanValue() || this.$isBanner) {
                return Unit.f175455a;
            }
            LegacyShowUseCase legacyShowUseCase = LegacyShowUseCase.this;
            OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
            AdObject adObject = this.$adObject;
            this.L$0 = function0;
            this.label = 1;
            if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, "timeout", adObject, this) == objF) {
                return objF;
            }
            if (this.$useTimeout) {
                Show show = LegacyShowUseCase.this.show;
                AdObject adObject2 = this.$adObject;
                this.L$0 = function0;
                this.label = 2;
                if (show.terminate(adObject2, this) == objF) {
                    return objF;
                }
                function6 = this.$reportShowError;
                unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                this.L$0 = function0;
                this.label = 3;
                if (function6.invoke("timeout", unityAdsShowError, str, null, null, this) == objF) {
                    return objF;
                }
                function1 = function0;
                function1.invoke();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "it", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3", m151441f = "LegacyShowUseCase.kt", m151442l = {147}, m151443m = "invokeSuspend")
    static final class C185473 extends SuspendLambda implements Function3<FlowCollector<? super ShowEvent>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> $reportShowError;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C185473(Function6<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> function6, boolean z2, Continuation<? super C185473> continuation) {
            super(3, continuation);
            this.$reportShowError = function6;
            this.$isBanner = z2;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super ShowEvent> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C185473 c185473 = new C185473(this.$reportShowError, this.$isBanner, continuation);
            c185473.L$0 = th;
            return c185473.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Throwable th = (Throwable) this.L$0;
                Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> function6 = this.$reportShowError;
                UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                this.label = 1;
                if (function6.invoke("uncaught_exception", unityAdsShowError, message, null, null, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (!this.$isBanner) {
                LegacyShowUseCase.isFullscreenAdShowing = false;
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"<anonymous>", "", "it", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "emit", "(Lcom/unity3d/ads/core/data/model/ShowEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class C185484<T> implements FlowCollector {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $placement;
        final /* synthetic */ Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> $reportShowError;
        final /* synthetic */ long $startTime;

        /* JADX WARN: Multi-variable type inference failed */
        C185484(long j3, String str, Listeners listeners, AdObject adObject, Function6<? super String, ? super UnityAds.UnityAdsShowError, ? super String, ? super Integer, ? super String, ? super Continuation<? super Unit>, ? extends Object> function6) {
            this.$startTime = j3;
            this.$placement = str;
            this.$listeners = listeners;
            this.$adObject = adObject;
            this.$reportShowError = function6;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00ff A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Nullable
        public final Object emit(@NotNull ShowEvent showEvent, @NotNull Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$1;
            C185484<T> c185484;
            Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> function6;
            String reason;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String message;
            Integer numM151437e;
            String message2;
            if (continuation instanceof LegacyShowUseCase$invoke$4$emit$1) {
                legacyShowUseCase$invoke$4$emit$1 = (LegacyShowUseCase$invoke$4$emit$1) continuation;
                int i3 = legacyShowUseCase$invoke$4$emit$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    legacyShowUseCase$invoke$4$emit$1.label = i3 - Integer.MIN_VALUE;
                } else {
                    legacyShowUseCase$invoke$4$emit$1 = new LegacyShowUseCase$invoke$4$emit$1(this, continuation);
                }
            } else {
                legacyShowUseCase$invoke$4$emit$1 = new LegacyShowUseCase$invoke$4$emit$1(this, continuation);
            }
            LegacyShowUseCase$invoke$4$emit$1 legacyShowUseCase$invoke$4$emit$2 = legacyShowUseCase$invoke$4$emit$1;
            Object obj = legacyShowUseCase$invoke$4$emit$2.result;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = legacyShowUseCase$invoke$4$emit$2.label;
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                if (showEvent instanceof ShowEvent.Started) {
                    LegacyShowUseCase legacyShowUseCase = LegacyShowUseCase.this;
                    TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b = TimeSource.Monotonic.ValueTimeMark.m158199b(this.$startTime);
                    String str = this.$placement;
                    Listeners listeners = this.$listeners;
                    legacyShowUseCase$invoke$4$emit$2.label = 1;
                    if (legacyShowUseCase.showStarted(valueTimeMarkM158199b, str, listeners, legacyShowUseCase$invoke$4$emit$2) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (showEvent instanceof ShowEvent.Clicked) {
                    LegacyShowUseCase legacyShowUseCase2 = LegacyShowUseCase.this;
                    TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b2 = TimeSource.Monotonic.ValueTimeMark.m158199b(this.$startTime);
                    String str2 = this.$placement;
                    Listeners listeners2 = this.$listeners;
                    legacyShowUseCase$invoke$4$emit$2.label = 2;
                    if (legacyShowUseCase2.showClicked(valueTimeMarkM158199b2, str2, listeners2, legacyShowUseCase$invoke$4$emit$2) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (showEvent instanceof ShowEvent.Completed) {
                    LegacyShowUseCase legacyShowUseCase3 = LegacyShowUseCase.this;
                    TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b3 = TimeSource.Monotonic.ValueTimeMark.m158199b(this.$startTime);
                    String str3 = this.$placement;
                    ShowStatus status = ((ShowEvent.Completed) showEvent).getStatus();
                    Listeners listeners3 = this.$listeners;
                    legacyShowUseCase$invoke$4$emit$2.label = 3;
                    if (legacyShowUseCase3.showCompleted(valueTimeMarkM158199b3, str3, status, listeners3, legacyShowUseCase$invoke$4$emit$2) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (!(showEvent instanceof ShowEvent.Error)) {
                    if (showEvent instanceof ShowEvent.CancelTimeout) {
                        LegacyShowUseCase.this.cancelTimeout(TimeSource.Monotonic.ValueTimeMark.m158199b(this.$startTime));
                    } else if (showEvent instanceof ShowEvent.LeftApplication) {
                        LegacyShowUseCase.this.bannerLeftApplication(TimeSource.Monotonic.ValueTimeMark.m158199b(this.$startTime), this.$placement, this.$listeners);
                    }
                    return Unit.f175455a;
                }
                LegacyShowUseCase legacyShowUseCase4 = LegacyShowUseCase.this;
                OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED;
                String message3 = ((ShowEvent.Error) showEvent).getMessage();
                AdObject adObject = this.$adObject;
                legacyShowUseCase$invoke$4$emit$2.L$0 = this;
                legacyShowUseCase$invoke$4$emit$2.L$1 = showEvent;
                legacyShowUseCase$invoke$4$emit$2.label = 4;
                if (legacyShowUseCase4.sendOperativeError(operativeEventErrorType, message3, adObject, legacyShowUseCase$invoke$4$emit$2) == objF) {
                    return objF;
                }
                c185484 = this;
                function6 = c185484.$reportShowError;
                ShowEvent.Error error = (ShowEvent.Error) showEvent;
                reason = error.getReason();
                unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                message = error.getMessage();
                numM151437e = Boxing.m151437e(error.getErrorCode());
                message2 = error.getMessage();
                legacyShowUseCase$invoke$4$emit$2.L$0 = null;
                legacyShowUseCase$invoke$4$emit$2.L$1 = null;
                legacyShowUseCase$invoke$4$emit$2.label = 5;
                if (function6.invoke(reason, unityAdsShowError, message, numM151437e, message2, legacyShowUseCase$invoke$4$emit$2) == objF) {
                    return objF;
                }
            } else {
                if (i4 == 1) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i4 == 2) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i4 == 3) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i4 == 4) {
                    showEvent = (ShowEvent) legacyShowUseCase$invoke$4$emit$2.L$1;
                    c185484 = (C185484) legacyShowUseCase$invoke$4$emit$2.L$0;
                    ResultKt.m150695b(obj);
                    function6 = c185484.$reportShowError;
                    ShowEvent.Error error2 = (ShowEvent.Error) showEvent;
                    reason = error2.getReason();
                    unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    message = error2.getMessage();
                    numM151437e = Boxing.m151437e(error2.getErrorCode());
                    message2 = error2.getMessage();
                    legacyShowUseCase$invoke$4$emit$2.L$0 = null;
                    legacyShowUseCase$invoke$4$emit$2.L$1 = null;
                    legacyShowUseCase$invoke$4$emit$2.label = 5;
                    if (function6.invoke(reason, unityAdsShowError, message, numM151437e, message2, legacyShowUseCase$invoke$4$emit$2) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            }
            return Unit.f175455a;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((ShowEvent) obj, (Continuation<? super Unit>) continuation);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showClicked$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showClicked$2", m151441f = "LegacyShowUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C185492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $placement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185492(Listeners listeners, String str, Continuation<? super C185492> continuation) {
            super(2, continuation);
            this.$listeners = listeners;
            this.$placement = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C185492(this.$listeners, this.$placement, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185492) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.$listeners.onClick(this.$placement);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showCompleted$2 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showCompleted$2", m151441f = "LegacyShowUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C185502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $placement;
        final /* synthetic */ ShowStatus $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185502(Listeners listeners, String str, ShowStatus showStatus, Continuation<? super C185502> continuation) {
            super(2, continuation);
            this.$listeners = listeners;
            this.$placement = str;
            this.$status = showStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C185502(this.$listeners, this.$placement, this.$status, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185502) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.$listeners.onComplete(this.$placement, ShowStatusExtensionsKt.toUnityAdsShowCompletionState(this.$status));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "diagnosticReason", "", "reason", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", PglCryptUtils.KEY_MESSAGE, "code", "", "debugMessage"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1", m151441f = "LegacyShowUseCase.kt", m151442l = {272}, m151443m = "invokeSuspend")
    static final class C185511 extends SuspendLambda implements Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $placement;
        final /* synthetic */ TimeMark $startTime;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ Object L$4;
        int label;
        final /* synthetic */ LegacyShowUseCase this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1$1", m151441f = "LegacyShowUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Listeners $listeners;
            final /* synthetic */ String $message;
            final /* synthetic */ String $placement;
            final /* synthetic */ UnityAds.UnityAdsShowError $reason;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$listeners = listeners;
                this.$placement = str;
                this.$reason = unityAdsShowError;
                this.$message = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$listeners, this.$placement, this.$reason, this.$message, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.m151432f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.$listeners.onError(this.$placement, this.$reason, this.$message);
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185511(String str, LegacyShowUseCase legacyShowUseCase, TimeMark timeMark, Listeners listeners, Continuation<? super C185511> continuation) {
            super(6, continuation);
            this.$placement = str;
            this.this$0 = legacyShowUseCase;
            this.$startTime = timeMark;
            this.$listeners = listeners;
        }

        @Override // kotlin.jvm.functions.Function6
        @Nullable
        public final Object invoke(@NotNull String str, @NotNull UnityAds.UnityAdsShowError unityAdsShowError, @NotNull String str2, @Nullable Integer num, @Nullable String str3, @Nullable Continuation<? super Unit> continuation) {
            C185511 c185511 = new C185511(this.$placement, this.this$0, this.$startTime, this.$listeners, continuation);
            c185511.L$0 = str;
            c185511.L$1 = unityAdsShowError;
            c185511.L$2 = str2;
            c185511.L$3 = num;
            c185511.L$4 = str3;
            return c185511.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                String str = (String) this.L$0;
                UnityAds.UnityAdsShowError unityAdsShowError = (UnityAds.UnityAdsShowError) this.L$1;
                String str2 = (String) this.L$2;
                Integer num = (Integer) this.L$3;
                String str3 = (String) this.L$4;
                DeviceLog.debug("Unity Ads Show Failed for placement " + this.$placement);
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "native_show_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(this.$startTime)), this.this$0.getTags(str, num, str3), null, this.this$0.adObject, 8, null);
                CoroutineDispatcher coroutineDispatcher = this.this$0.dispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$listeners, this.$placement, unityAdsShowError, str2, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 1;
                if (BuildersKt.m158288g(coroutineDispatcher, anonymousClass1, this) == objF) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showStart$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase", m151441f = "LegacyShowUseCase.kt", m151442l = {245}, m151443m = "showStart")
    static final class C185521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C185521(Continuation<? super C185521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.showStart(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showStarted$2 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showStarted$2", m151441f = "LegacyShowUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C185532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $placement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185532(Listeners listeners, String str, Continuation<? super C185532> continuation) {
            super(2, continuation);
            this.$listeners = listeners;
            this.$placement = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C185532(this.$listeners, this.$placement, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185532) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.$listeners.onStart(this.$placement);
            return Unit.f175455a;
        }
    }

    public LegacyShowUseCase(@NotNull CoroutineDispatcher dispatcher, @NotNull Show show, @NotNull AdRepository adRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull GetOperativeEventApi getOperativeEventApi, @NotNull GetInitializationState getInitializationState, @NotNull SessionRepository sessionRepository) {
        Intrinsics.m151744j(dispatcher, "dispatcher");
        Intrinsics.m151744j(show, "show");
        Intrinsics.m151744j(adRepository, "adRepository");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.m151744j(getOperativeEventApi, "getOperativeEventApi");
        Intrinsics.m151744j(getInitializationState, "getInitializationState");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        this.dispatcher = dispatcher;
        this.show = show;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        Boolean bool = Boolean.FALSE;
        this.hasStarted = StateFlowKt.m159308a(bool);
        this.timeoutCancellationRequested = StateFlowKt.m159308a(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bannerLeftApplication(TimeMark startTime, String placement, Listeners listeners) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Show Left Application for placement " + placement);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_left_app", Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), null, null, this.adObject, 12, null);
        listeners.onLeftApplication(placement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTimeout(TimeMark startTime) {
        this.timeoutCancellationRequested.setValue(Boolean.TRUE);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_cancel_timeout", Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), null, null, this.adObject, 12, null);
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) {
        Object objOpt;
        JSONObject data = unityAdsShowOptions.getData();
        try {
            return UUID.fromString((data == null || (objOpt = data.opt("objectId")) == null) ? null : objOpt.toString()).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(String diagnosticReason, Integer code, String debugMessage) {
        Map<String, String> mapR = MapsKt.m151213r(TuplesKt.m150704a("operation", OperationType.SHOW.toString()), TuplesKt.m150704a("reason", diagnosticReason), TuplesKt.m150704a("show_has_started", String.valueOf(((Boolean) this.hasStarted.getValue()).booleanValue())));
        if (code != null) {
            mapR.put("reason_code", String.valueOf(code.intValue()));
        }
        if (debugMessage != null) {
            mapR.put("reason_debug", debugMessage);
        }
        return mapR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTmpAdObject(Continuation<? super AdObject> continuation) {
        C185441 c185441;
        LegacyShowUseCase legacyShowUseCase;
        ByteString iSO8859ByteString;
        if (continuation instanceof C185441) {
            c185441 = (C185441) continuation;
            int i3 = c185441.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185441.label = i3 - Integer.MIN_VALUE;
            } else {
                c185441 = new C185441(continuation);
            }
        } else {
            c185441 = new C185441(continuation);
        }
        Object ad = c185441.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185441.label;
        if (i4 == 0) {
            ResultKt.m150695b(ad);
            UnityAdsShowOptions unityAdsShowOptions = this.unityAdsShowOptions;
            UUID uuidFromString = UUID.fromString(unityAdsShowOptions != null ? getOpportunityId(unityAdsShowOptions) : null);
            Intrinsics.m151743i(uuidFromString, "fromString(opportunityId)");
            ByteString byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
            AdRepository adRepository = this.adRepository;
            c185441.L$0 = this;
            c185441.label = 1;
            ad = adRepository.getAd(byteString, c185441);
            if (ad == objF) {
                return objF;
            }
            legacyShowUseCase = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            legacyShowUseCase = (LegacyShowUseCase) c185441.L$0;
            ResultKt.m150695b(ad);
        }
        AdObject adObject = (AdObject) ad;
        if (adObject != null) {
            return adObject;
        }
        UnityAdsShowOptions unityAdsShowOptions2 = legacyShowUseCase.unityAdsShowOptions;
        if (unityAdsShowOptions2 == null) {
            unityAdsShowOptions2 = new UnityAdsShowOptions();
        }
        String opportunityId = legacyShowUseCase.getOpportunityId(unityAdsShowOptions2);
        if (opportunityId == null || (iSO8859ByteString = ProtobufExtensionsKt.toISO8859ByteString(opportunityId)) == null) {
            iSO8859ByteString = ByteString.EMPTY;
        }
        ByteString byteString2 = iSO8859ByteString;
        Intrinsics.m151743i(byteString2, "getOpportunityId(showOpt…ing() ?: ByteString.EMPTY");
        String str = legacyShowUseCase.placement;
        if (str == null) {
            str = "";
        }
        ByteString EMPTY = ByteString.EMPTY;
        Intrinsics.m151743i(EMPTY, "EMPTY");
        return new AdObject(byteString2, str, EMPTY, null, null, new UnityAdsLoadOptions(), Boxing.m151433a(false), DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_UNSPECIFIED, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendOperativeError(OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String str, AdObject adObject, Continuation<? super Unit> continuation) {
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.INSTANCE;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(operativeEventErrorType);
        dsl_create.setMessage(str);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SHOW_ERROR;
        ByteString byteString = operativeEventErrorData_build.toByteString();
        Intrinsics.m151743i(byteString, "errorData.toByteString()");
        Object objInvoke = getOperativeEventApi.invoke(operativeEventType, adObject, byteString, continuation);
        return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showClicked(TimeMark timeMark, String str, Listeners listeners, Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Show Clicked for placement " + str);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_clicked", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(timeMark)), null, null, this.adObject, 12, null);
        Object objM158288g = BuildersKt.m158288g(this.dispatcher, new C185492(listeners, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showCompleted(TimeMark timeMark, String str, ShowStatus showStatus, Listeners listeners, Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Show Completed for placement " + str);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_success_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(timeMark)), null, null, this.adObject, 12, null);
        Object objM158288g = BuildersKt.m158288g(this.dispatcher, new C185502(listeners, str, showStatus, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    private final Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> showError(TimeMark startTime, String placement, Listeners listeners) {
        return new C185511(placement, this, startTime, listeners, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object showStart(Continuation<? super Unit> continuation) {
        C185521 c185521;
        String str;
        SendDiagnosticEvent sendDiagnosticEvent;
        if (continuation instanceof C185521) {
            c185521 = (C185521) continuation;
            int i3 = c185521.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185521.label = i3 - Integer.MIN_VALUE;
            } else {
                c185521 = new C185521(continuation);
            }
        } else {
            c185521 = new C185521(continuation);
        }
        Object obj = c185521.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185521.label;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            SendDiagnosticEvent sendDiagnosticEvent2 = this.sendDiagnosticEvent;
            c185521.L$0 = sendDiagnosticEvent2;
            c185521.L$1 = "native_show_started";
            c185521.label = 1;
            Object tmpAdObject = getTmpAdObject(c185521);
            if (tmpAdObject == objF) {
                return objF;
            }
            str = "native_show_started";
            sendDiagnosticEvent = sendDiagnosticEvent2;
            obj = tmpAdObject;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c185521.L$1;
            sendDiagnosticEvent = (SendDiagnosticEvent) c185521.L$0;
            ResultKt.m150695b(obj);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, null, null, null, (AdObject) obj, 14, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showStarted(TimeMark timeMark, String str, Listeners listeners, Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        DeviceLog.debug("Unity Ads Show WV Start for placement " + str);
        this.hasStarted.setValue(Boxing.m151433a(true));
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_wv_started", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(timeMark)), null, null, this.adObject, 12, null);
        Object objM158288g = BuildersKt.m158288g(this.dispatcher, new C185532(listeners, str, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:102:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:35:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:42:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0141  */
    /* JADX WARN: Code duplicated, block: B:47:0x0146  */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0193  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01de  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:87:0x0253  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0295  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f6 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x01a3, please report this as an issue */
    @Nullable
    public final Object invoke(@NotNull Context context, @Nullable String str, @Nullable UnityAdsShowOptions unityAdsShowOptions, @NotNull Listeners listeners, @NotNull Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        C185451 c185451;
        long jM158198a;
        Listeners listeners2;
        LegacyShowUseCase legacyShowUseCase;
        Context context2;
        String str2;
        Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> function6ShowError;
        String opportunityId;
        Object ad;
        long j3;
        Context context3;
        UnityAdsShowOptions unityAdsShowOptions2;
        Function6<String, UnityAds.UnityAdsShowError, String, Integer, String, Continuation<? super Unit>, Object> function6;
        Listeners listeners3;
        String str3;
        String str4;
        UnityAds.UnityAdsShowError unityAdsShowError;
        UnityAds.UnityAdsShowError unityAdsShowError2;
        UnityAds.UnityAdsShowError unityAdsShowError3;
        AdObject adObject;
        AdPlayer adPlayer;
        boolean z2;
        Flow flowM159106g;
        C185484 c185484;
        int i3;
        CoroutineScope scope;
        UnityAds.UnityAdsShowError unityAdsShowError4;
        String str5;
        String str6 = str;
        UnityAdsShowOptions unityAdsShowOptions3 = unityAdsShowOptions;
        if (continuation instanceof C185451) {
            c185451 = (C185451) continuation;
            int i4 = c185451.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c185451.label = i4 - Integer.MIN_VALUE;
            } else {
                c185451 = new C185451(continuation);
            }
        } else {
            c185451 = new C185451(continuation);
        }
        C185451 c185452 = c185451;
        Object obj = c185452.result;
        Object objF = IntrinsicsKt.m151432f();
        switch (c185452.label) {
            case 0:
                ResultKt.m150695b(obj);
                jM158198a = TimeSource.Monotonic.f180624a.m158198a();
                this.placement = str6;
                this.unityAdsShowOptions = unityAdsShowOptions3;
                DeviceLog.debug("Unity Ads Show Start for placement " + str6);
                c185452.L$0 = this;
                c185452.L$1 = context;
                c185452.L$2 = str6;
                c185452.L$3 = unityAdsShowOptions3;
                listeners2 = listeners;
                c185452.L$4 = listeners2;
                c185452.J$0 = jM158198a;
                c185452.label = 1;
                if (showStart(c185452) == objF) {
                    return objF;
                }
                legacyShowUseCase = this;
                context2 = context;
                TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b = TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a);
                if (str6 == null) {
                    str2 = "";
                } else {
                    str2 = str6;
                }
                function6ShowError = legacyShowUseCase.showError(valueTimeMarkM158199b, str2, listeners2);
                if (str6 == null) {
                    unityAdsShowError3 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 2;
                    if (function6ShowError.invoke("placement_null", unityAdsShowError3, LoadResult.MSG_PLACEMENT_NULL, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (legacyShowUseCase.getInitializationState.invoke() != InitializationState.INITIALIZED) {
                    unityAdsShowError2 = UnityAds.UnityAdsShowError.NOT_INITIALIZED;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 3;
                    if (function6ShowError.invoke("not_initialized", unityAdsShowError2, LoadResult.MSG_NOT_INITIALIZED, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (unityAdsShowOptions3 != null) {
                    opportunityId = legacyShowUseCase.getOpportunityId(unityAdsShowOptions3);
                } else {
                    opportunityId = null;
                }
                if (opportunityId == null) {
                    unityAdsShowError = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 4;
                    if (function6ShowError.invoke("no_opportunity_id", unityAdsShowError, MESSAGE_OPPORTUNITY_ID, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                UUID uuidFromString = UUID.fromString(opportunityId);
                Intrinsics.m151743i(uuidFromString, "fromString(opportunityId)");
                ByteString byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
                AdRepository adRepository = legacyShowUseCase.adRepository;
                c185452.L$0 = legacyShowUseCase;
                c185452.L$1 = context2;
                c185452.L$2 = str6;
                c185452.L$3 = unityAdsShowOptions3;
                c185452.L$4 = listeners2;
                c185452.L$5 = function6ShowError;
                c185452.L$6 = opportunityId;
                c185452.J$0 = jM158198a;
                c185452.label = 5;
                ad = adRepository.getAd(byteString, c185452);
                if (ad == objF) {
                    return objF;
                }
                j3 = jM158198a;
                context3 = context2;
                unityAdsShowOptions2 = unityAdsShowOptions3;
                function6 = function6ShowError;
                listeners3 = listeners2;
                obj = ad;
                str3 = opportunityId;
                str4 = str6;
                adObject = (AdObject) obj;
                legacyShowUseCase.adObject = adObject;
                if (adObject == null) {
                    unityAdsShowError4 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    str5 = MESSAGE_NO_AD_OBJECT + str3;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 6;
                    if (function6.invoke("ad_object_not_found", unityAdsShowError4, str5, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                adPlayer = adObject.getAdPlayer();
                if (adPlayer == null && (scope = adPlayer.getScope()) != null && !CoroutineScopeKt.m158415i(scope)) {
                    UnityAds.UnityAdsShowError unityAdsShowError5 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 7;
                    if (function6.invoke("ad_player_scope_not_active", unityAdsShowError5, MESSAGE_AD_PLAYER_UNAVAILABLE, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                z2 = adObject.getAdPlayer() instanceof EmbeddableAdPlayer;
                if (z2 && isFullscreenAdShowing) {
                    UnityAds.UnityAdsShowError unityAdsShowError6 = UnityAds.UnityAdsShowError.ALREADY_SHOWING;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 8;
                    if (function6.invoke("already_showing", unityAdsShowError6, MESSAGE_ALREADY_SHOWING, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (!legacyShowUseCase.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation() && !Intrinsics.m151739e(adObject.getPlacementId(), str4)) {
                    UnityAds.UnityAdsShowError unityAdsShowError7 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 9;
                    if (function6.invoke("placement_validation", unityAdsShowError7, MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                long showTimeoutMs = legacyShowUseCase.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
                if (!z2) {
                    isFullscreenAdShowing = true;
                }
                flowM159106g = FlowKt.m159106g(FlowExtensionsKt.timeoutAfter$default(legacyShowUseCase.show.invoke(context3, adObject, unityAdsShowOptions2), showTimeoutMs, false, legacyShowUseCase.new C185462(z2, adObject, true, function6, str4, null), 2, null), new C185473(function6, z2, null));
                c185484 = legacyShowUseCase.new C185484(j3, str4, listeners3, adObject, function6);
                c185452.L$0 = null;
                c185452.L$1 = null;
                c185452.L$2 = null;
                c185452.L$3 = null;
                c185452.L$4 = null;
                c185452.L$5 = null;
                c185452.L$6 = null;
                c185452.I$0 = z2 ? 1 : 0;
                c185452.label = 10;
                if (flowM159106g.collect(c185484, c185452) == objF) {
                    return objF;
                }
                i3 = z2 ? 1 : 0;
                if (i3 == 0) {
                    isFullscreenAdShowing = false;
                }
                return Unit.f175455a;
            case 1:
                long j4 = c185452.J$0;
                listeners2 = (Listeners) c185452.L$4;
                UnityAdsShowOptions unityAdsShowOptions4 = (UnityAdsShowOptions) c185452.L$3;
                String str7 = (String) c185452.L$2;
                context2 = (Context) c185452.L$1;
                LegacyShowUseCase legacyShowUseCase2 = (LegacyShowUseCase) c185452.L$0;
                ResultKt.m150695b(obj);
                legacyShowUseCase = legacyShowUseCase2;
                unityAdsShowOptions3 = unityAdsShowOptions4;
                str6 = str7;
                jM158198a = j4;
                TimeSource.Monotonic.ValueTimeMark valueTimeMarkM158199b2 = TimeSource.Monotonic.ValueTimeMark.m158199b(jM158198a);
                if (str6 == null) {
                    str2 = "";
                } else {
                    str2 = str6;
                }
                function6ShowError = legacyShowUseCase.showError(valueTimeMarkM158199b2, str2, listeners2);
                if (str6 == null) {
                    unityAdsShowError3 = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 2;
                    if (function6ShowError.invoke("placement_null", unityAdsShowError3, LoadResult.MSG_PLACEMENT_NULL, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (legacyShowUseCase.getInitializationState.invoke() != InitializationState.INITIALIZED) {
                    unityAdsShowError2 = UnityAds.UnityAdsShowError.NOT_INITIALIZED;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 3;
                    if (function6ShowError.invoke("not_initialized", unityAdsShowError2, LoadResult.MSG_NOT_INITIALIZED, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                if (unityAdsShowOptions3 != null) {
                    opportunityId = legacyShowUseCase.getOpportunityId(unityAdsShowOptions3);
                } else {
                    opportunityId = null;
                }
                if (opportunityId == null) {
                    unityAdsShowError = UnityAds.UnityAdsShowError.INVALID_ARGUMENT;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.label = 4;
                    if (function6ShowError.invoke("no_opportunity_id", unityAdsShowError, MESSAGE_OPPORTUNITY_ID, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                UUID uuidFromString2 = UUID.fromString(opportunityId);
                Intrinsics.m151743i(uuidFromString2, "fromString(opportunityId)");
                ByteString byteString2 = ProtobufExtensionsKt.toByteString(uuidFromString2);
                AdRepository adRepository2 = legacyShowUseCase.adRepository;
                c185452.L$0 = legacyShowUseCase;
                c185452.L$1 = context2;
                c185452.L$2 = str6;
                c185452.L$3 = unityAdsShowOptions3;
                c185452.L$4 = listeners2;
                c185452.L$5 = function6ShowError;
                c185452.L$6 = opportunityId;
                c185452.J$0 = jM158198a;
                c185452.label = 5;
                ad = adRepository2.getAd(byteString2, c185452);
                if (ad == objF) {
                    return objF;
                }
                j3 = jM158198a;
                context3 = context2;
                unityAdsShowOptions2 = unityAdsShowOptions3;
                function6 = function6ShowError;
                listeners3 = listeners2;
                obj = ad;
                str3 = opportunityId;
                str4 = str6;
                adObject = (AdObject) obj;
                legacyShowUseCase.adObject = adObject;
                if (adObject == null) {
                    unityAdsShowError4 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    str5 = MESSAGE_NO_AD_OBJECT + str3;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 6;
                    if (function6.invoke("ad_object_not_found", unityAdsShowError4, str5, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                adPlayer = adObject.getAdPlayer();
                if (adPlayer == null) {
                    break;
                }
                z2 = adObject.getAdPlayer() instanceof EmbeddableAdPlayer;
                if (z2) {
                    break;
                }
                if (!legacyShowUseCase.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation()) {
                    break;
                }
                long showTimeoutMs2 = legacyShowUseCase.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
                if (!z2) {
                    isFullscreenAdShowing = true;
                }
                flowM159106g = FlowKt.m159106g(FlowExtensionsKt.timeoutAfter$default(legacyShowUseCase.show.invoke(context3, adObject, unityAdsShowOptions2), showTimeoutMs2, false, legacyShowUseCase.new C185462(z2, adObject, true, function6, str4, null), 2, null), new C185473(function6, z2, null));
                c185484 = legacyShowUseCase.new C185484(j3, str4, listeners3, adObject, function6);
                c185452.L$0 = null;
                c185452.L$1 = null;
                c185452.L$2 = null;
                c185452.L$3 = null;
                c185452.L$4 = null;
                c185452.L$5 = null;
                c185452.L$6 = null;
                c185452.I$0 = z2 ? 1 : 0;
                c185452.label = 10;
                if (flowM159106g.collect(c185484, c185452) == objF) {
                    return objF;
                }
                i3 = z2 ? 1 : 0;
                if (i3 == 0) {
                    isFullscreenAdShowing = false;
                }
                return Unit.f175455a;
            case 2:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 3:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 4:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 5:
                long j5 = c185452.J$0;
                str3 = (String) c185452.L$6;
                function6 = (Function6) c185452.L$5;
                listeners3 = (Listeners) c185452.L$4;
                unityAdsShowOptions2 = (UnityAdsShowOptions) c185452.L$3;
                str4 = (String) c185452.L$2;
                context3 = (Context) c185452.L$1;
                legacyShowUseCase = (LegacyShowUseCase) c185452.L$0;
                ResultKt.m150695b(obj);
                j3 = j5;
                adObject = (AdObject) obj;
                legacyShowUseCase.adObject = adObject;
                if (adObject == null) {
                    unityAdsShowError4 = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                    str5 = MESSAGE_NO_AD_OBJECT + str3;
                    c185452.L$0 = null;
                    c185452.L$1 = null;
                    c185452.L$2 = null;
                    c185452.L$3 = null;
                    c185452.L$4 = null;
                    c185452.L$5 = null;
                    c185452.L$6 = null;
                    c185452.label = 6;
                    if (function6.invoke("ad_object_not_found", unityAdsShowError4, str5, null, null, c185452) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                adPlayer = adObject.getAdPlayer();
                if (adPlayer == null) {
                    break;
                }
                z2 = adObject.getAdPlayer() instanceof EmbeddableAdPlayer;
                if (z2) {
                    break;
                }
                if (!legacyShowUseCase.sessionRepository.getNativeConfiguration().getFeatureFlags().getOpportunityIdPlacementValidation()) {
                    break;
                }
                long showTimeoutMs3 = legacyShowUseCase.sessionRepository.getNativeConfiguration().getAdOperations().getShowTimeoutMs();
                if (!z2) {
                    isFullscreenAdShowing = true;
                }
                flowM159106g = FlowKt.m159106g(FlowExtensionsKt.timeoutAfter$default(legacyShowUseCase.show.invoke(context3, adObject, unityAdsShowOptions2), showTimeoutMs3, false, legacyShowUseCase.new C185462(z2, adObject, true, function6, str4, null), 2, null), new C185473(function6, z2, null));
                c185484 = legacyShowUseCase.new C185484(j3, str4, listeners3, adObject, function6);
                c185452.L$0 = null;
                c185452.L$1 = null;
                c185452.L$2 = null;
                c185452.L$3 = null;
                c185452.L$4 = null;
                c185452.L$5 = null;
                c185452.L$6 = null;
                c185452.I$0 = z2 ? 1 : 0;
                c185452.label = 10;
                if (flowM159106g.collect(c185484, c185452) == objF) {
                    return objF;
                }
                i3 = z2 ? 1 : 0;
                if (i3 == 0) {
                    isFullscreenAdShowing = false;
                }
                return Unit.f175455a;
            case 6:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 7:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 8:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 9:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            case 10:
                i3 = c185452.I$0;
                ResultKt.m150695b(obj);
                if (i3 == 0) {
                    isFullscreenAdShowing = false;
                }
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
