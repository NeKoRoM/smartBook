package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gatewayprotocol.p375v1.ClientInfoOuterClass;
import gatewayprotocol.p375v1.LimitedSessionTokenKt;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\t\u001a\u00020\nH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetLimitedSessionToken;", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "mediationRepository", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;)V", "invoke", "Lgatewayprotocol/v1/UniversalRequestOuterClass$LimitedSessionToken;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidGetLimitedSessionToken implements GetLimitedSessionToken {

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final MediationRepository mediationRepository;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken$invoke$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken", m151441f = "AndroidGetLimitedSessionToken.kt", m151442l = {19, 20, 21, 22}, m151443m = "invoke")
    static final class C185081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C185081(Continuation<? super C185081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetLimitedSessionToken.this.invoke(this);
        }
    }

    public AndroidGetLimitedSessionToken(@NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull MediationRepository mediationRepository) {
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(mediationRepository, "mediationRepository");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:34:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0124  */
    /* JADX WARN: Code duplicated, block: B:38:0x0140  */
    /* JADX WARN: Code duplicated, block: B:46:0x0172  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetLimitedSessionToken
    @Nullable
    public Object invoke(@NotNull Continuation<? super UniversalRequestOuterClass.LimitedSessionToken> continuation) {
        C185081 c185081;
        LimitedSessionTokenKt.Dsl dsl_create;
        AndroidGetLimitedSessionToken androidGetLimitedSessionToken;
        LimitedSessionTokenKt.Dsl dsl;
        LimitedSessionTokenKt.Dsl dsl2;
        LimitedSessionTokenKt.Dsl dsl3;
        LimitedSessionTokenKt.Dsl dsl4;
        LimitedSessionTokenKt.Dsl dsl5;
        AndroidGetLimitedSessionToken androidGetLimitedSessionToken2;
        LimitedSessionTokenKt.Dsl dsl6;
        LimitedSessionTokenKt.Dsl dsl7;
        LimitedSessionTokenKt.Dsl dsl8;
        AndroidGetLimitedSessionToken androidGetLimitedSessionToken3;
        LimitedSessionTokenKt.Dsl dsl9;
        LimitedSessionTokenKt.Dsl dsl10;
        LimitedSessionTokenKt.Dsl dsl11;
        AndroidGetLimitedSessionToken androidGetLimitedSessionToken4;
        String gameId;
        String name;
        String version;
        if (continuation instanceof C185081) {
            c185081 = (C185081) continuation;
            int i3 = c185081.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185081.label = i3 - Integer.MIN_VALUE;
            } else {
                c185081 = new C185081(continuation);
            }
        } else {
            c185081 = new C185081(continuation);
        }
        Object objStaticDeviceInfo = c185081.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185081.label;
        if (i4 != 0) {
            if (i4 == 1) {
                dsl_create = (LimitedSessionTokenKt.Dsl) c185081.L$3;
                dsl = (LimitedSessionTokenKt.Dsl) c185081.L$2;
                dsl2 = (LimitedSessionTokenKt.Dsl) c185081.L$1;
                androidGetLimitedSessionToken = (AndroidGetLimitedSessionToken) c185081.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
            } else if (i4 == 2) {
                dsl3 = (LimitedSessionTokenKt.Dsl) c185081.L$3;
                dsl4 = (LimitedSessionTokenKt.Dsl) c185081.L$2;
                dsl5 = (LimitedSessionTokenKt.Dsl) c185081.L$1;
                androidGetLimitedSessionToken2 = (AndroidGetLimitedSessionToken) c185081.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
                String deviceModel = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getDeviceModel();
                Intrinsics.m151743i(deviceModel, "deviceInfoRepository.sta…cDeviceInfo().deviceModel");
                dsl3.setDeviceModel(deviceModel);
                DeviceInfoRepository deviceInfoRepository = androidGetLimitedSessionToken2.deviceInfoRepository;
                c185081.L$0 = androidGetLimitedSessionToken2;
                c185081.L$1 = dsl5;
                c185081.L$2 = dsl4;
                c185081.L$3 = dsl4;
                c185081.label = 3;
                objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(c185081);
                if (objStaticDeviceInfo == objF) {
                    return objF;
                }
                dsl6 = dsl4;
                dsl7 = dsl6;
                dsl8 = dsl5;
                androidGetLimitedSessionToken3 = androidGetLimitedSessionToken2;
                String osVersion = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getOsVersion();
                Intrinsics.m151743i(osVersion, "deviceInfoRepository.staticDeviceInfo().osVersion");
                dsl6.setOsVersion(osVersion);
                DeviceInfoRepository deviceInfoRepository2 = androidGetLimitedSessionToken3.deviceInfoRepository;
                c185081.L$0 = androidGetLimitedSessionToken3;
                c185081.L$1 = dsl8;
                c185081.L$2 = dsl7;
                c185081.L$3 = dsl7;
                c185081.label = 4;
                objStaticDeviceInfo = deviceInfoRepository2.getIdfi(c185081);
                if (objStaticDeviceInfo == objF) {
                    return objF;
                }
                dsl9 = dsl7;
                dsl10 = dsl9;
                dsl11 = dsl8;
                androidGetLimitedSessionToken4 = androidGetLimitedSessionToken3;
            } else if (i4 == 3) {
                dsl6 = (LimitedSessionTokenKt.Dsl) c185081.L$3;
                dsl7 = (LimitedSessionTokenKt.Dsl) c185081.L$2;
                dsl8 = (LimitedSessionTokenKt.Dsl) c185081.L$1;
                androidGetLimitedSessionToken3 = (AndroidGetLimitedSessionToken) c185081.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
                String osVersion2 = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getOsVersion();
                Intrinsics.m151743i(osVersion2, "deviceInfoRepository.staticDeviceInfo().osVersion");
                dsl6.setOsVersion(osVersion2);
                DeviceInfoRepository deviceInfoRepository3 = androidGetLimitedSessionToken3.deviceInfoRepository;
                c185081.L$0 = androidGetLimitedSessionToken3;
                c185081.L$1 = dsl8;
                c185081.L$2 = dsl7;
                c185081.L$3 = dsl7;
                c185081.label = 4;
                objStaticDeviceInfo = deviceInfoRepository3.getIdfi(c185081);
                if (objStaticDeviceInfo == objF) {
                    return objF;
                }
                dsl9 = dsl7;
                dsl10 = dsl9;
                dsl11 = dsl8;
                androidGetLimitedSessionToken4 = androidGetLimitedSessionToken3;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dsl9 = (LimitedSessionTokenKt.Dsl) c185081.L$3;
                dsl10 = (LimitedSessionTokenKt.Dsl) c185081.L$2;
                dsl11 = (LimitedSessionTokenKt.Dsl) c185081.L$1;
                androidGetLimitedSessionToken4 = (AndroidGetLimitedSessionToken) c185081.L$0;
                ResultKt.m150695b(objStaticDeviceInfo);
            }
            dsl9.setIdfi((String) objStaticDeviceInfo);
            dsl10.setSdkVersion(41204);
            dsl10.setSdkVersionName("4.12.4");
            gameId = androidGetLimitedSessionToken4.sessionRepository.getGameId();
            if (gameId != null) {
                dsl10.setGameId(gameId);
            }
            dsl10.setPlatform(ClientInfoOuterClass.Platform.PLATFORM_ANDROID);
            dsl10.setMediationProvider((ClientInfoOuterClass.MediationProvider) androidGetLimitedSessionToken4.mediationRepository.getMediationProvider().invoke());
            name = androidGetLimitedSessionToken4.mediationRepository.getName();
            if (name != null && dsl10.getMediationProvider() == ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_CUSTOM) {
                dsl10.setCustomMediationName(name);
            }
            version = androidGetLimitedSessionToken4.mediationRepository.getVersion();
            if (version != null) {
                dsl10.setMediationVersion(version);
            }
            return dsl11._build();
        }
        ResultKt.m150695b(objStaticDeviceInfo);
        LimitedSessionTokenKt.Dsl.Companion companion = LimitedSessionTokenKt.Dsl.INSTANCE;
        UniversalRequestOuterClass.LimitedSessionToken.Builder builderNewBuilder = UniversalRequestOuterClass.LimitedSessionToken.newBuilder();
        Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
        dsl_create = companion._create(builderNewBuilder);
        dsl_create.setSessionId(this.sessionRepository.getSessionId());
        DeviceInfoRepository deviceInfoRepository4 = this.deviceInfoRepository;
        c185081.L$0 = this;
        c185081.L$1 = dsl_create;
        c185081.L$2 = dsl_create;
        c185081.L$3 = dsl_create;
        c185081.label = 1;
        objStaticDeviceInfo = deviceInfoRepository4.staticDeviceInfo(c185081);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        androidGetLimitedSessionToken = this;
        dsl = dsl_create;
        dsl2 = dsl;
        String deviceMake = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getDeviceMake();
        Intrinsics.m151743i(deviceMake, "deviceInfoRepository.staticDeviceInfo().deviceMake");
        dsl_create.setDeviceMake(deviceMake);
        DeviceInfoRepository deviceInfoRepository5 = androidGetLimitedSessionToken.deviceInfoRepository;
        c185081.L$0 = androidGetLimitedSessionToken;
        c185081.L$1 = dsl2;
        c185081.L$2 = dsl;
        c185081.L$3 = dsl;
        c185081.label = 2;
        objStaticDeviceInfo = deviceInfoRepository5.staticDeviceInfo(c185081);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        dsl3 = dsl;
        dsl4 = dsl3;
        dsl5 = dsl2;
        androidGetLimitedSessionToken2 = androidGetLimitedSessionToken;
        String deviceModel2 = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getDeviceModel();
        Intrinsics.m151743i(deviceModel2, "deviceInfoRepository.sta…cDeviceInfo().deviceModel");
        dsl3.setDeviceModel(deviceModel2);
        DeviceInfoRepository deviceInfoRepository6 = androidGetLimitedSessionToken2.deviceInfoRepository;
        c185081.L$0 = androidGetLimitedSessionToken2;
        c185081.L$1 = dsl5;
        c185081.L$2 = dsl4;
        c185081.L$3 = dsl4;
        c185081.label = 3;
        objStaticDeviceInfo = deviceInfoRepository6.staticDeviceInfo(c185081);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        dsl6 = dsl4;
        dsl7 = dsl6;
        dsl8 = dsl5;
        androidGetLimitedSessionToken3 = androidGetLimitedSessionToken2;
        String osVersion3 = ((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo).getOsVersion();
        Intrinsics.m151743i(osVersion3, "deviceInfoRepository.staticDeviceInfo().osVersion");
        dsl6.setOsVersion(osVersion3);
        DeviceInfoRepository deviceInfoRepository7 = androidGetLimitedSessionToken3.deviceInfoRepository;
        c185081.L$0 = androidGetLimitedSessionToken3;
        c185081.L$1 = dsl8;
        c185081.L$2 = dsl7;
        c185081.L$3 = dsl7;
        c185081.label = 4;
        objStaticDeviceInfo = deviceInfoRepository7.getIdfi(c185081);
        if (objStaticDeviceInfo == objF) {
            return objF;
        }
        dsl9 = dsl7;
        dsl10 = dsl9;
        dsl11 = dsl8;
        androidGetLimitedSessionToken4 = androidGetLimitedSessionToken3;
        dsl9.setIdfi((String) objStaticDeviceInfo);
        dsl10.setSdkVersion(41204);
        dsl10.setSdkVersionName("4.12.4");
        gameId = androidGetLimitedSessionToken4.sessionRepository.getGameId();
        if (gameId != null) {
            dsl10.setGameId(gameId);
        }
        dsl10.setPlatform(ClientInfoOuterClass.Platform.PLATFORM_ANDROID);
        dsl10.setMediationProvider((ClientInfoOuterClass.MediationProvider) androidGetLimitedSessionToken4.mediationRepository.getMediationProvider().invoke());
        name = androidGetLimitedSessionToken4.mediationRepository.getName();
        if (name != null) {
            dsl10.setCustomMediationName(name);
        }
        version = androidGetLimitedSessionToken4.mediationRepository.getVersion();
        if (version != null) {
            dsl10.setMediationVersion(version);
        }
        return dsl11._build();
    }
}
