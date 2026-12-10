package com.unity3d.ads.core.domain;

import com.json.C14170v8;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.properties.SdkProperties;
import gatewayprotocol.p375v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.p375v1.StaticDeviceInfoOuterClass;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bH\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetAdPlayerContext;", "", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "invoke", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidGetAdPlayerContext {

    @NotNull
    public static final String KEY_GAME_ID = "gameId";

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetAdPlayerContext$invoke$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidGetAdPlayerContext", m151441f = "AndroidGetAdPlayerContext.kt", m151442l = {15}, m151443m = "invoke")
    static final class C185021 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185021(Continuation<? super C185021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetAdPlayerContext.this.invoke(this);
        }
    }

    public AndroidGetAdPlayerContext(@NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository) {
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super Map<String, ? extends Object>> continuation) {
        C185021 c185021;
        AndroidGetAdPlayerContext androidGetAdPlayerContext;
        if (continuation instanceof C185021) {
            c185021 = (C185021) continuation;
            int i3 = c185021.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185021.label = i3 - Integer.MIN_VALUE;
            } else {
                c185021 = new C185021(continuation);
            }
        } else {
            c185021 = new C185021(continuation);
        }
        Object objStaticDeviceInfo = c185021.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185021.label;
        if (i4 == 0) {
            ResultKt.m150695b(objStaticDeviceInfo);
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            c185021.L$0 = this;
            c185021.label = 1;
            objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(c185021);
            if (objStaticDeviceInfo == objF) {
                return objF;
            }
            androidGetAdPlayerContext = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidGetAdPlayerContext = (AndroidGetAdPlayerContext) c185021.L$0;
            ResultKt.m150695b(objStaticDeviceInfo);
        }
        StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = (StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo;
        DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo = androidGetAdPlayerContext.deviceInfoRepository.getDynamicDeviceInfo();
        String gameId = androidGetAdPlayerContext.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return MapsKt.m151210o(TuplesKt.m150704a("bundleId", staticDeviceInfo.getBundleId()), TuplesKt.m150704a("bundleVersion", staticDeviceInfo.getBundleVersion()), TuplesKt.m150704a("webviewHash", "unknown"), TuplesKt.m150704a("sdkVersion", Boxing.m151437e(SdkProperties.getVersionCode())), TuplesKt.m150704a("sdkVersionName", SdkProperties.getVersionName()), TuplesKt.m150704a("osVersion", staticDeviceInfo.getOsVersion()), TuplesKt.m150704a("systemLanguage", Locale.getDefault().toString()), TuplesKt.m150704a(C14170v8.i.f104262l, staticDeviceInfo.getDeviceModel()), TuplesKt.m150704a("limitAdTracking", Boxing.m151433a(dynamicDeviceInfo.getLimitedTracking())), TuplesKt.m150704a("maxVolume", Boxing.m151435c(dynamicDeviceInfo.getAndroid().getMaxVolume())), TuplesKt.m150704a(KEY_GAME_ID, gameId));
    }
}
