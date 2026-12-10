package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.json.C13371cr;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gatewayprotocol.p375v1.AllowedPiiOuterClass;
import gatewayprotocol.p375v1.MutableDataOuterClass;
import gatewayprotocol.p375v1.SessionCountersOuterClass;
import gatewayprotocol.p375v1.UniversalResponseOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayUniversalResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayUniversalResponse;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;)V", "invoke", "", C13371cr.f99728n, "Lgatewayprotocol/v1/UniversalResponseOuterClass$UniversalResponse;", "(Lgatewayprotocol/v1/UniversalResponseOuterClass$UniversalResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidHandleGatewayUniversalResponse implements HandleGatewayUniversalResponse {

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse", m151441f = "AndroidHandleGatewayUniversalResponse.kt", m151442l = {36, 42, 45}, m151443m = "invoke")
    static final class C185201 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C185201(Continuation<? super C185201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayUniversalResponse.this.invoke(null, this);
        }
    }

    public AndroidHandleGatewayUniversalResponse(@NotNull SessionRepository sessionRepository, @NotNull DeviceInfoRepository deviceInfoRepository) {
        Intrinsics.m151744j(sessionRepository, "sessionRepository");
        Intrinsics.m151744j(deviceInfoRepository, "deviceInfoRepository");
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.HandleGatewayUniversalResponse
    @Nullable
    public Object invoke(@NotNull UniversalResponseOuterClass.UniversalResponse universalResponse, @NotNull Continuation<? super Unit> continuation) throws GatewayException {
        C185201 c185201;
        MutableDataOuterClass.MutableData mutableData;
        Object value;
        AllowedPiiOuterClass.AllowedPii allowedPii;
        AndroidHandleGatewayUniversalResponse androidHandleGatewayUniversalResponse;
        SessionRepository sessionRepository;
        ByteString privacyFsm;
        if (continuation instanceof C185201) {
            c185201 = (C185201) continuation;
            int i3 = c185201.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185201.label = i3 - Integer.MIN_VALUE;
            } else {
                c185201 = new C185201(continuation);
            }
        } else {
            c185201 = new C185201(continuation);
        }
        Object obj = c185201.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185201.label;
        if (i4 != 0) {
            if (i4 == 1) {
                mutableData = (MutableDataOuterClass.MutableData) c185201.L$1;
                androidHandleGatewayUniversalResponse = (AndroidHandleGatewayUniversalResponse) c185201.L$0;
                ResultKt.m150695b(obj);
            } else {
                if (i4 == 2) {
                    mutableData = (MutableDataOuterClass.MutableData) c185201.L$1;
                    androidHandleGatewayUniversalResponse = (AndroidHandleGatewayUniversalResponse) c185201.L$0;
                    ResultKt.m150695b(obj);
                    if (mutableData.hasPrivacyFsm()) {
                        sessionRepository = androidHandleGatewayUniversalResponse.sessionRepository;
                        privacyFsm = mutableData.getPrivacyFsm();
                        Intrinsics.m151743i(privacyFsm, "mutableData.privacyFsm");
                        c185201.L$0 = null;
                        c185201.L$1 = null;
                        c185201.label = 3;
                        if (sessionRepository.setPrivacyFsm(privacyFsm, c185201) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        if (universalResponse.hasError()) {
            this.sessionRepository.setShouldInitialize(false);
            String errorText = universalResponse.getError().getErrorText();
            Intrinsics.m151743i(errorText, "response.error.errorText");
            throw new GatewayException(errorText, new IllegalStateException(universalResponse.getError().getErrorText()), "gateway_universal", universalResponse.getError().getErrorText());
        }
        if (universalResponse.hasMutableData()) {
            mutableData = universalResponse.getMutableData();
            MutableStateFlow<AllowedPiiOuterClass.AllowedPii> allowedPii2 = this.deviceInfoRepository.getAllowedPii();
            do {
                value = allowedPii2.getValue();
                allowedPii = mutableData.getAllowedPii();
                Intrinsics.m151743i(allowedPii, "mutableData.allowedPii");
            } while (!allowedPii2.compareAndSet(value, allowedPii));
            SessionRepository sessionRepository2 = this.sessionRepository;
            ByteString currentState = mutableData.getCurrentState();
            Intrinsics.m151743i(currentState, "mutableData.currentState");
            sessionRepository2.setGatewayState(currentState);
            if (mutableData.hasSessionToken()) {
                SessionRepository sessionRepository3 = this.sessionRepository;
                ByteString sessionToken = mutableData.getSessionToken();
                Intrinsics.m151743i(sessionToken, "mutableData.sessionToken");
                sessionRepository3.setSessionToken(sessionToken);
            }
            if (mutableData.hasPrivacy()) {
                SessionRepository sessionRepository4 = this.sessionRepository;
                ByteString privacy = mutableData.getPrivacy();
                Intrinsics.m151743i(privacy, "mutableData.privacy");
                c185201.L$0 = this;
                c185201.L$1 = mutableData;
                c185201.label = 1;
                if (sessionRepository4.setPrivacy(privacy, c185201) == objF) {
                    return objF;
                }
            }
            androidHandleGatewayUniversalResponse = this;
        }
        return Unit.f175455a;
        if (mutableData.hasSessionCounters()) {
            SessionRepository sessionRepository5 = androidHandleGatewayUniversalResponse.sessionRepository;
            SessionCountersOuterClass.SessionCounters sessionCounters = mutableData.getSessionCounters();
            Intrinsics.m151743i(sessionCounters, "mutableData.sessionCounters");
            sessionRepository5.setSessionCounters(sessionCounters);
        }
        if (mutableData.hasCache()) {
            SessionRepository sessionRepository6 = androidHandleGatewayUniversalResponse.sessionRepository;
            ByteString cache = mutableData.getCache();
            Intrinsics.m151743i(cache, "mutableData.cache");
            c185201.L$0 = androidHandleGatewayUniversalResponse;
            c185201.L$1 = mutableData;
            c185201.label = 2;
            if (sessionRepository6.setGatewayCache(cache, c185201) == objF) {
                return objF;
            }
        }
        if (mutableData.hasPrivacyFsm()) {
            sessionRepository = androidHandleGatewayUniversalResponse.sessionRepository;
            privacyFsm = mutableData.getPrivacyFsm();
            Intrinsics.m151743i(privacyFsm, "mutableData.privacyFsm");
            c185201.L$0 = null;
            c185201.L$1 = null;
            c185201.label = 3;
            if (sessionRepository.setPrivacyFsm(privacyFsm, c185201) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        return Unit.f175455a;
    }
}
