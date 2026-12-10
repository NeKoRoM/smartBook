package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.json.C13387d6;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.p375v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.p375v1.AdRequestOuterClass;
import gatewayprotocol.p375v1.AdResponseKt;
import gatewayprotocol.p375v1.AdResponseOuterClass;
import gatewayprotocol.p375v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.p375v1.ErrorOuterClass;
import gatewayprotocol.p375v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import gatewayprotocol.p375v1.UniversalResponseOuterClass;
import gatewayprotocol.p375v1.WebviewConfiguration;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002JC\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010&R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidLoad;", "Lcom/unity3d/ads/core/domain/Load;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getAdRequest", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getAdPlayerConfigRequest", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "handleGatewayAdResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/GetAdRequest;Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/AdRepository;)V", "incrementLoadRequestAdmCount", "", C14170v8.f103983v, "", "incrementLoadRequestCount", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", "context", "Landroid/content/Context;", "placement", "", "opportunityId", "Lcom/google/protobuf/ByteString;", "headerBiddingAdMarkup", "Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;", C13387d6.f99839u, "Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;Lcom/unity3d/ads/UnityAdsLoadOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidLoad implements Load {

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CoroutineDispatcher defaultDispatcher;

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;

    @NotNull
    private final GetAdRequest getAdRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final HandleGatewayAdResponse handleGatewayAdResponse;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/LoadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", m151441f = "AndroidLoad.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION, IronSourceConstants.REGISTER_TRIGGER_SUCCESS, C13864o6.f102389f, IronSourceConstants.RETRY_LIMIT, 85, 88}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C185242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LoadResult>, Object> {
        final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        final /* synthetic */ Context $context;
        final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placement;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185242(AdRequestOuterClass.BannerSize bannerSize, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, String str, ByteString byteString, UnityAdsLoadOptions unityAdsLoadOptions, Context context, Continuation<? super C185242> continuation) {
            super(2, continuation);
            this.$bannerSize = bannerSize;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$placement = str;
            this.$opportunityId = byteString;
            this.$loadOptions = unityAdsLoadOptions;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidLoad.this.new C185242(this.$bannerSize, this.$headerBiddingAdMarkup, this.$placement, this.$opportunityId, this.$loadOptions, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super LoadResult> continuation) {
            return ((C185242) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00ca A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x0129 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x0132  */
        /* JADX WARN: Code duplicated, block: B:45:0x014a  */
        /* JADX WARN: Code duplicated, block: B:47:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:51:0x01da  */
        /* JADX WARN: Code duplicated, block: B:52:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:55:0x01ea A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:60:0x0202 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:63:0x0207  */
        /* JADX WARN: Code duplicated, block: B:64:0x0219  */
        /* JADX WARN: Code duplicated, block: B:65:0x0220  */
        /* JADX WARN: Code duplicated, block: B:68:0x0225  */
        /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            int i3;
            AdResponseOuterClass.AdResponse adResponse;
            boolean z2;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse;
            AdResponseKt.Dsl dsl_create;
            LoadResult loadResult;
            Object objF = IntrinsicsKt.m151432f();
            switch (this.label) {
                case 0:
                    ResultKt.m150695b(obj);
                    if (!AndroidLoad.this.sessionRepository.isSdkInitialized()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, null, null, "not_initialized", null, 22, null);
                    }
                    boolean z3 = this.$bannerSize != null;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2 = z3 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                    boolean zIsEmpty = this.$headerBiddingAdMarkup.getAdData().isEmpty();
                    int i4 = !zIsEmpty ? 1 : 0;
                    if (zIsEmpty) {
                        AndroidLoad.this.incrementLoadRequestCount(z3);
                        GetAdRequest getAdRequest = AndroidLoad.this.getAdRequest;
                        String str = this.$placement;
                        ByteString byteString = this.$opportunityId;
                        AdRequestOuterClass.BannerSize bannerSize = this.$bannerSize;
                        this.L$0 = diagnosticAdType2;
                        this.I$0 = i4;
                        this.label = 1;
                        obj = getAdRequest.invoke(str, byteString, bannerSize, this);
                        if (obj == objF) {
                            return objF;
                        }
                        diagnosticAdType = diagnosticAdType2;
                        i3 = i4;
                        RequestPolicy requestPolicyInvoke = AndroidLoad.this.getRequestPolicy.invoke();
                        GatewayClient gatewayClient = AndroidLoad.this.gatewayClient;
                        OperationType operationType = OperationType.LOAD;
                        this.L$0 = diagnosticAdType;
                        this.I$0 = i3;
                        this.label = 2;
                        obj = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke, operationType, this, 1, null);
                        if (obj == objF) {
                            return objF;
                        }
                        adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getAdResponse();
                        AdResponseOuterClass.AdResponse response = adResponse;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3 = diagnosticAdType;
                        HandleGatewayAdResponse handleGatewayAdResponse = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                        ByteString byteString2 = this.$opportunityId;
                        Intrinsics.m151743i(response, "response");
                        Context context = this.$context;
                        String str2 = this.$placement;
                        if (i3 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = null;
                        this.label = 5;
                        obj = handleGatewayAdResponse.invoke(unityAdsLoadOptions, byteString2, response, context, str2, diagnosticAdType3, z2, this);
                        if (obj == objF) {
                            return objF;
                        }
                        loadResult = (LoadResult) obj;
                        if (!(loadResult instanceof LoadResult.Success)) {
                            if (loadResult instanceof LoadResult.Failure) {
                                return loadResult;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        AdRepository adRepository = AndroidLoad.this.adRepository;
                        ByteString byteString3 = this.$opportunityId;
                        this.label = 6;
                        obj = adRepository.getAd(byteString3, this);
                        if (obj == objF) {
                            return objF;
                        }
                        AdObject adObject = (AdObject) obj;
                        return adObject == null ? new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, 20, null) : new LoadResult.Success(adObject);
                    }
                    AndroidLoad.this.incrementLoadRequestAdmCount(z3);
                    GetAdPlayerConfigRequest getAdPlayerConfigRequest = AndroidLoad.this.getAdPlayerConfigRequest;
                    String str3 = this.$placement;
                    ByteString byteString4 = this.$opportunityId;
                    ByteString configurationToken = this.$headerBiddingAdMarkup.getConfigurationToken();
                    Intrinsics.m151743i(configurationToken, "headerBiddingAdMarkup.configurationToken");
                    this.L$0 = diagnosticAdType2;
                    this.I$0 = i4;
                    this.label = 3;
                    obj = getAdPlayerConfigRequest.invoke(str3, byteString4, configurationToken, this);
                    if (obj == objF) {
                        return objF;
                    }
                    diagnosticAdType = diagnosticAdType2;
                    i3 = i4;
                    RequestPolicy requestPolicyInvoke2 = AndroidLoad.this.getRequestPolicy.invoke();
                    GatewayClient gatewayClient2 = AndroidLoad.this.gatewayClient;
                    OperationType operationType2 = OperationType.LOAD_HEADER_BIDDING;
                    this.L$0 = diagnosticAdType;
                    this.I$0 = i3;
                    this.label = 4;
                    obj = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke2, operationType2, this, 1, null);
                    if (obj == objF) {
                        return objF;
                    }
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj;
                    if (universalResponse.hasError()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "gateway", universalResponse.getError().getErrorText(), 4, null);
                    }
                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup = this.$headerBiddingAdMarkup;
                    AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.INSTANCE;
                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                    Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
                    dsl_create = companion._create(builderNewBuilder);
                    ByteString adData = headerBiddingAdMarkup.getAdData();
                    Intrinsics.m151743i(adData, "headerBiddingAdMarkup.adData");
                    dsl_create.setAdData(adData);
                    dsl_create.setAdDataVersion(headerBiddingAdMarkup.getAdDataVersion());
                    ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                    Intrinsics.m151743i(trackingToken, "response.trackingToken");
                    dsl_create.setTrackingToken(trackingToken);
                    ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                    Intrinsics.m151743i(impressionConfiguration, "response.impressionConfiguration");
                    dsl_create.setImpressionConfiguration(impressionConfiguration);
                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                    WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                    Intrinsics.m151743i(webviewConfiguration, "response.webviewConfiguration");
                    dsl_create.setWebviewConfiguration(webviewConfiguration);
                    ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                    Intrinsics.m151743i(adDataRefreshToken, "response.adDataRefreshToken");
                    dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                    if (adPlayerConfigResponse.hasError()) {
                        ErrorOuterClass.Error error = adPlayerConfigResponse.getError();
                        Intrinsics.m151743i(error, "response.error");
                        dsl_create.setError(error);
                    }
                    adResponse = dsl_create._build();
                    AdResponseOuterClass.AdResponse response2 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4 = diagnosticAdType;
                    HandleGatewayAdResponse handleGatewayAdResponse2 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
                    ByteString byteString5 = this.$opportunityId;
                    Intrinsics.m151743i(response2, "response");
                    Context context2 = this.$context;
                    String str4 = this.$placement;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.label = 5;
                    obj = handleGatewayAdResponse2.invoke(unityAdsLoadOptions2, byteString5, response2, context2, str4, diagnosticAdType4, z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository2 = AndroidLoad.this.adRepository;
                    ByteString byteString6 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository2.getAd(byteString6, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject2 = (AdObject) obj;
                    if (adObject2 == null) {
                    }
                case 1:
                    i3 = this.I$0;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    ResultKt.m150695b(obj);
                    RequestPolicy requestPolicyInvoke3 = AndroidLoad.this.getRequestPolicy.invoke();
                    GatewayClient gatewayClient3 = AndroidLoad.this.gatewayClient;
                    OperationType operationType3 = OperationType.LOAD;
                    this.L$0 = diagnosticAdType;
                    this.I$0 = i3;
                    this.label = 2;
                    obj = GatewayClient.DefaultImpls.request$default(gatewayClient3, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke3, operationType3, this, 1, null);
                    if (obj == objF) {
                        return objF;
                    }
                    adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getAdResponse();
                    AdResponseOuterClass.AdResponse response3 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = diagnosticAdType;
                    HandleGatewayAdResponse handleGatewayAdResponse3 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
                    ByteString byteString7 = this.$opportunityId;
                    Intrinsics.m151743i(response3, "response");
                    Context context3 = this.$context;
                    String str5 = this.$placement;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.label = 5;
                    obj = handleGatewayAdResponse3.invoke(unityAdsLoadOptions3, byteString7, response3, context3, str5, diagnosticAdType5, z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository3 = AndroidLoad.this.adRepository;
                    ByteString byteString8 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository3.getAd(byteString8, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject3 = (AdObject) obj;
                    if (adObject3 == null) {
                    }
                case 2:
                    i3 = this.I$0;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    ResultKt.m150695b(obj);
                    adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getAdResponse();
                    AdResponseOuterClass.AdResponse response4 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6 = diagnosticAdType;
                    HandleGatewayAdResponse handleGatewayAdResponse4 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions4 = this.$loadOptions;
                    ByteString byteString9 = this.$opportunityId;
                    Intrinsics.m151743i(response4, "response");
                    Context context4 = this.$context;
                    String str6 = this.$placement;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.label = 5;
                    obj = handleGatewayAdResponse4.invoke(unityAdsLoadOptions4, byteString9, response4, context4, str6, diagnosticAdType6, z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository4 = AndroidLoad.this.adRepository;
                    ByteString byteString10 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository4.getAd(byteString10, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject4 = (AdObject) obj;
                    if (adObject4 == null) {
                    }
                case 3:
                    i3 = this.I$0;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    ResultKt.m150695b(obj);
                    RequestPolicy requestPolicyInvoke4 = AndroidLoad.this.getRequestPolicy.invoke();
                    GatewayClient gatewayClient4 = AndroidLoad.this.gatewayClient;
                    OperationType operationType4 = OperationType.LOAD_HEADER_BIDDING;
                    this.L$0 = diagnosticAdType;
                    this.I$0 = i3;
                    this.label = 4;
                    obj = GatewayClient.DefaultImpls.request$default(gatewayClient4, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke4, operationType4, this, 1, null);
                    if (obj == objF) {
                        return objF;
                    }
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj;
                    if (universalResponse.hasError()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "gateway", universalResponse.getError().getErrorText(), 4, null);
                    }
                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = this.$headerBiddingAdMarkup;
                    AdResponseKt.Dsl.Companion companion2 = AdResponseKt.Dsl.INSTANCE;
                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder2 = AdResponseOuterClass.AdResponse.newBuilder();
                    Intrinsics.m151743i(builderNewBuilder2, "newBuilder()");
                    dsl_create = companion2._create(builderNewBuilder2);
                    ByteString adData2 = headerBiddingAdMarkup2.getAdData();
                    Intrinsics.m151743i(adData2, "headerBiddingAdMarkup.adData");
                    dsl_create.setAdData(adData2);
                    dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                    ByteString trackingToken2 = adPlayerConfigResponse.getTrackingToken();
                    Intrinsics.m151743i(trackingToken2, "response.trackingToken");
                    dsl_create.setTrackingToken(trackingToken2);
                    ByteString impressionConfiguration2 = adPlayerConfigResponse.getImpressionConfiguration();
                    Intrinsics.m151743i(impressionConfiguration2, "response.impressionConfiguration");
                    dsl_create.setImpressionConfiguration(impressionConfiguration2);
                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                    WebviewConfiguration.WebViewConfiguration webviewConfiguration2 = adPlayerConfigResponse.getWebviewConfiguration();
                    Intrinsics.m151743i(webviewConfiguration2, "response.webviewConfiguration");
                    dsl_create.setWebviewConfiguration(webviewConfiguration2);
                    ByteString adDataRefreshToken2 = adPlayerConfigResponse.getAdDataRefreshToken();
                    Intrinsics.m151743i(adDataRefreshToken2, "response.adDataRefreshToken");
                    dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                    if (adPlayerConfigResponse.hasError()) {
                        ErrorOuterClass.Error error2 = adPlayerConfigResponse.getError();
                        Intrinsics.m151743i(error2, "response.error");
                        dsl_create.setError(error2);
                    }
                    adResponse = dsl_create._build();
                    AdResponseOuterClass.AdResponse response5 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = diagnosticAdType;
                    HandleGatewayAdResponse handleGatewayAdResponse5 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions5 = this.$loadOptions;
                    ByteString byteString11 = this.$opportunityId;
                    Intrinsics.m151743i(response5, "response");
                    Context context5 = this.$context;
                    String str7 = this.$placement;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.label = 5;
                    obj = handleGatewayAdResponse5.invoke(unityAdsLoadOptions5, byteString11, response5, context5, str7, diagnosticAdType7, z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository5 = AndroidLoad.this.adRepository;
                    ByteString byteString12 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository5.getAd(byteString12, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject5 = (AdObject) obj;
                    if (adObject5 == null) {
                    }
                case 4:
                    i3 = this.I$0;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    ResultKt.m150695b(obj);
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj;
                    if (universalResponse.hasError()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "gateway", universalResponse.getError().getErrorText(), 4, null);
                    }
                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = this.$headerBiddingAdMarkup;
                    AdResponseKt.Dsl.Companion companion3 = AdResponseKt.Dsl.INSTANCE;
                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder3 = AdResponseOuterClass.AdResponse.newBuilder();
                    Intrinsics.m151743i(builderNewBuilder3, "newBuilder()");
                    dsl_create = companion3._create(builderNewBuilder3);
                    ByteString adData3 = headerBiddingAdMarkup3.getAdData();
                    Intrinsics.m151743i(adData3, "headerBiddingAdMarkup.adData");
                    dsl_create.setAdData(adData3);
                    dsl_create.setAdDataVersion(headerBiddingAdMarkup3.getAdDataVersion());
                    ByteString trackingToken3 = adPlayerConfigResponse.getTrackingToken();
                    Intrinsics.m151743i(trackingToken3, "response.trackingToken");
                    dsl_create.setTrackingToken(trackingToken3);
                    ByteString impressionConfiguration3 = adPlayerConfigResponse.getImpressionConfiguration();
                    Intrinsics.m151743i(impressionConfiguration3, "response.impressionConfiguration");
                    dsl_create.setImpressionConfiguration(impressionConfiguration3);
                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                    WebviewConfiguration.WebViewConfiguration webviewConfiguration3 = adPlayerConfigResponse.getWebviewConfiguration();
                    Intrinsics.m151743i(webviewConfiguration3, "response.webviewConfiguration");
                    dsl_create.setWebviewConfiguration(webviewConfiguration3);
                    ByteString adDataRefreshToken3 = adPlayerConfigResponse.getAdDataRefreshToken();
                    Intrinsics.m151743i(adDataRefreshToken3, "response.adDataRefreshToken");
                    dsl_create.setAdDataRefreshToken(adDataRefreshToken3);
                    if (adPlayerConfigResponse.hasError()) {
                        ErrorOuterClass.Error error3 = adPlayerConfigResponse.getError();
                        Intrinsics.m151743i(error3, "response.error");
                        dsl_create.setError(error3);
                    }
                    adResponse = dsl_create._build();
                    AdResponseOuterClass.AdResponse response6 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = diagnosticAdType;
                    HandleGatewayAdResponse handleGatewayAdResponse6 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions6 = this.$loadOptions;
                    ByteString byteString13 = this.$opportunityId;
                    Intrinsics.m151743i(response6, "response");
                    Context context6 = this.$context;
                    String str8 = this.$placement;
                    if (i3 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.label = 5;
                    obj = handleGatewayAdResponse6.invoke(unityAdsLoadOptions6, byteString13, response6, context6, str8, diagnosticAdType8, z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository6 = AndroidLoad.this.adRepository;
                    ByteString byteString14 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository6.getAd(byteString14, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject6 = (AdObject) obj;
                    if (adObject6 == null) {
                    }
                case 5:
                    ResultKt.m150695b(obj);
                    loadResult = (LoadResult) obj;
                    if (!(loadResult instanceof LoadResult.Success)) {
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdRepository adRepository7 = AndroidLoad.this.adRepository;
                    ByteString byteString15 = this.$opportunityId;
                    this.label = 6;
                    obj = adRepository7.getAd(byteString15, this);
                    if (obj == objF) {
                        return objF;
                    }
                    AdObject adObject7 = (AdObject) obj;
                    if (adObject7 == null) {
                    }
                case 6:
                    ResultKt.m150695b(obj);
                    AdObject adObject8 = (AdObject) obj;
                    if (adObject8 == null) {
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public AndroidLoad(@NotNull CoroutineDispatcher defaultDispatcher, @NotNull GetAdRequest getAdRequest, @NotNull GetAdPlayerConfigRequest getAdPlayerConfigRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull HandleGatewayAdResponse handleGatewayAdResponse, @NotNull SessionRepository sessionRepository, @NotNull GatewayClient gatewayClient, @NotNull AdRepository adRepository) {
        Intrinsics.m151744j(defaultDispatcher, "defaultDispatcher");
        Intrinsics.m151744j(getAdRequest, "getAdRequest");
        Intrinsics.m151744j(getAdPlayerConfigRequest, "getAdPlayerConfigRequest");
        Intrinsics.m151744j(getRequestPolicy, "getRequestPolicy");
        Intrinsics.m151744j(handleGatewayAdResponse, "handleGatewayAdResponse");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(gatewayClient, "gatewayClient");
        Intrinsics.m151744j(adRepository, "adRepository");
        this.defaultDispatcher = defaultDispatcher;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            this.sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestCount();
        } else {
            this.sessionRepository.incrementLoadRequestCount();
        }
    }

    @Override // com.unity3d.ads.core.domain.Load
    @Nullable
    public Object invoke(@NotNull Context context, @NotNull String str, @NotNull ByteString byteString, @NotNull HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, @Nullable AdRequestOuterClass.BannerSize bannerSize, @NotNull UnityAdsLoadOptions unityAdsLoadOptions, @NotNull Continuation<? super LoadResult> continuation) {
        return BuildersKt.m158288g(this.defaultDispatcher, new C185242(bannerSize, headerBiddingAdMarkup, str, byteString, unityAdsLoadOptions, context, null), continuation);
    }
}
