package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.p375v1.HeaderBiddingTokenKt;
import gatewayprotocol.p375v1.HeaderBiddingTokenOuterClass;
import gatewayprotocol.p375v1.InitializationDataOuterClass;
import gatewayprotocol.p375v1.PiiOuterClass;
import gatewayprotocol.p375v1.StaticDeviceInfoOuterClass;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\u0016H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/BuildHeaderBiddingToken;", "generateId", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "getTimestamps", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getLimitedSessionToken", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "getInitializationData", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "tcfRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "(Lcom/unity3d/ads/core/domain/GetByteStringId;Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;Lcom/unity3d/ads/core/domain/GetInitializationData;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/repository/TcfRepository;)V", "invoke", "Lgatewayprotocol/v1/HeaderBiddingTokenOuterClass$HeaderBiddingToken;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetByteStringId generateId;

    @NotNull
    private final GetClientInfo getClientInfo;

    @NotNull
    private final GetInitializationData getInitializationData;

    @NotNull
    private final GetLimitedSessionToken getLimitedSessionToken;

    @NotNull
    private final GetSharedDataTimestamps getTimestamps;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final TcfRepository tcfRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken", m151441f = "AndroidBuildHeaderBiddingToken.kt", m151442l = {41, 44, 46}, m151443m = "invoke")
    static final class C184991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C184991(Continuation<? super C184991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidBuildHeaderBiddingToken.this.invoke(this);
        }
    }

    public AndroidBuildHeaderBiddingToken(@NotNull GetByteStringId generateId, @NotNull GetClientInfo getClientInfo, @NotNull GetSharedDataTimestamps getTimestamps, @NotNull GetLimitedSessionToken getLimitedSessionToken, @NotNull GetInitializationData getInitializationData, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull CampaignRepository campaignRepository, @NotNull TcfRepository tcfRepository) {
        Intrinsics.m151744j(generateId, "generateId");
        Intrinsics.m151744j(getClientInfo, "getClientInfo");
        Intrinsics.m151744j(getTimestamps, "getTimestamps");
        Intrinsics.m151744j(getLimitedSessionToken, "getLimitedSessionToken");
        Intrinsics.m151744j(getInitializationData, "getInitializationData");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(campaignRepository, "campaignRepository");
        Intrinsics.m151744j(tcfRepository, "tcfRepository");
        this.generateId = generateId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x014c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    @Nullable
    public Object invoke(@NotNull Continuation<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken> continuation) {
        C184991 c184991;
        HeaderBiddingTokenKt.Dsl dsl_create;
        AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken;
        HeaderBiddingTokenKt.Dsl dsl;
        HeaderBiddingTokenKt.Dsl dsl2;
        HeaderBiddingTokenKt.Dsl dsl3;
        HeaderBiddingTokenKt.Dsl dsl4;
        if (continuation instanceof C184991) {
            c184991 = (C184991) continuation;
            int i3 = c184991.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c184991.label = i3 - Integer.MIN_VALUE;
            } else {
                c184991 = new C184991(continuation);
            }
        } else {
            c184991 = new C184991(continuation);
        }
        Object objInvoke = c184991.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c184991.label;
        if (i4 != 0) {
            if (i4 == 1) {
                dsl_create = (HeaderBiddingTokenKt.Dsl) c184991.L$3;
                dsl = (HeaderBiddingTokenKt.Dsl) c184991.L$2;
                dsl2 = (HeaderBiddingTokenKt.Dsl) c184991.L$1;
                androidBuildHeaderBiddingToken = (AndroidBuildHeaderBiddingToken) c184991.L$0;
                ResultKt.m150695b(objInvoke);
                dsl_create.setInitializationData((InitializationDataOuterClass.InitializationData) objInvoke);
                DeviceInfoRepository deviceInfoRepository = androidBuildHeaderBiddingToken.deviceInfoRepository;
                c184991.L$0 = dsl2;
                c184991.L$1 = dsl;
                c184991.L$2 = null;
                c184991.L$3 = null;
                c184991.label = 3;
                objInvoke = deviceInfoRepository.staticDeviceInfo(c184991);
                if (objInvoke == objF) {
                    return objF;
                }
                dsl3 = dsl;
                dsl4 = dsl2;
            } else if (i4 == 2) {
                dsl_create = (HeaderBiddingTokenKt.Dsl) c184991.L$3;
                dsl = (HeaderBiddingTokenKt.Dsl) c184991.L$2;
                dsl2 = (HeaderBiddingTokenKt.Dsl) c184991.L$1;
                androidBuildHeaderBiddingToken = (AndroidBuildHeaderBiddingToken) c184991.L$0;
                ResultKt.m150695b(objInvoke);
                dsl_create.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objInvoke);
                DeviceInfoRepository deviceInfoRepository2 = androidBuildHeaderBiddingToken.deviceInfoRepository;
                c184991.L$0 = dsl2;
                c184991.L$1 = dsl;
                c184991.L$2 = null;
                c184991.L$3 = null;
                c184991.label = 3;
                objInvoke = deviceInfoRepository2.staticDeviceInfo(c184991);
                if (objInvoke == objF) {
                    return objF;
                }
                dsl3 = dsl;
                dsl4 = dsl2;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dsl3 = (HeaderBiddingTokenKt.Dsl) c184991.L$1;
                dsl4 = (HeaderBiddingTokenKt.Dsl) c184991.L$0;
                ResultKt.m150695b(objInvoke);
            }
            dsl3.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke);
            dsl_create = dsl4;
        } else {
            ResultKt.m150695b(objInvoke);
            ByteString sessionToken = this.sessionRepository.getSessionToken();
            HeaderBiddingTokenKt.Dsl.Companion companion = HeaderBiddingTokenKt.Dsl.INSTANCE;
            HeaderBiddingTokenOuterClass.HeaderBiddingToken.Builder builderNewBuilder = HeaderBiddingTokenOuterClass.HeaderBiddingToken.newBuilder();
            Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
            dsl_create = companion._create(builderNewBuilder);
            dsl_create.setTokenId(this.generateId.invoke());
            dsl_create.setTokenNumber(this.sessionRepository.getHeaderBiddingTokenCounter());
            dsl_create.setClientInfo(this.getClientInfo.invoke());
            dsl_create.setTimestamps(this.getTimestamps.invoke());
            dsl_create.setSessionCounters(this.sessionRepository.getSessionCounters());
            dsl_create.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
            PiiOuterClass.Pii piiData = this.deviceInfoRepository.getPiiData();
            if (!piiData.getAdvertisingId().isEmpty() || !piiData.getOpenAdvertisingTrackingId().isEmpty()) {
                dsl_create.setPii(piiData);
            }
            dsl_create.setCampaignState(this.campaignRepository.getCampaignState());
            String tcfString = this.tcfRepository.getTcfString();
            if (tcfString != null) {
                dsl_create.setTcf(ProtobufExtensionsKt.toISO8859ByteString(tcfString));
            }
            if (sessionToken.isEmpty()) {
                String gameId = this.sessionRepository.getGameId();
                if (gameId == null || gameId.length() <= 0) {
                    GetLimitedSessionToken getLimitedSessionToken = this.getLimitedSessionToken;
                    c184991.L$0 = this;
                    c184991.L$1 = dsl_create;
                    c184991.L$2 = dsl_create;
                    c184991.L$3 = dsl_create;
                    c184991.label = 2;
                    objInvoke = getLimitedSessionToken.invoke(c184991);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    androidBuildHeaderBiddingToken = this;
                    dsl = dsl_create;
                    dsl2 = dsl;
                    dsl_create.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objInvoke);
                    DeviceInfoRepository deviceInfoRepository3 = androidBuildHeaderBiddingToken.deviceInfoRepository;
                    c184991.L$0 = dsl2;
                    c184991.L$1 = dsl;
                    c184991.L$2 = null;
                    c184991.L$3 = null;
                    c184991.label = 3;
                    objInvoke = deviceInfoRepository3.staticDeviceInfo(c184991);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    dsl3 = dsl;
                    dsl4 = dsl2;
                    dsl3.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke);
                    dsl_create = dsl4;
                } else {
                    GetInitializationData getInitializationData = this.getInitializationData;
                    c184991.L$0 = this;
                    c184991.L$1 = dsl_create;
                    c184991.L$2 = dsl_create;
                    c184991.L$3 = dsl_create;
                    c184991.label = 1;
                    objInvoke = getInitializationData.invoke(c184991);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    androidBuildHeaderBiddingToken = this;
                    dsl = dsl_create;
                    dsl2 = dsl;
                    dsl_create.setInitializationData((InitializationDataOuterClass.InitializationData) objInvoke);
                    DeviceInfoRepository deviceInfoRepository4 = androidBuildHeaderBiddingToken.deviceInfoRepository;
                    c184991.L$0 = dsl2;
                    c184991.L$1 = dsl;
                    c184991.L$2 = null;
                    c184991.L$3 = null;
                    c184991.label = 3;
                    objInvoke = deviceInfoRepository4.staticDeviceInfo(c184991);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    dsl3 = dsl;
                    dsl4 = dsl2;
                    dsl3.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke);
                    dsl_create = dsl4;
                }
            } else {
                dsl_create.setSessionToken(this.sessionRepository.getSessionToken());
                dsl_create.setStaticDeviceInfo(this.deviceInfoRepository.cachedStaticDeviceInfo());
            }
        }
        return dsl_create._build();
    }
}
