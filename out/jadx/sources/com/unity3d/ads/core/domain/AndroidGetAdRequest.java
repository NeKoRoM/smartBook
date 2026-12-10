package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import gatewayprotocol.p375v1.AdRequestKt;
import gatewayprotocol.p375v1.AdRequestOuterClass;
import gatewayprotocol.p375v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.p375v1.UniversalRequestKt;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ+\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0017R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetAdRequest;", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "webViewConfigurationDataSource", "Lcom/unity3d/ads/core/data/datasource/WebviewConfigurationDataSource;", "tcfRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/datasource/WebviewConfigurationDataSource;Lcom/unity3d/ads/core/data/repository/TcfRepository;)V", "invoke", "Lgatewayprotocol/v1/UniversalRequestOuterClass$UniversalRequest;", "placement", "", "impressionOpportunity", "Lcom/google/protobuf/ByteString;", "size", "Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;", "(Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidGetAdRequest implements GetAdRequest {

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final TcfRepository tcfRepository;

    @NotNull
    private final WebviewConfigurationDataSource webViewConfigurationDataSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidGetAdRequest", m151441f = "AndroidGetAdRequest.kt", m151442l = {33, 40, IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invoke")
    static final class C185031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C185031(Continuation<? super C185031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetAdRequest.this.invoke(null, null, null, this);
        }
    }

    public AndroidGetAdRequest(@NotNull GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, @NotNull SessionRepository sessionRepository, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull CampaignRepository campaignRepository, @NotNull WebviewConfigurationDataSource webViewConfigurationDataSource, @NotNull TcfRepository tcfRepository) {
        Intrinsics.m151744j(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(campaignRepository, "campaignRepository");
        Intrinsics.m151744j(webViewConfigurationDataSource, "webViewConfigurationDataSource");
        Intrinsics.m151744j(tcfRepository, "tcfRepository");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.campaignRepository = campaignRepository;
        this.webViewConfigurationDataSource = webViewConfigurationDataSource;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0102  */
    /* JADX WARN: Code duplicated, block: B:29:0x0108  */
    /* JADX WARN: Code duplicated, block: B:32:0x0118  */
    /* JADX WARN: Code duplicated, block: B:35:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.GetAdRequest
    @Nullable
    public Object invoke(@NotNull String str, @NotNull ByteString byteString, @Nullable AdRequestOuterClass.BannerSize bannerSize, @NotNull Continuation<? super UniversalRequestOuterClass.UniversalRequest> continuation) {
        C185031 c185031;
        AdRequestKt.Dsl dsl_create;
        ByteString byteString2;
        AdRequestOuterClass.BannerSize bannerSize2;
        AndroidGetAdRequest androidGetAdRequest;
        AdRequestKt.Dsl dsl;
        String str2;
        AdRequestKt.Dsl dsl2;
        AdRequestKt.Dsl dsl3;
        AdRequestKt.Dsl dsl4;
        AdRequestOuterClass.BannerSize bannerSize3;
        AdRequestKt.Dsl dsl5;
        AndroidGetAdRequest androidGetAdRequest2;
        String tcfString;
        if (continuation instanceof C185031) {
            c185031 = (C185031) continuation;
            int i3 = c185031.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185031.label = i3 - Integer.MIN_VALUE;
            } else {
                c185031 = new C185031(continuation);
            }
        } else {
            c185031 = new C185031(continuation);
        }
        Object objStaticDeviceInfo = c185031.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185031.label;
        if (i4 != 0) {
            if (i4 == 1) {
                dsl_create = (AdRequestKt.Dsl) c185031.L$6;
                dsl2 = (AdRequestKt.Dsl) c185031.L$5;
                AdRequestKt.Dsl dsl6 = (AdRequestKt.Dsl) c185031.L$4;
                bannerSize2 = (AdRequestOuterClass.BannerSize) c185031.L$3;
                ByteString byteString3 = (ByteString) c185031.L$2;
                str2 = (String) c185031.L$1;
                androidGetAdRequest = (AndroidGetAdRequest) c185031.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
                dsl = dsl6;
                byteString2 = byteString3;
            } else if (i4 == 2) {
                dsl3 = (AdRequestKt.Dsl) c185031.L$4;
                dsl4 = (AdRequestKt.Dsl) c185031.L$3;
                dsl5 = (AdRequestKt.Dsl) c185031.L$2;
                bannerSize3 = (AdRequestOuterClass.BannerSize) c185031.L$1;
                androidGetAdRequest2 = (AndroidGetAdRequest) c185031.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
                dsl3.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) objStaticDeviceInfo).getVersion());
                dsl4.setCampaignState(androidGetAdRequest2.campaignRepository.getCampaignState());
                if (bannerSize3 == null) {
                    dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
                } else {
                    dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
                    dsl4.setBannerSize(bannerSize3);
                }
                tcfString = androidGetAdRequest2.tcfRepository.getTcfString();
                if (tcfString != null) {
                    dsl4.setTcf(ProtobufExtensionsKt.toISO8859ByteString(tcfString));
                }
                AdRequestOuterClass.AdRequest adRequest_build = dsl5._build();
                UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.INSTANCE;
                UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
                UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion._create(builderNewBuilder);
                dsl_create2.setAdRequest(adRequest_build);
                UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create2._build();
                GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = androidGetAdRequest2.getUniversalRequestForPayLoad;
                c185031.L$0 = null;
                c185031.L$1 = null;
                c185031.L$2 = null;
                c185031.L$3 = null;
                c185031.L$4 = null;
                c185031.label = 3;
                objStaticDeviceInfo = getUniversalRequestForPayLoad.invoke(payload_build, c185031);
                if (objStaticDeviceInfo == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objStaticDeviceInfo);
            }
            return objStaticDeviceInfo;
        }
        ResultKt.m150695b(objStaticDeviceInfo);
        AdRequestKt.Dsl.Companion companion2 = AdRequestKt.Dsl.INSTANCE;
        AdRequestOuterClass.AdRequest.Builder builderNewBuilder2 = AdRequestOuterClass.AdRequest.newBuilder();
        Intrinsics.m151743i(builderNewBuilder2, "newBuilder()");
        dsl_create = companion2._create(builderNewBuilder2);
        dsl_create.setSessionCounters(this.sessionRepository.getSessionCounters());
        DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
        c185031.L$0 = this;
        c185031.L$1 = str;
        byteString2 = byteString;
        c185031.L$2 = byteString2;
        bannerSize2 = bannerSize;
        c185031.L$3 = bannerSize2;
        c185031.L$4 = dsl_create;
        c185031.L$5 = dsl_create;
        c185031.L$6 = dsl_create;
        c185031.label = 1;
        objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(c185031);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        androidGetAdRequest = this;
        dsl = dsl_create;
        str2 = str;
        dsl2 = dsl;
        dsl_create.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo);
        dsl2.setDynamicDeviceInfo(androidGetAdRequest.deviceInfoRepository.getDynamicDeviceInfo());
        dsl2.setImpressionOpportunityId(byteString2);
        dsl2.setPlacementId(str2);
        dsl2.setRequestImpressionConfiguration(true);
        WebviewConfigurationDataSource webviewConfigurationDataSource = androidGetAdRequest.webViewConfigurationDataSource;
        c185031.L$0 = androidGetAdRequest;
        c185031.L$1 = bannerSize2;
        c185031.L$2 = dsl;
        c185031.L$3 = dsl2;
        c185031.L$4 = dsl2;
        c185031.L$5 = null;
        c185031.L$6 = null;
        c185031.label = 2;
        objStaticDeviceInfo = webviewConfigurationDataSource.get(c185031);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        dsl3 = dsl2;
        dsl4 = dsl3;
        bannerSize3 = bannerSize2;
        dsl5 = dsl;
        androidGetAdRequest2 = androidGetAdRequest;
        dsl3.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) objStaticDeviceInfo).getVersion());
        dsl4.setCampaignState(androidGetAdRequest2.campaignRepository.getCampaignState());
        if (bannerSize3 == null) {
            dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
        } else {
            dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
            dsl4.setBannerSize(bannerSize3);
        }
        tcfString = androidGetAdRequest2.tcfRepository.getTcfString();
        if (tcfString != null) {
            dsl4.setTcf(ProtobufExtensionsKt.toISO8859ByteString(tcfString));
        }
        AdRequestOuterClass.AdRequest adRequest_build2 = dsl5._build();
        UniversalRequestKt universalRequestKt2 = UniversalRequestKt.INSTANCE;
        UniversalRequestKt.PayloadKt.Dsl.Companion companion3 = UniversalRequestKt.PayloadKt.Dsl.INSTANCE;
        UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder3 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
        Intrinsics.m151743i(builderNewBuilder3, "newBuilder()");
        UniversalRequestKt.PayloadKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setAdRequest(adRequest_build2);
        UniversalRequestOuterClass.UniversalRequest.Payload payload_build2 = dsl_create3._build();
        GetUniversalRequestForPayLoad getUniversalRequestForPayLoad2 = androidGetAdRequest2.getUniversalRequestForPayLoad;
        c185031.L$0 = null;
        c185031.L$1 = null;
        c185031.L$2 = null;
        c185031.L$3 = null;
        c185031.L$4 = null;
        c185031.label = 3;
        objStaticDeviceInfo = getUniversalRequestForPayLoad2.invoke(payload_build2, c185031);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        return objStaticDeviceInfo;
    }
}
