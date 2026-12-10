package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import gatewayprotocol.p375v1.InitializationDeviceInfoKt;
import gatewayprotocol.p375v1.InitializationRequestKt;
import gatewayprotocol.p375v1.InitializationRequestOuterClass;
import gatewayprotocol.p375v1.StaticDeviceInfoOuterClass;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\fH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetInitializationRequestPayload;", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "legacyUserConsentRepository", "Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;", "(Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;)V", "invoke", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationRequest;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidGetInitializationRequestPayload implements GetInitializationRequestPayload {

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetClientInfo getClientInfo;

    @NotNull
    private final LegacyUserConsentRepository legacyUserConsentRepository;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload", m151441f = "AndroidGetInitializationRequestPayload.kt", m151442l = {22, 30, DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER, 42, 47, IronSourceConstants.SET_USER_ID, IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invoke")
    static final class C185071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C185071(Continuation<? super C185071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetInitializationRequestPayload.this.invoke(this);
        }
    }

    public AndroidGetInitializationRequestPayload(@NotNull GetClientInfo getClientInfo, @NotNull SessionRepository sessionRepository, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull LegacyUserConsentRepository legacyUserConsentRepository) {
        Intrinsics.m151744j(getClientInfo, "getClientInfo");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(legacyUserConsentRepository, "legacyUserConsentRepository");
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0104  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:40:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x018c  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0258 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0259  */
    /* JADX WARN: Code duplicated, block: B:52:0x0260  */
    /* JADX WARN: Code duplicated, block: B:55:0x0274 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0279  */
    /* JADX WARN: Code duplicated, block: B:60:0x027f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0282  */
    /* JADX WARN: Code duplicated, block: B:65:0x0296 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0297  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:79:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.GetInitializationRequestPayload
    @Nullable
    public Object invoke(@NotNull Continuation<? super InitializationRequestOuterClass.InitializationRequest> continuation) {
        C185071 c185071;
        InitializationRequestKt.Dsl dsl_create;
        boolean z2;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload;
        InitializationRequestKt.Dsl dsl;
        InitializationRequestKt.Dsl dsl2;
        String analyticsUserId;
        InitializationDeviceInfoKt.Dsl dsl_create2;
        InitializationDeviceInfoKt.Dsl dsl3;
        InitializationRequestKt.Dsl dsl4;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload2;
        InitializationDeviceInfoKt.Dsl dsl5;
        InitializationRequestKt.Dsl dsl6;
        InitializationDeviceInfoKt.Dsl dsl7;
        InitializationRequestKt.Dsl dsl8;
        InitializationRequestKt.Dsl dsl9;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload3;
        ByteString byteString;
        String str;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload4;
        ByteString byteString2;
        InitializationRequestKt.Dsl dsl10;
        InitializationRequestKt.Dsl dsl11;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload5;
        ByteString byteString3;
        String legacyFlowUserConsent;
        if (continuation instanceof C185071) {
            c185071 = (C185071) continuation;
            int i3 = c185071.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185071.label = i3 - Integer.MIN_VALUE;
            } else {
                c185071 = new C185071(continuation);
            }
        } else {
            c185071 = new C185071(continuation);
        }
        Object idfi = c185071.result;
        Object objF = IntrinsicsKt.m151432f();
        switch (c185071.label) {
            case 0:
                ResultKt.m150695b(idfi);
                InitializationRequestKt.Dsl.Companion companion = InitializationRequestKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationRequest.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
                dsl_create = companion._create(builderNewBuilder);
                Storage storage = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                if (storage.readStorage()) {
                    Object obj = storage.get("configuration.hasInitialized");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    if (bool != null ? bool.booleanValue() : false) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                dsl_create.setIsFirstInit(!z2);
                dsl_create.setClientInfo(this.getClientInfo.invoke());
                DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
                c185071.L$0 = this;
                c185071.L$1 = dsl_create;
                c185071.L$2 = dsl_create;
                c185071.L$3 = dsl_create;
                c185071.label = 1;
                idfi = deviceInfoRepository.getIdfi(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload = this;
                dsl = dsl_create;
                dsl2 = dsl;
                dsl_create.setIdfi((String) idfi);
                analyticsUserId = androidGetInitializationRequestPayload.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(androidGetInitializationRequestPayload.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion2 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder2 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.m151743i(builderNewBuilder2, "newBuilder()");
                dsl_create2 = companion2._create(builderNewBuilder2);
                dsl_create2.setBundleId(androidGetInitializationRequestPayload.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(androidGetInitializationRequestPayload.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(androidGetInitializationRequestPayload.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(androidGetInitializationRequestPayload.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository2 = androidGetInitializationRequestPayload.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload;
                c185071.L$1 = dsl2;
                c185071.L$2 = dsl;
                c185071.L$3 = dsl_create2;
                c185071.L$4 = dsl;
                c185071.L$5 = dsl_create2;
                c185071.L$6 = dsl_create2;
                c185071.label = 2;
                idfi = deviceInfoRepository2.staticDeviceInfo(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl3 = dsl_create2;
                dsl4 = dsl2;
                androidGetInitializationRequestPayload2 = androidGetInitializationRequestPayload;
                dsl5 = dsl3;
                dsl6 = dsl;
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository3 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = dsl5;
                c185071.L$4 = dsl;
                c185071.L$5 = dsl3;
                c185071.L$6 = dsl3;
                c185071.label = 3;
                idfi = deviceInfoRepository3.staticDeviceInfo(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl7 = dsl3;
                dsl7.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalRamMemory());
                dsl3.setCurrentUiTheme(androidGetInitializationRequestPayload2.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.m151743i(networkOperator, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl3.setNetworkOperator(networkOperator);
                dsl3.setBatteryLevel(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl3.setBatteryStatus(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl3.setSystemBootTime(androidGetInitializationRequestPayload2.deviceInfoRepository.getSystemBootTime());
                String language = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.m151743i(language, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl3.setLanguage(language);
                dsl3.setLocalList(CollectionsKt.m151091E0(androidGetInitializationRequestPayload2.deviceInfoRepository.getLocaleList(), StringUtils.COMMA, null, null, 0, null, null, 62, null));
                dsl3.setConnectionType(androidGetInitializationRequestPayload2.deviceInfoRepository.getConnectionTypeStr());
                dsl.setDeviceInfo(dsl5._build());
                DeviceInfoRepository deviceInfoRepository4 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = null;
                c185071.L$4 = null;
                c185071.L$5 = null;
                c185071.L$6 = null;
                c185071.label = 4;
                idfi = deviceInfoRepository4.getAuidByteString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl8 = dsl6;
                dsl9 = dsl4;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                byteString = (ByteString) idfi;
                if (byteString != null) {
                    dsl8.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository5 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 5;
                idfi = deviceInfoRepository5.getAuidString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository2 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository2.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 1:
                dsl_create = (InitializationRequestKt.Dsl) c185071.L$3;
                dsl = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl2 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                dsl_create.setIdfi((String) idfi);
                analyticsUserId = androidGetInitializationRequestPayload.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(androidGetInitializationRequestPayload.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion3 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder3 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.m151743i(builderNewBuilder3, "newBuilder()");
                dsl_create2 = companion3._create(builderNewBuilder3);
                dsl_create2.setBundleId(androidGetInitializationRequestPayload.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(androidGetInitializationRequestPayload.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(androidGetInitializationRequestPayload.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(androidGetInitializationRequestPayload.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository6 = androidGetInitializationRequestPayload.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload;
                c185071.L$1 = dsl2;
                c185071.L$2 = dsl;
                c185071.L$3 = dsl_create2;
                c185071.L$4 = dsl;
                c185071.L$5 = dsl_create2;
                c185071.L$6 = dsl_create2;
                c185071.label = 2;
                idfi = deviceInfoRepository6.staticDeviceInfo(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl3 = dsl_create2;
                dsl4 = dsl2;
                androidGetInitializationRequestPayload2 = androidGetInitializationRequestPayload;
                dsl5 = dsl3;
                dsl6 = dsl;
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository7 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = dsl5;
                c185071.L$4 = dsl;
                c185071.L$5 = dsl3;
                c185071.L$6 = dsl3;
                c185071.label = 3;
                idfi = deviceInfoRepository7.staticDeviceInfo(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl7 = dsl3;
                dsl7.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalRamMemory());
                dsl3.setCurrentUiTheme(androidGetInitializationRequestPayload2.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator2 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.m151743i(networkOperator2, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl3.setNetworkOperator(networkOperator2);
                dsl3.setBatteryLevel(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl3.setBatteryStatus(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl3.setSystemBootTime(androidGetInitializationRequestPayload2.deviceInfoRepository.getSystemBootTime());
                String language2 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.m151743i(language2, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl3.setLanguage(language2);
                dsl3.setLocalList(CollectionsKt.m151091E0(androidGetInitializationRequestPayload2.deviceInfoRepository.getLocaleList(), StringUtils.COMMA, null, null, 0, null, null, 62, null));
                dsl3.setConnectionType(androidGetInitializationRequestPayload2.deviceInfoRepository.getConnectionTypeStr());
                dsl.setDeviceInfo(dsl5._build());
                DeviceInfoRepository deviceInfoRepository8 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = null;
                c185071.L$4 = null;
                c185071.L$5 = null;
                c185071.L$6 = null;
                c185071.label = 4;
                idfi = deviceInfoRepository8.getAuidByteString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl8 = dsl6;
                dsl9 = dsl4;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                byteString = (ByteString) idfi;
                if (byteString != null) {
                    dsl8.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository9 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 5;
                idfi = deviceInfoRepository9.getAuidString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository3 = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository3.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository4 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository4.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 2:
                dsl_create2 = (InitializationDeviceInfoKt.Dsl) c185071.L$6;
                dsl3 = (InitializationDeviceInfoKt.Dsl) c185071.L$5;
                dsl = (InitializationRequestKt.Dsl) c185071.L$4;
                dsl5 = (InitializationDeviceInfoKt.Dsl) c185071.L$3;
                dsl6 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl4 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload2 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository10 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = dsl5;
                c185071.L$4 = dsl;
                c185071.L$5 = dsl3;
                c185071.L$6 = dsl3;
                c185071.label = 3;
                idfi = deviceInfoRepository10.staticDeviceInfo(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl7 = dsl3;
                dsl7.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalRamMemory());
                dsl3.setCurrentUiTheme(androidGetInitializationRequestPayload2.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator3 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.m151743i(networkOperator3, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl3.setNetworkOperator(networkOperator3);
                dsl3.setBatteryLevel(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl3.setBatteryStatus(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl3.setSystemBootTime(androidGetInitializationRequestPayload2.deviceInfoRepository.getSystemBootTime());
                String language3 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.m151743i(language3, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl3.setLanguage(language3);
                dsl3.setLocalList(CollectionsKt.m151091E0(androidGetInitializationRequestPayload2.deviceInfoRepository.getLocaleList(), StringUtils.COMMA, null, null, 0, null, null, 62, null));
                dsl3.setConnectionType(androidGetInitializationRequestPayload2.deviceInfoRepository.getConnectionTypeStr());
                dsl.setDeviceInfo(dsl5._build());
                DeviceInfoRepository deviceInfoRepository11 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = null;
                c185071.L$4 = null;
                c185071.L$5 = null;
                c185071.L$6 = null;
                c185071.label = 4;
                idfi = deviceInfoRepository11.getAuidByteString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl8 = dsl6;
                dsl9 = dsl4;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                byteString = (ByteString) idfi;
                if (byteString != null) {
                    dsl8.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository12 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 5;
                idfi = deviceInfoRepository12.getAuidString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository5 = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository5.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository6 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository6.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 3:
                dsl7 = (InitializationDeviceInfoKt.Dsl) c185071.L$6;
                dsl3 = (InitializationDeviceInfoKt.Dsl) c185071.L$5;
                dsl = (InitializationRequestKt.Dsl) c185071.L$4;
                dsl5 = (InitializationDeviceInfoKt.Dsl) c185071.L$3;
                dsl6 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl4 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload2 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                dsl7.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) idfi).getTotalRamMemory());
                dsl3.setCurrentUiTheme(androidGetInitializationRequestPayload2.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator4 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.m151743i(networkOperator4, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl3.setNetworkOperator(networkOperator4);
                dsl3.setBatteryLevel(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl3.setBatteryStatus(androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl3.setSystemBootTime(androidGetInitializationRequestPayload2.deviceInfoRepository.getSystemBootTime());
                String language4 = androidGetInitializationRequestPayload2.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.m151743i(language4, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl3.setLanguage(language4);
                dsl3.setLocalList(CollectionsKt.m151091E0(androidGetInitializationRequestPayload2.deviceInfoRepository.getLocaleList(), StringUtils.COMMA, null, null, 0, null, null, 62, null));
                dsl3.setConnectionType(androidGetInitializationRequestPayload2.deviceInfoRepository.getConnectionTypeStr());
                dsl.setDeviceInfo(dsl5._build());
                DeviceInfoRepository deviceInfoRepository13 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload2;
                c185071.L$1 = dsl4;
                c185071.L$2 = dsl6;
                c185071.L$3 = null;
                c185071.L$4 = null;
                c185071.L$5 = null;
                c185071.L$6 = null;
                c185071.label = 4;
                idfi = deviceInfoRepository13.getAuidByteString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl8 = dsl6;
                dsl9 = dsl4;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                byteString = (ByteString) idfi;
                if (byteString != null) {
                    dsl8.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository14 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 5;
                idfi = deviceInfoRepository14.getAuidString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository7 = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository7.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository8 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository8.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 4:
                dsl8 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl9 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                byteString = (ByteString) idfi;
                if (byteString != null) {
                    dsl8.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository15 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 5;
                idfi = deviceInfoRepository15.getAuidString(c185071);
                if (idfi == objF) {
                    return objF;
                }
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository9 = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository9.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository10 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository10.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 5:
                dsl8 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl9 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                str = (String) idfi;
                if (!(str != null || str.length() == 0)) {
                    dsl8.setAuidString(str);
                }
                SessionRepository sessionRepository11 = androidGetInitializationRequestPayload3.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload3;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 6;
                idfi = sessionRepository11.getPrivacy(c185071);
                if (idfi == objF) {
                    return objF;
                }
                androidGetInitializationRequestPayload4 = androidGetInitializationRequestPayload3;
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository12 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository12.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 6:
                dsl8 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl9 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload4 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                byteString2 = (ByteString) idfi;
                if (!byteString2.isEmpty()) {
                    dsl8.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository13 = androidGetInitializationRequestPayload4.sessionRepository;
                c185071.L$0 = androidGetInitializationRequestPayload4;
                c185071.L$1 = dsl9;
                c185071.L$2 = dsl8;
                c185071.label = 7;
                idfi = sessionRepository13.getGatewayCache(c185071);
                if (idfi == objF) {
                    return objF;
                }
                dsl10 = dsl8;
                dsl11 = dsl9;
                androidGetInitializationRequestPayload5 = androidGetInitializationRequestPayload4;
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            case 7:
                dsl10 = (InitializationRequestKt.Dsl) c185071.L$2;
                dsl11 = (InitializationRequestKt.Dsl) c185071.L$1;
                androidGetInitializationRequestPayload5 = (AndroidGetInitializationRequestPayload) c185071.L$0;
                ResultKt.m150695b(idfi);
                byteString3 = (ByteString) idfi;
                if (!byteString3.isEmpty()) {
                    dsl10.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload5.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl10.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                return dsl11._build();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
