package com.unity3d.ads.core.domain;

import android.content.Context;
import android.util.Base64;
import com.google.protobuf.ByteString;
import com.json.C13371cr;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.Invocation;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.SdkProperties;
import gatewayprotocol.p375v1.AdResponseOuterClass;
import gatewayprotocol.p375v1.AllowedPiiOuterClass;
import gatewayprotocol.p375v1.CampaignKt;
import gatewayprotocol.p375v1.CampaignStateOuterClass;
import gatewayprotocol.p375v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.p375v1.OperativeEventErrorDataKt;
import gatewayprotocol.p375v1.OperativeEventRequestOuterClass;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J3\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#JI\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0096Bø\u0001\u0000¢\u0006\u0002\u00100R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "getWebViewContainerUseCase", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "getWebViewBridge", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "getHandleInvocationsFromAdViewer", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getLatestWebViewConfiguration", "Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;", "adPlayerScope", "Lcom/unity3d/ads/adplayer/AdPlayerScope;", "getAdPlayer", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;Lcom/unity3d/ads/adplayer/AdPlayerScope;Lcom/unity3d/ads/core/domain/GetAdPlayer;)V", "cleanup", "", "t", "", "opportunityId", "Lcom/google/protobuf/ByteString;", C13371cr.f99728n, "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "adPlayer", "Lcom/unity3d/ads/adplayer/AdPlayer;", "(Ljava/lang/Throwable;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lcom/unity3d/ads/adplayer/AdPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "context", "Landroid/content/Context;", C14170v8.f103971j, "", "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", "isHeaderBidding", "", "(Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Landroid/content/Context;Ljava/lang/String;Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {

    @NotNull
    private final AdPlayerScope adPlayerScope;

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetAdPlayer getAdPlayer;

    @NotNull
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;

    @NotNull
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;

    @NotNull
    private final GetOperativeEventApi getOperativeEventApi;

    @NotNull
    private final GetWebViewBridgeUseCase getWebViewBridge;

    @NotNull
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {199, InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS}, m151443m = "cleanup")
    static final class C185121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185121(Continuation<? super C185121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {85, 118, 153, 162, 165, 177, 181}, m151443m = "invoke")
    static final class C185131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C185131(Continuation<? super C185131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "it", "Lgatewayprotocol/v1/AllowedPiiOuterClass$AllowedPii;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {123}, m151443m = "invokeSuspend")
    static final class C185142 extends SuspendLambda implements Function2<AllowedPiiOuterClass.AllowedPii, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185142(Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super C185142> continuation) {
            super(2, continuation);
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C185142 c185142 = new C185142(this.$adPlayer, continuation);
            c185142.L$0 = obj;
            return c185142;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AllowedPiiOuterClass.AllowedPii allowedPii, @Nullable Continuation<? super Unit> continuation) {
            return ((C185142) create(allowedPii, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.f175969b;
                byte[] byteArray = allowedPii.toByteArray();
                Intrinsics.m151743i(byteArray, "it.toByteArray()");
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == objF) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C185153 extends SuspendLambda implements Function2<Pair<? extends byte[], ? extends Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placementId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185153(ByteString byteString, String str, Continuation<? super C185153> continuation) {
            super(2, continuation);
            this.$opportunityId = byteString;
            this.$placementId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C185153 c185153 = AndroidHandleGatewayAdResponse.this.new C185153(this.$opportunityId, this.$placementId, continuation);
            c185153.L$0 = obj;
            return c185153;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull Pair<byte[], Integer> pair, @Nullable Continuation<? super Unit> continuation) {
            return ((C185153) create(pair, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0055  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CampaignStateOuterClass.Campaign campaign_build;
            IntrinsicsKt.m151432f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            Pair pair = (Pair) this.L$0;
            byte[] bArr = (byte[]) pair.getFirst();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            CampaignStateOuterClass.Campaign campaign = AndroidHandleGatewayAdResponse.this.campaignRepository.getCampaign(this.$opportunityId);
            if (campaign != null) {
                CampaignKt.Dsl.Companion companion = CampaignKt.Dsl.INSTANCE;
                CampaignStateOuterClass.Campaign.Builder builder = campaign.toBuilder();
                Intrinsics.m151743i(builder, "this.toBuilder()");
                CampaignKt.Dsl dsl_create = companion._create(builder);
                dsl_create.setData(ProtobufExtensionsKt.fromBase64(new String(bArr, Charsets.ISO_8859_1)));
                dsl_create.setDataVersion(iIntValue);
                campaign_build = dsl_create._build();
                if (campaign_build == null) {
                    String str = this.$placementId;
                    ByteString byteString = this.$opportunityId;
                    CampaignKt.Dsl.Companion companion2 = CampaignKt.Dsl.INSTANCE;
                    CampaignStateOuterClass.Campaign.Builder builderNewBuilder = CampaignStateOuterClass.Campaign.newBuilder();
                    Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
                    CampaignKt.Dsl dsl_create2 = companion2._create(builderNewBuilder);
                    dsl_create2.setData(ProtobufExtensionsKt.fromBase64(new String(bArr, Charsets.ISO_8859_1)));
                    dsl_create2.setDataVersion(iIntValue);
                    dsl_create2.setPlacementId(str);
                    dsl_create2.setImpressionOpportunityId(byteString);
                    campaign_build = dsl_create2._build();
                }
            } else {
                String str2 = this.$placementId;
                ByteString byteString2 = this.$opportunityId;
                CampaignKt.Dsl.Companion companion3 = CampaignKt.Dsl.INSTANCE;
                CampaignStateOuterClass.Campaign.Builder builderNewBuilder2 = CampaignStateOuterClass.Campaign.newBuilder();
                Intrinsics.m151743i(builderNewBuilder2, "newBuilder()");
                CampaignKt.Dsl dsl_create3 = companion3._create(builderNewBuilder2);
                dsl_create3.setData(ProtobufExtensionsKt.fromBase64(new String(bArr, Charsets.ISO_8859_1)));
                dsl_create3.setDataVersion(iIntValue);
                dsl_create3.setPlacementId(str2);
                dsl_create3.setImpressionOpportunityId(byteString2);
                campaign_build = dsl_create3._build();
            }
            AndroidHandleGatewayAdResponse.this.campaignRepository.setCampaign(this.$opportunityId, campaign_build);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {159}, m151443m = "invokeSuspend")
    static final class C185164 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $webViewUrl;
        final /* synthetic */ AndroidWebViewContainer $webviewContainer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185164(AndroidWebViewContainer androidWebViewContainer, String str, Continuation<? super C185164> continuation) {
            super(1, continuation);
            this.$webviewContainer = androidWebViewContainer;
            this.$webViewUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C185164(this.$webviewContainer, this.$webViewUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return ((C185164) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AndroidWebViewContainer androidWebViewContainer = this.$webviewContainer;
                String str = this.$webViewUrl;
                this.label = 1;
                if (androidWebViewContainer.loadUrl(str, this) == objF) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {166}, m151443m = "invokeSuspend")
    static final class C185175 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ LoadEvent $loadEvent;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185175(LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super C185175> continuation) {
            super(2, continuation);
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new C185175(this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185175) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                Error error = new Error(((LoadEvent.Error) this.$loadEvent).getMessage());
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.f175969b;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(error, byteString, adResponse, adPlayer, this) == objF) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6", m151441f = "AndroidHandleGatewayAdResponse.kt", m151442l = {182}, m151443m = "invokeSuspend")
    static final class C185186 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;

        /* JADX INFO: renamed from: $t */
        final /* synthetic */ CancellationException f131197$t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C185186(CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super C185186> continuation) {
            super(2, continuation);
            this.f131197$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new C185186(this.f131197$t, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C185186) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                CancellationException cancellationException = this.f131197$t;
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.f175969b;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(cancellationException, byteString, adResponse, adPlayer, this) == objF) {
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

    public AndroidHandleGatewayAdResponse(@NotNull AdRepository adRepository, @NotNull AndroidGetWebViewContainerUseCase getWebViewContainerUseCase, @NotNull GetWebViewBridgeUseCase getWebViewBridge, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer, @NotNull CampaignRepository campaignRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull GetOperativeEventApi getOperativeEventApi, @NotNull GetLatestWebViewConfiguration getLatestWebViewConfiguration, @NotNull AdPlayerScope adPlayerScope, @NotNull GetAdPlayer getAdPlayer) {
        Intrinsics.m151744j(adRepository, "adRepository");
        Intrinsics.m151744j(getWebViewContainerUseCase, "getWebViewContainerUseCase");
        Intrinsics.m151744j(getWebViewBridge, "getWebViewBridge");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(getHandleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        Intrinsics.m151744j(campaignRepository, "campaignRepository");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.m151744j(getOperativeEventApi, "getOperativeEventApi");
        Intrinsics.m151744j(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        Intrinsics.m151744j(adPlayerScope, "adPlayerScope");
        Intrinsics.m151744j(getAdPlayer, "getAdPlayer");
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = getHandleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object cleanup(Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, Continuation<? super Unit> continuation) {
        C185121 c185121;
        String message;
        AdPlayer adPlayer2;
        if (continuation instanceof C185121) {
            c185121 = (C185121) continuation;
            int i3 = c185121.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185121.label = i3 - Integer.MIN_VALUE;
            } else {
                c185121 = new C185121(continuation);
            }
        } else {
            c185121 = new C185121(continuation);
        }
        Object obj = c185121.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185121.label;
        if (i4 != 0) {
            if (i4 == 1) {
                AdPlayer adPlayer3 = (AdPlayer) c185121.L$0;
                ResultKt.m150695b(obj);
                adPlayer2 = adPlayer3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.INSTANCE;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
        Throwable cause = th.getCause();
        if ((cause == null || (message = cause.getMessage()) == null) && (message = th.getMessage()) == null) {
            message = "";
        }
        dsl_create.setMessage(message);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
        ByteString trackingToken = adResponse.getTrackingToken();
        Intrinsics.m151743i(trackingToken, "response.trackingToken");
        ByteString byteString2 = operativeEventErrorData_build.toByteString();
        Intrinsics.m151743i(byteString2, "operativeEventErrorData.toByteString()");
        adPlayer2 = adPlayer;
        c185121.L$0 = adPlayer2;
        c185121.label = 1;
        if (GetOperativeEventApi.invoke$default(getOperativeEventApi, operativeEventType, byteString, trackingToken, byteString2, null, c185121, 16, null) == objF) {
            return objF;
        }
        if (adPlayer2 == null) {
            return Unit.f175455a;
        }
        c185121.L$0 = null;
        c185121.label = 2;
        if (adPlayer2.destroy(c185121) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0430 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0431  */
    /* JADX WARN: Code duplicated, block: B:114:0x0439  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4 A[Catch: CancellationException -> 0x01c9, TryCatch #9 {CancellationException -> 0x01c9, blocks: (B:58:0x01a8, B:60:0x01b4, B:64:0x01cc, B:69:0x01e3, B:71:0x01ec, B:99:0x03d2, B:70:0x01e7), top: B:132:0x01a8, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01cc A[Catch: CancellationException -> 0x01c9, TryCatch #9 {CancellationException -> 0x01c9, blocks: (B:58:0x01a8, B:60:0x01b4, B:64:0x01cc, B:69:0x01e3, B:71:0x01ec, B:99:0x03d2, B:70:0x01e7), top: B:132:0x01a8, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01df  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e3 A[Catch: CancellationException -> 0x01c9, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x01c9, blocks: (B:58:0x01a8, B:60:0x01b4, B:64:0x01cc, B:69:0x01e3, B:71:0x01ec, B:99:0x03d2, B:70:0x01e7), top: B:132:0x01a8, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0242 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0243  */
    /* JADX WARN: Code duplicated, block: B:77:0x032b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x032c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0355 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x035c A[Catch: CancellationException -> 0x03ac, TryCatch #6 {CancellationException -> 0x03ac, blocks: (B:95:0x03ca, B:88:0x0387, B:82:0x0356, B:84:0x035c, B:92:0x03af, B:79:0x032d), top: B:128:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0385 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0386  */
    /* JADX WARN: Code duplicated, block: B:92:0x03af A[Catch: CancellationException -> 0x03ac, TryCatch #6 {CancellationException -> 0x03ac, blocks: (B:95:0x03ca, B:88:0x0387, B:82:0x0356, B:84:0x035c, B:92:0x03af, B:79:0x032d), top: B:128:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x03c9 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r31v1, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r31v5, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r32v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r32v5, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    @Nullable
    public Object invoke(@NotNull UnityAdsLoadOptions unityAdsLoadOptions, @NotNull ByteString byteString, @NotNull AdResponseOuterClass.AdResponse adResponse, @NotNull Context context, @NotNull String str, @NotNull DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z2, @NotNull Continuation<? super LoadResult> continuation) throws Throwable {
        C185131 c185131;
        ?? r10;
        ByteString byteString2;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse;
        ?? r5;
        NonCancellable nonCancellable;
        C185186 c185186;
        CancellationException cancellationException;
        Throwable cause;
        AdResponseOuterClass.AdResponse adResponse2;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        AdResponseOuterClass.AdResponse adResponse3;
        String str2;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse2;
        Ref.ObjectRef objectRef;
        boolean z3;
        WebViewConfiguration webViewConfiguration;
        String it;
        String str3;
        String base64ImpressionConfiguration;
        Object objInvoke;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
        String str4;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        AdObject adObject;
        ByteString byteString3;
        ?? r11;
        ?? r6;
        ?? r12;
        ?? r7;
        LoadEvent loadEvent;
        AdRepository adRepository;
        NonCancellable nonCancellable2;
        C185175 c185175;
        LoadEvent loadEvent2;
        int i3;
        int i4;
        if (!(continuation instanceof C185131) || (i4 = (i3 = (c185131 = (C185131) continuation).label) & Integer.MIN_VALUE) == 0) {
            c185131 = new C185131(continuation);
        } else {
            c185131.label = i3 - Integer.MIN_VALUE;
        }
        Object objInvoke2 = c185131.result;
        Object objF = IntrinsicsKt.m151432f();
        try {
            switch (c185131.label) {
                case 0:
                    ResultKt.m150695b(objInvoke2);
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    try {
                        try {
                            if (adResponse.hasError()) {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_COMMUNICATION_FAILURE, null, "gateway", adResponse.getError().getErrorText(), 4, null);
                            }
                            if (adResponse.getAdData().isEmpty()) {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.NO_FILL, LoadResult.MSG_NO_FILL, null, "no_fill", null, 20, null);
                            }
                            GetLatestWebViewConfiguration getLatestWebViewConfiguration = this.getLatestWebViewConfiguration;
                            String entryPoint = adResponse.getWebviewConfiguration().getEntryPoint();
                            Integer numM151437e = Boxing.m151437e(adResponse.getWebviewConfiguration().getVersion());
                            List<String> additionalFilesList = adResponse.getWebviewConfiguration().getAdditionalFilesList();
                            c185131.L$0 = this;
                            unityAdsLoadOptions2 = unityAdsLoadOptions;
                            c185131.L$1 = unityAdsLoadOptions2;
                            byteString2 = byteString;
                            try {
                                c185131.L$2 = byteString2;
                                adResponse2 = adResponse;
                                try {
                                    c185131.L$3 = adResponse2;
                                    c185131.L$4 = str;
                                    c185131.L$5 = diagnosticAdType;
                                    c185131.L$6 = objectRef2;
                                    c185131.Z$0 = z2;
                                    c185131.label = 1;
                                    objInvoke2 = getLatestWebViewConfiguration.invoke(entryPoint, numM151437e, additionalFilesList, c185131);
                                    if (objInvoke2 == objF) {
                                        return objF;
                                    }
                                    adResponse3 = adResponse2;
                                    str2 = str;
                                    diagnosticAdType2 = diagnosticAdType;
                                    androidHandleGatewayAdResponse2 = this;
                                    objectRef = objectRef2;
                                    z3 = z2;
                                    try {
                                        webViewConfiguration = (WebViewConfiguration) objInvoke2;
                                        if (webViewConfiguration.getEntryPoint().length() == 0) {
                                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_COMMUNICATION_FAILURE, null, "no_webview_entry_point", null, 20, null);
                                        }
                                        it = SdkProperties.getConfigUrl();
                                        Intrinsics.m151743i(it, "it");
                                        if (StringsKt.m157980z(it, ".html", false, 2, null)) {
                                            it = null;
                                        }
                                        if (it == null) {
                                            it = webViewConfiguration.getEntryPoint();
                                        }
                                        try {
                                            str3 = StringsKt.m158040m1(it, "?", null, 2, null) + (UnityAdsConstants.DefaultUrls.AD_PLAYER_QUERY_PARAMS + new URI(it).getQuery());
                                            base64ImpressionConfiguration = Base64.encodeToString(adResponse3.getImpressionConfiguration().toByteArray(), 2);
                                            AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = androidHandleGatewayAdResponse2.getWebViewContainerUseCase;
                                            AdPlayerScope adPlayerScope = androidHandleGatewayAdResponse2.adPlayerScope;
                                            c185131.L$0 = androidHandleGatewayAdResponse2;
                                            c185131.L$1 = unityAdsLoadOptions2;
                                            c185131.L$2 = byteString2;
                                            c185131.L$3 = adResponse3;
                                            c185131.L$4 = str2;
                                            c185131.L$5 = diagnosticAdType2;
                                            c185131.L$6 = objectRef;
                                            c185131.L$7 = str3;
                                            c185131.L$8 = base64ImpressionConfiguration;
                                            c185131.Z$0 = z3;
                                            c185131.label = 2;
                                            objInvoke = androidGetWebViewContainerUseCase.invoke(adPlayerScope, c185131);
                                            if (objInvoke == objF) {
                                                return objF;
                                            }
                                            diagnosticAdType3 = diagnosticAdType2;
                                            str4 = str2;
                                            unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                            androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                            r5 = objectRef;
                                            r10 = adResponse3;
                                            try {
                                                AndroidWebViewContainer androidWebViewContainer = (AndroidWebViewContainer) objInvoke;
                                                WebViewBridge webViewBridgeInvoke = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                                                r5.f175969b = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke, androidWebViewContainer, byteString2);
                                                FlowKt.m159080L(FlowKt.m159085Q(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new C185142(r5, null)), ((AdPlayer) r5.f175969b).getScope());
                                                FlowKt.m159080L(FlowKt.m159085Q(((AdPlayer) r5.f175969b).getUpdateCampaignState(), androidHandleGatewayAdResponse.new C185153(byteString2, str4, null)), ((AdPlayer) r5.f175969b).getScope());
                                                ByteString trackingToken = r10.getTrackingToken();
                                                AdPlayer adPlayer = (AdPlayer) r5.f175969b;
                                                Intrinsics.m151743i(trackingToken, "trackingToken");
                                                Boolean boolM151433a = Boxing.m151433a(z3);
                                                adObject = adObject;
                                                AdObject adObject2 = new AdObject(byteString2, str4, trackingToken, adPlayer, null, unityAdsLoadOptions3, boolM151433a, diagnosticAdType3, 16, null);
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObject, 14, null);
                                                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                                SharedFlow<Invocation> onInvocation = webViewBridgeInvoke.getOnInvocation();
                                                ByteString adData = r10.getAdData();
                                                Intrinsics.m151743i(adData, "response.adData");
                                                String base64 = ProtobufExtensionsKt.toBase64(adData);
                                                ByteString adDataRefreshToken = r10.getAdDataRefreshToken();
                                                Intrinsics.m151743i(adDataRefreshToken, "response.adDataRefreshToken");
                                                String base65 = ProtobufExtensionsKt.toBase64(adDataRefreshToken);
                                                Intrinsics.m151743i(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                                                C185164 c185164 = new C185164(androidWebViewContainer, str3, null);
                                                c185131.L$0 = androidHandleGatewayAdResponse;
                                                c185131.L$1 = byteString2;
                                                c185131.L$2 = r10;
                                                c185131.L$3 = r5;
                                                c185131.L$4 = adObject;
                                                c185131.L$5 = null;
                                                c185131.L$6 = null;
                                                c185131.L$7 = null;
                                                c185131.L$8 = null;
                                                c185131.label = 3;
                                                objInvoke2 = handleInvocationsFromAdViewer.invoke(onInvocation, base64, base65, base64ImpressionConfiguration, adObject, c185164, c185131);
                                                if (objInvoke2 == objF) {
                                                    return objF;
                                                }
                                                byteString3 = byteString2;
                                                r6 = r5;
                                                r11 = r10;
                                                try {
                                                    FlowKt.m159080L((Flow) objInvoke2, ((AdPlayer) r6.f175969b).getScope());
                                                    Flow<LoadEvent> onLoadEvent = ((AdPlayer) r6.f175969b).getOnLoadEvent();
                                                    c185131.L$0 = androidHandleGatewayAdResponse;
                                                    c185131.L$1 = byteString3;
                                                    c185131.L$2 = r11;
                                                    c185131.L$3 = r6;
                                                    c185131.L$4 = adObject;
                                                    c185131.label = 4;
                                                    objInvoke2 = FlowKt.m159092X(onLoadEvent, c185131);
                                                    r7 = r6;
                                                    r12 = r11;
                                                    if (objInvoke2 == objF) {
                                                        return objF;
                                                    }
                                                    loadEvent = (LoadEvent) objInvoke2;
                                                    if (!(loadEvent instanceof LoadEvent.Error)) {
                                                        androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                                                        adRepository = androidHandleGatewayAdResponse.adRepository;
                                                        c185131.L$0 = androidHandleGatewayAdResponse;
                                                        c185131.L$1 = byteString3;
                                                        c185131.L$2 = r12;
                                                        c185131.L$3 = r7;
                                                        c185131.L$4 = adObject;
                                                        c185131.label = 6;
                                                        if (adRepository.addAd(byteString3, adObject, c185131) == objF) {
                                                            return objF;
                                                        }
                                                        return new LoadResult.Success(adObject);
                                                    }
                                                    nonCancellable2 = NonCancellable.f180804b;
                                                    c185175 = androidHandleGatewayAdResponse.new C185175(loadEvent, byteString3, r12, r7, null);
                                                    c185131.L$0 = androidHandleGatewayAdResponse;
                                                    c185131.L$1 = byteString3;
                                                    c185131.L$2 = r12;
                                                    c185131.L$3 = r7;
                                                    c185131.L$4 = loadEvent;
                                                    c185131.label = 5;
                                                    if (BuildersKt.m158288g(nonCancellable2, c185175, c185131) == objF) {
                                                        return objF;
                                                    }
                                                    loadEvent2 = loadEvent;
                                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                                                } catch (CancellationException e3) {
                                                    e = e3;
                                                    r5 = r6;
                                                    r10 = r11;
                                                    byteString2 = byteString3;
                                                    nonCancellable = NonCancellable.f180804b;
                                                    c185186 = androidHandleGatewayAdResponse.new C185186(e, byteString2, r10, r5, null);
                                                    c185131.L$0 = e;
                                                    c185131.L$1 = null;
                                                    c185131.L$2 = null;
                                                    c185131.L$3 = null;
                                                    c185131.L$4 = null;
                                                    c185131.L$5 = null;
                                                    c185131.L$6 = null;
                                                    c185131.L$7 = null;
                                                    c185131.L$8 = null;
                                                    c185131.label = 7;
                                                    if (BuildersKt.m158288g(nonCancellable, c185186, c185131) == objF) {
                                                        return objF;
                                                    }
                                                    cancellationException = e;
                                                    cause = cancellationException.getCause();
                                                    if (cause == null) {
                                                        throw cancellationException;
                                                    }
                                                    throw cause;
                                                }
                                            } catch (CancellationException e4) {
                                                e = e4;
                                            }
                                        } catch (Throwable unused) {
                                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_COMMUNICATION_FAILURE, null, "invalid_url", it, 4, null);
                                        }
                                    } catch (CancellationException e5) {
                                        e = e5;
                                        r5 = objectRef;
                                        r10 = adResponse3;
                                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                    }
                                } catch (CancellationException e6) {
                                    e = e6;
                                    androidHandleGatewayAdResponse = this;
                                    r5 = objectRef2;
                                    r10 = adResponse2;
                                }
                            } catch (CancellationException e7) {
                                e = e7;
                                adResponse2 = adResponse;
                            }
                        } catch (CancellationException e8) {
                            e = e8;
                            byteString2 = byteString;
                            r10 = adResponse;
                            androidHandleGatewayAdResponse = this;
                            r5 = objectRef2;
                        }
                    } catch (CancellationException e9) {
                        e = e9;
                        byteString2 = byteString;
                    }
                    adResponse2 = adResponse;
                    androidHandleGatewayAdResponse = this;
                    r5 = objectRef2;
                    r10 = adResponse2;
                    nonCancellable = NonCancellable.f180804b;
                    c185186 = androidHandleGatewayAdResponse.new C185186(e, byteString2, r10, r5, null);
                    c185131.L$0 = e;
                    c185131.L$1 = null;
                    c185131.L$2 = null;
                    c185131.L$3 = null;
                    c185131.L$4 = null;
                    c185131.L$5 = null;
                    c185131.L$6 = null;
                    c185131.L$7 = null;
                    c185131.L$8 = null;
                    c185131.label = 7;
                    if (BuildersKt.m158288g(nonCancellable, c185186, c185131) == objF) {
                        return objF;
                    }
                    cancellationException = e;
                    cause = cancellationException.getCause();
                    if (cause == null) {
                        throw cancellationException;
                    }
                    throw cause;
                case 1:
                    z3 = c185131.Z$0;
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c185131.L$6;
                    diagnosticAdType2 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c185131.L$5;
                    str2 = (String) c185131.L$4;
                    AdResponseOuterClass.AdResponse adResponse4 = (AdResponseOuterClass.AdResponse) c185131.L$3;
                    ByteString byteString4 = (ByteString) c185131.L$2;
                    UnityAdsLoadOptions unityAdsLoadOptions4 = (UnityAdsLoadOptions) c185131.L$1;
                    androidHandleGatewayAdResponse2 = (AndroidHandleGatewayAdResponse) c185131.L$0;
                    try {
                        ResultKt.m150695b(objInvoke2);
                        objectRef = objectRef3;
                        byteString2 = byteString4;
                        unityAdsLoadOptions2 = unityAdsLoadOptions4;
                        adResponse3 = adResponse4;
                        webViewConfiguration = (WebViewConfiguration) objInvoke2;
                        if (webViewConfiguration.getEntryPoint().length() == 0) {
                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_COMMUNICATION_FAILURE, null, "no_webview_entry_point", null, 20, null);
                        }
                        it = SdkProperties.getConfigUrl();
                        Intrinsics.m151743i(it, "it");
                        if (StringsKt.m157980z(it, ".html", false, 2, null)) {
                            it = null;
                        }
                        if (it == null) {
                            it = webViewConfiguration.getEntryPoint();
                        }
                        str3 = StringsKt.m158040m1(it, "?", null, 2, null) + (UnityAdsConstants.DefaultUrls.AD_PLAYER_QUERY_PARAMS + new URI(it).getQuery());
                        base64ImpressionConfiguration = Base64.encodeToString(adResponse3.getImpressionConfiguration().toByteArray(), 2);
                        AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase2 = androidHandleGatewayAdResponse2.getWebViewContainerUseCase;
                        AdPlayerScope adPlayerScope2 = androidHandleGatewayAdResponse2.adPlayerScope;
                        c185131.L$0 = androidHandleGatewayAdResponse2;
                        c185131.L$1 = unityAdsLoadOptions2;
                        c185131.L$2 = byteString2;
                        c185131.L$3 = adResponse3;
                        c185131.L$4 = str2;
                        c185131.L$5 = diagnosticAdType2;
                        c185131.L$6 = objectRef;
                        c185131.L$7 = str3;
                        c185131.L$8 = base64ImpressionConfiguration;
                        c185131.Z$0 = z3;
                        c185131.label = 2;
                        objInvoke = androidGetWebViewContainerUseCase2.invoke(adPlayerScope2, c185131);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        diagnosticAdType3 = diagnosticAdType2;
                        str4 = str2;
                        unityAdsLoadOptions3 = unityAdsLoadOptions2;
                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                        r5 = objectRef;
                        r10 = adResponse3;
                        AndroidWebViewContainer androidWebViewContainer2 = (AndroidWebViewContainer) objInvoke;
                        WebViewBridge webViewBridgeInvoke2 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer2, androidHandleGatewayAdResponse.adPlayerScope);
                        r5.f175969b = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke2, androidWebViewContainer2, byteString2);
                        FlowKt.m159080L(FlowKt.m159085Q(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new C185142(r5, null)), ((AdPlayer) r5.f175969b).getScope());
                        FlowKt.m159080L(FlowKt.m159085Q(((AdPlayer) r5.f175969b).getUpdateCampaignState(), androidHandleGatewayAdResponse.new C185153(byteString2, str4, null)), ((AdPlayer) r5.f175969b).getScope());
                        ByteString trackingToken2 = r10.getTrackingToken();
                        AdPlayer adPlayer2 = (AdPlayer) r5.f175969b;
                        Intrinsics.m151743i(trackingToken2, "trackingToken");
                        Boolean boolM151433a2 = Boxing.m151433a(z3);
                        adObject = adObject2;
                        AdObject adObject3 = new AdObject(byteString2, str4, trackingToken2, adPlayer2, null, unityAdsLoadOptions3, boolM151433a2, diagnosticAdType3, 16, null);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObject, 14, null);
                        HandleInvocationsFromAdViewer handleInvocationsFromAdViewer2 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                        SharedFlow<Invocation> onInvocation2 = webViewBridgeInvoke2.getOnInvocation();
                        ByteString adData2 = r10.getAdData();
                        Intrinsics.m151743i(adData2, "response.adData");
                        String base66 = ProtobufExtensionsKt.toBase64(adData2);
                        ByteString adDataRefreshToken2 = r10.getAdDataRefreshToken();
                        Intrinsics.m151743i(adDataRefreshToken2, "response.adDataRefreshToken");
                        String base67 = ProtobufExtensionsKt.toBase64(adDataRefreshToken2);
                        Intrinsics.m151743i(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                        C185164 c185165 = new C185164(androidWebViewContainer2, str3, null);
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString2;
                        c185131.L$2 = r10;
                        c185131.L$3 = r5;
                        c185131.L$4 = adObject;
                        c185131.L$5 = null;
                        c185131.L$6 = null;
                        c185131.L$7 = null;
                        c185131.L$8 = null;
                        c185131.label = 3;
                        objInvoke2 = handleInvocationsFromAdViewer2.invoke(onInvocation2, base66, base67, base64ImpressionConfiguration, adObject, c185165, c185131);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        byteString3 = byteString2;
                        r6 = r5;
                        r11 = r10;
                        FlowKt.m159080L((Flow) objInvoke2, ((AdPlayer) r6.f175969b).getScope());
                        Flow<LoadEvent> onLoadEvent2 = ((AdPlayer) r6.f175969b).getOnLoadEvent();
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r11;
                        c185131.L$3 = r6;
                        c185131.L$4 = adObject;
                        c185131.label = 4;
                        objInvoke2 = FlowKt.m159092X(onLoadEvent2, c185131);
                        r7 = r6;
                        r12 = r11;
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        loadEvent = (LoadEvent) objInvoke2;
                        if (!(loadEvent instanceof LoadEvent.Error)) {
                            androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                            adRepository = androidHandleGatewayAdResponse.adRepository;
                            c185131.L$0 = androidHandleGatewayAdResponse;
                            c185131.L$1 = byteString3;
                            c185131.L$2 = r12;
                            c185131.L$3 = r7;
                            c185131.L$4 = adObject;
                            c185131.label = 6;
                            if (adRepository.addAd(byteString3, adObject, c185131) == objF) {
                                return objF;
                            }
                            return new LoadResult.Success(adObject);
                        }
                        nonCancellable2 = NonCancellable.f180804b;
                        c185175 = androidHandleGatewayAdResponse.new C185175(loadEvent, byteString3, r12, r7, null);
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r12;
                        c185131.L$3 = r7;
                        c185131.L$4 = loadEvent;
                        c185131.label = 5;
                        if (BuildersKt.m158288g(nonCancellable2, c185175, c185131) == objF) {
                            return objF;
                        }
                        loadEvent2 = loadEvent;
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                    } catch (CancellationException e10) {
                        e = e10;
                        r5 = objectRef3;
                        byteString2 = byteString4;
                        r10 = adResponse4;
                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                        nonCancellable = NonCancellable.f180804b;
                        c185186 = androidHandleGatewayAdResponse.new C185186(e, byteString2, r10, r5, null);
                        c185131.L$0 = e;
                        c185131.L$1 = null;
                        c185131.L$2 = null;
                        c185131.L$3 = null;
                        c185131.L$4 = null;
                        c185131.L$5 = null;
                        c185131.L$6 = null;
                        c185131.L$7 = null;
                        c185131.L$8 = null;
                        c185131.label = 7;
                        if (BuildersKt.m158288g(nonCancellable, c185186, c185131) == objF) {
                            return objF;
                        }
                        cancellationException = e;
                        cause = cancellationException.getCause();
                        if (cause == null) {
                            throw cancellationException;
                        }
                        throw cause;
                    }
                    nonCancellable = NonCancellable.f180804b;
                    c185186 = androidHandleGatewayAdResponse.new C185186(e, byteString2, r10, r5, null);
                    c185131.L$0 = e;
                    c185131.L$1 = null;
                    c185131.L$2 = null;
                    c185131.L$3 = null;
                    c185131.L$4 = null;
                    c185131.L$5 = null;
                    c185131.L$6 = null;
                    c185131.L$7 = null;
                    c185131.L$8 = null;
                    c185131.label = 7;
                    if (BuildersKt.m158288g(nonCancellable, c185186, c185131) == objF) {
                        return objF;
                    }
                    cancellationException = e;
                    cause = cancellationException.getCause();
                    if (cause == null) {
                        throw cancellationException;
                    }
                    throw cause;
                case 2:
                    z3 = c185131.Z$0;
                    String str5 = (String) c185131.L$8;
                    str3 = (String) c185131.L$7;
                    Ref.ObjectRef objectRef4 = (Ref.ObjectRef) c185131.L$6;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c185131.L$5;
                    String str6 = (String) c185131.L$4;
                    AdResponseOuterClass.AdResponse adResponse5 = (AdResponseOuterClass.AdResponse) c185131.L$3;
                    byteString2 = (ByteString) c185131.L$2;
                    UnityAdsLoadOptions unityAdsLoadOptions5 = (UnityAdsLoadOptions) c185131.L$1;
                    AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse3 = (AndroidHandleGatewayAdResponse) c185131.L$0;
                    try {
                        ResultKt.m150695b(objInvoke2);
                        objInvoke = objInvoke2;
                        base64ImpressionConfiguration = str5;
                        r5 = objectRef4;
                        diagnosticAdType3 = diagnosticAdType4;
                        str4 = str6;
                        r10 = adResponse5;
                        unityAdsLoadOptions3 = unityAdsLoadOptions5;
                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                        AndroidWebViewContainer androidWebViewContainer3 = (AndroidWebViewContainer) objInvoke;
                        WebViewBridge webViewBridgeInvoke3 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer3, androidHandleGatewayAdResponse.adPlayerScope);
                        r5.f175969b = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke3, androidWebViewContainer3, byteString2);
                        FlowKt.m159080L(FlowKt.m159085Q(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new C185142(r5, null)), ((AdPlayer) r5.f175969b).getScope());
                        FlowKt.m159080L(FlowKt.m159085Q(((AdPlayer) r5.f175969b).getUpdateCampaignState(), androidHandleGatewayAdResponse.new C185153(byteString2, str4, null)), ((AdPlayer) r5.f175969b).getScope());
                        ByteString trackingToken3 = r10.getTrackingToken();
                        AdPlayer adPlayer3 = (AdPlayer) r5.f175969b;
                        Intrinsics.m151743i(trackingToken3, "trackingToken");
                        Boolean boolM151433a3 = Boxing.m151433a(z3);
                        adObject = adObject3;
                        AdObject adObject4 = new AdObject(byteString2, str4, trackingToken3, adPlayer3, null, unityAdsLoadOptions3, boolM151433a3, diagnosticAdType3, 16, null);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObject, 14, null);
                        HandleInvocationsFromAdViewer handleInvocationsFromAdViewer3 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                        SharedFlow<Invocation> onInvocation3 = webViewBridgeInvoke3.getOnInvocation();
                        ByteString adData3 = r10.getAdData();
                        Intrinsics.m151743i(adData3, "response.adData");
                        String base68 = ProtobufExtensionsKt.toBase64(adData3);
                        ByteString adDataRefreshToken3 = r10.getAdDataRefreshToken();
                        Intrinsics.m151743i(adDataRefreshToken3, "response.adDataRefreshToken");
                        String base69 = ProtobufExtensionsKt.toBase64(adDataRefreshToken3);
                        Intrinsics.m151743i(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                        C185164 c185166 = new C185164(androidWebViewContainer3, str3, null);
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString2;
                        c185131.L$2 = r10;
                        c185131.L$3 = r5;
                        c185131.L$4 = adObject;
                        c185131.L$5 = null;
                        c185131.L$6 = null;
                        c185131.L$7 = null;
                        c185131.L$8 = null;
                        c185131.label = 3;
                        objInvoke2 = handleInvocationsFromAdViewer3.invoke(onInvocation3, base68, base69, base64ImpressionConfiguration, adObject, c185166, c185131);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        byteString3 = byteString2;
                        r6 = r5;
                        r11 = r10;
                        FlowKt.m159080L((Flow) objInvoke2, ((AdPlayer) r6.f175969b).getScope());
                        Flow<LoadEvent> onLoadEvent3 = ((AdPlayer) r6.f175969b).getOnLoadEvent();
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r11;
                        c185131.L$3 = r6;
                        c185131.L$4 = adObject;
                        c185131.label = 4;
                        objInvoke2 = FlowKt.m159092X(onLoadEvent3, c185131);
                        r7 = r6;
                        r12 = r11;
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        loadEvent = (LoadEvent) objInvoke2;
                        if (!(loadEvent instanceof LoadEvent.Error)) {
                            androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                            adRepository = androidHandleGatewayAdResponse.adRepository;
                            c185131.L$0 = androidHandleGatewayAdResponse;
                            c185131.L$1 = byteString3;
                            c185131.L$2 = r12;
                            c185131.L$3 = r7;
                            c185131.L$4 = adObject;
                            c185131.label = 6;
                            if (adRepository.addAd(byteString3, adObject, c185131) == objF) {
                                return objF;
                            }
                            return new LoadResult.Success(adObject);
                        }
                        nonCancellable2 = NonCancellable.f180804b;
                        c185175 = androidHandleGatewayAdResponse.new C185175(loadEvent, byteString3, r12, r7, null);
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r12;
                        c185131.L$3 = r7;
                        c185131.L$4 = loadEvent;
                        c185131.label = 5;
                        if (BuildersKt.m158288g(nonCancellable2, c185175, c185131) == objF) {
                            return objF;
                        }
                        loadEvent2 = loadEvent;
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                    } catch (CancellationException e11) {
                        e = e11;
                        r5 = objectRef4;
                        r10 = adResponse5;
                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                    }
                    break;
                case 3:
                    adObject = (AdObject) c185131.L$4;
                    Ref.ObjectRef objectRef5 = (Ref.ObjectRef) c185131.L$3;
                    AdResponseOuterClass.AdResponse adResponse6 = (AdResponseOuterClass.AdResponse) c185131.L$2;
                    byteString3 = (ByteString) c185131.L$1;
                    androidHandleGatewayAdResponse = (AndroidHandleGatewayAdResponse) c185131.L$0;
                    ResultKt.m150695b(objInvoke2);
                    r11 = adResponse6;
                    r6 = objectRef5;
                    FlowKt.m159080L((Flow) objInvoke2, ((AdPlayer) r6.f175969b).getScope());
                    Flow<LoadEvent> onLoadEvent4 = ((AdPlayer) r6.f175969b).getOnLoadEvent();
                    c185131.L$0 = androidHandleGatewayAdResponse;
                    c185131.L$1 = byteString3;
                    c185131.L$2 = r11;
                    c185131.L$3 = r6;
                    c185131.L$4 = adObject;
                    c185131.label = 4;
                    objInvoke2 = FlowKt.m159092X(onLoadEvent4, c185131);
                    r7 = r6;
                    r12 = r11;
                    if (objInvoke2 == objF) {
                        return objF;
                    }
                    loadEvent = (LoadEvent) objInvoke2;
                    if (!(loadEvent instanceof LoadEvent.Error)) {
                        androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                        adRepository = androidHandleGatewayAdResponse.adRepository;
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r12;
                        c185131.L$3 = r7;
                        c185131.L$4 = adObject;
                        c185131.label = 6;
                        if (adRepository.addAd(byteString3, adObject, c185131) == objF) {
                            return objF;
                        }
                        return new LoadResult.Success(adObject);
                    }
                    nonCancellable2 = NonCancellable.f180804b;
                    c185175 = androidHandleGatewayAdResponse.new C185175(loadEvent, byteString3, r12, r7, null);
                    c185131.L$0 = androidHandleGatewayAdResponse;
                    c185131.L$1 = byteString3;
                    c185131.L$2 = r12;
                    c185131.L$3 = r7;
                    c185131.L$4 = loadEvent;
                    c185131.label = 5;
                    if (BuildersKt.m158288g(nonCancellable2, c185175, c185131) == objF) {
                        return objF;
                    }
                    loadEvent2 = loadEvent;
                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                case 4:
                    adObject = (AdObject) c185131.L$4;
                    Ref.ObjectRef objectRef6 = (Ref.ObjectRef) c185131.L$3;
                    AdResponseOuterClass.AdResponse adResponse7 = (AdResponseOuterClass.AdResponse) c185131.L$2;
                    byteString3 = (ByteString) c185131.L$1;
                    androidHandleGatewayAdResponse = (AndroidHandleGatewayAdResponse) c185131.L$0;
                    ResultKt.m150695b(objInvoke2);
                    r12 = adResponse7;
                    r7 = objectRef6;
                    loadEvent = (LoadEvent) objInvoke2;
                    if (!(loadEvent instanceof LoadEvent.Error)) {
                        androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                        adRepository = androidHandleGatewayAdResponse.adRepository;
                        c185131.L$0 = androidHandleGatewayAdResponse;
                        c185131.L$1 = byteString3;
                        c185131.L$2 = r12;
                        c185131.L$3 = r7;
                        c185131.L$4 = adObject;
                        c185131.label = 6;
                        if (adRepository.addAd(byteString3, adObject, c185131) == objF) {
                            return objF;
                        }
                        return new LoadResult.Success(adObject);
                    }
                    nonCancellable2 = NonCancellable.f180804b;
                    c185175 = androidHandleGatewayAdResponse.new C185175(loadEvent, byteString3, r12, r7, null);
                    c185131.L$0 = androidHandleGatewayAdResponse;
                    c185131.L$1 = byteString3;
                    c185131.L$2 = r12;
                    c185131.L$3 = r7;
                    c185131.L$4 = loadEvent;
                    c185131.label = 5;
                    if (BuildersKt.m158288g(nonCancellable2, c185175, c185131) == objF) {
                        return objF;
                    }
                    loadEvent2 = loadEvent;
                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                case 5:
                    loadEvent2 = (LoadEvent) c185131.L$4;
                    ResultKt.m150695b(objInvoke2);
                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), 4, null);
                case 6:
                    adObject = (AdObject) c185131.L$4;
                    ResultKt.m150695b(objInvoke2);
                    return new LoadResult.Success(adObject);
                case 7:
                    cancellationException = (CancellationException) c185131.L$0;
                    ResultKt.m150695b(objInvoke2);
                    cause = cancellationException.getCause();
                    if (cause == null) {
                        throw cancellationException;
                    }
                    throw cause;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e12) {
            e = e12;
            r10 = 1;
            r5 = i4;
        }
    }
}
