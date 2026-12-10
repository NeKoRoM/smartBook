package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.p375v1.PrivacyUpdateResponseOuterClass;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import gatewayprotocol.p375v1.UniversalResponseOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;", "", "getPrivacyUpdateRequest", "Lcom/unity3d/ads/core/domain/GetPrivacyUpdateRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "(Lcom/unity3d/ads/core/domain/GetPrivacyUpdateRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/gatewayclient/GatewayClient;)V", "invoke", "Lgatewayprotocol/v1/PrivacyUpdateResponseOuterClass$PrivacyUpdateResponse;", "privacyUpdateVersion", "", "privacyUpdateContent", "Lcom/google/protobuf/ByteString;", "(ILcom/google/protobuf/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SendPrivacyUpdateRequest {

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetPrivacyUpdateRequest getPrivacyUpdateRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.SendPrivacyUpdateRequest$invoke$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.SendPrivacyUpdateRequest", m151441f = "SendPrivacyUpdateRequest.kt", m151442l = {21, 23}, m151443m = "invoke")
    static final class C185541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185541(Continuation<? super C185541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SendPrivacyUpdateRequest.this.invoke(0, null, this);
        }
    }

    public SendPrivacyUpdateRequest(@NotNull GetPrivacyUpdateRequest getPrivacyUpdateRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull GatewayClient gatewayClient) {
        Intrinsics.m151744j(getPrivacyUpdateRequest, "getPrivacyUpdateRequest");
        Intrinsics.m151744j(getRequestPolicy, "getRequestPolicy");
        Intrinsics.m151744j(gatewayClient, "gatewayClient");
        this.getPrivacyUpdateRequest = getPrivacyUpdateRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object invoke(int i3, @NotNull ByteString byteString, @NotNull Continuation<? super PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse> continuation) {
        C185541 c185541;
        SendPrivacyUpdateRequest sendPrivacyUpdateRequest;
        if (continuation instanceof C185541) {
            c185541 = (C185541) continuation;
            int i4 = c185541.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c185541.label = i4 - Integer.MIN_VALUE;
            } else {
                c185541 = new C185541(continuation);
            }
        } else {
            c185541 = new C185541(continuation);
        }
        C185541 c185542 = c185541;
        Object objInvoke = c185542.result;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = c185542.label;
        if (i5 != 0) {
            if (i5 == 1) {
                sendPrivacyUpdateRequest = (SendPrivacyUpdateRequest) c185542.L$0;
                ResultKt.m150695b(objInvoke);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse privacyUpdateResponse = ((UniversalResponseOuterClass.UniversalResponse) objInvoke).getPayload().getPrivacyUpdateResponse();
            Intrinsics.m151743i(privacyUpdateResponse, "response.payload.privacyUpdateResponse");
            return privacyUpdateResponse;
        }
        ResultKt.m150695b(objInvoke);
        GetPrivacyUpdateRequest getPrivacyUpdateRequest = this.getPrivacyUpdateRequest;
        c185542.L$0 = this;
        c185542.label = 1;
        objInvoke = getPrivacyUpdateRequest.invoke(i3, byteString, c185542);
        if (objInvoke == objF) {
            return objF;
        }
        sendPrivacyUpdateRequest = this;
        RequestPolicy requestPolicyInvoke = sendPrivacyUpdateRequest.getRequestPolicy.invoke();
        GatewayClient gatewayClient = sendPrivacyUpdateRequest.gatewayClient;
        OperationType operationType = OperationType.PRIVACY_UPDATE;
        c185542.L$0 = null;
        c185542.label = 2;
        objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) objInvoke, requestPolicyInvoke, operationType, c185542, 1, null);
        if (objInvoke == objF) {
            return objF;
        }
        PrivacyUpdateResponseOuterClass.PrivacyUpdateResponse privacyUpdateResponse2 = ((UniversalResponseOuterClass.UniversalResponse) objInvoke).getPayload().getPrivacyUpdateResponse();
        Intrinsics.m151743i(privacyUpdateResponse2, "response.payload.privacyUpdateResponse");
        return privacyUpdateResponse2;
    }
}
