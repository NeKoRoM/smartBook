package com.unity3d.ads.core.domain;

import com.google.protobuf.DescriptorProtos;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import gatewayprotocol.p375v1.UniversalResponseOuterClass;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\fH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidTriggerInitializationCompletedRequest;", "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;", "getInitializationCompletedRequest", "Lcom/unity3d/ads/core/domain/GetInitializationCompletedRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "(Lcom/unity3d/ads/core/domain/GetInitializationCompletedRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidTriggerInitializationCompletedRequest implements TriggerInitializationCompletedRequest {

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetInitializationCompletedRequest getInitializationCompletedRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest$invoke$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest", m151441f = "AndroidTriggerInitializationCompletedRequest.kt", m151442l = {32, DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "invoke")
    static final class C185281 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185281(Continuation<? super C185281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTriggerInitializationCompletedRequest.this.invoke(this);
        }
    }

    public AndroidTriggerInitializationCompletedRequest(@NotNull GetInitializationCompletedRequest getInitializationCompletedRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull GatewayClient gatewayClient, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        Intrinsics.m151744j(getInitializationCompletedRequest, "getInitializationCompletedRequest");
        Intrinsics.m151744j(getRequestPolicy, "getRequestPolicy");
        Intrinsics.m151744j(gatewayClient, "gatewayClient");
        Intrinsics.m151744j(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getInitializationCompletedRequest = getInitializationCompletedRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7 A[Catch: Exception -> 0x010f, TRY_LEAVE, TryCatch #1 {Exception -> 0x010f, blocks: (B:36:0x00bf, B:38:0x00c7), top: B:56:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0148  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest
    @Nullable
    public Object invoke(@NotNull Continuation<? super Unit> continuation) {
        C185281 c185281;
        long jM158198a;
        Object obj;
        Object obj2;
        long j3;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest2;
        long j4;
        AndroidTriggerInitializationCompletedRequest androidTriggerInitializationCompletedRequest3;
        long j5;
        String message;
        UniversalResponseOuterClass.UniversalResponse universalResponse;
        if (continuation instanceof C185281) {
            c185281 = (C185281) continuation;
            int i3 = c185281.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185281.label = i3 - Integer.MIN_VALUE;
            } else {
                c185281 = new C185281(continuation);
            }
        } else {
            c185281 = new C185281(continuation);
        }
        C185281 c185282 = c185281;
        Object objInvoke = c185282.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185282.label;
        if (i4 != 0) {
            if (i4 == 1) {
                jM158198a = c185282.J$0;
                androidTriggerInitializationCompletedRequest2 = (AndroidTriggerInitializationCompletedRequest) c185282.L$0;
                try {
                    ResultKt.m150695b(objInvoke);
                    j4 = jM158198a;
                    try {
                        UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        RequestPolicy requestPolicyInvoke = androidTriggerInitializationCompletedRequest2.getRequestPolicy.invoke();
                        GatewayClient gatewayClient = androidTriggerInitializationCompletedRequest2.gatewayClient;
                        OperationType operationType = OperationType.INITIALIZATION_COMPLETED;
                        c185282.L$0 = androidTriggerInitializationCompletedRequest2;
                        c185282.J$0 = j4;
                        c185282.label = 2;
                        androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                        j5 = j4;
                        obj = "operation";
                        obj2 = "reason";
                        try {
                            objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, c185282, 1, null);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                            j3 = j5;
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                            if (universalResponse.hasError()) {
                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialize_completed_task_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3))), MapsKt.m151210o(TuplesKt.m150704a(obj, OperationType.INITIALIZATION_COMPLETED.toString()), TuplesKt.m150704a(obj2, "gateway"), TuplesKt.m150704a("reason_debug", universalResponse.getError().getErrorText())), null, null, 24, null);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                            j3 = j5;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                        j5 = j4;
                        obj = "operation";
                        obj2 = "reason";
                    }
                } catch (Exception e5) {
                    e = e5;
                    j3 = jM158198a;
                    androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest2;
                    obj = "operation";
                    obj2 = "reason";
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = c185282.J$0;
                androidTriggerInitializationCompletedRequest = (AndroidTriggerInitializationCompletedRequest) c185282.L$0;
                try {
                    ResultKt.m150695b(objInvoke);
                    obj = "operation";
                    obj2 = "reason";
                    try {
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                        if (universalResponse.hasError()) {
                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialize_completed_task_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3))), MapsKt.m151210o(TuplesKt.m150704a(obj, OperationType.INITIALIZATION_COMPLETED.toString()), TuplesKt.m150704a(obj2, "gateway"), TuplesKt.m150704a("reason_debug", universalResponse.getError().getErrorText())), null, null, 24, null);
                        }
                    } catch (Exception e6) {
                        e = e6;
                        SendDiagnosticEvent sendDiagnosticEvent = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
                        Double dM151435c = Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3)));
                        Pair pairM150704a = TuplesKt.m150704a(obj, OperationType.INITIALIZATION_COMPLETED.toString());
                        Pair pairM150704a2 = TuplesKt.m150704a(obj2, "uncaught_exception");
                        message = e.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialize_completed_task_failure_time", dM151435c, MapsKt.m151210o(pairM150704a, pairM150704a2, TuplesKt.m150704a("reason_debug", message)), null, null, 24, null);
                    }
                } catch (Exception e7) {
                    e = e7;
                    obj = "operation";
                    obj2 = "reason";
                }
            }
            obj = "operation";
            obj2 = "reason";
            SendDiagnosticEvent sendDiagnosticEvent2 = androidTriggerInitializationCompletedRequest.sendDiagnosticEvent;
            Double dM151435c2 = Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3)));
            Pair pairM150704a3 = TuplesKt.m150704a(obj, OperationType.INITIALIZATION_COMPLETED.toString());
            Pair pairM150704a4 = TuplesKt.m150704a(obj2, "uncaught_exception");
            message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, "native_initialize_completed_task_failure_time", dM151435c2, MapsKt.m151210o(pairM150704a3, pairM150704a4, TuplesKt.m150704a("reason_debug", message)), null, null, 24, null);
        } else {
            ResultKt.m150695b(objInvoke);
            jM158198a = TimeSource.Monotonic.f180624a.m158198a();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialization_completed_started", null, null, null, null, 30, null);
            try {
                GetInitializationCompletedRequest getInitializationCompletedRequest = this.getInitializationCompletedRequest;
                c185282.L$0 = this;
                c185282.J$0 = jM158198a;
                c185282.label = 1;
                objInvoke = getInitializationCompletedRequest.invoke(c185282);
                if (objInvoke == objF) {
                    return objF;
                }
                androidTriggerInitializationCompletedRequest2 = this;
                j4 = jM158198a;
                UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                RequestPolicy requestPolicyInvoke2 = androidTriggerInitializationCompletedRequest2.getRequestPolicy.invoke();
                GatewayClient gatewayClient2 = androidTriggerInitializationCompletedRequest2.gatewayClient;
                OperationType operationType2 = OperationType.INITIALIZATION_COMPLETED;
                c185282.L$0 = androidTriggerInitializationCompletedRequest2;
                c185282.J$0 = j4;
                c185282.label = 2;
                androidTriggerInitializationCompletedRequest3 = androidTriggerInitializationCompletedRequest2;
                j5 = j4;
                obj = "operation";
                obj2 = "reason";
                objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, c185282, 1, null);
                if (objInvoke == objF) {
                    return objF;
                }
                androidTriggerInitializationCompletedRequest = androidTriggerInitializationCompletedRequest3;
                j3 = j5;
                universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                if (universalResponse.hasError()) {
                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialize_completed_task_failure_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3))), MapsKt.m151210o(TuplesKt.m150704a(obj, OperationType.INITIALIZATION_COMPLETED.toString()), TuplesKt.m150704a(obj2, "gateway"), TuplesKt.m150704a("reason_debug", universalResponse.getError().getErrorText())), null, null, 24, null);
                }
            } catch (Exception e8) {
                e = e8;
                obj = "operation";
                obj2 = "reason";
                j3 = jM158198a;
                androidTriggerInitializationCompletedRequest = this;
            }
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(androidTriggerInitializationCompletedRequest.sendDiagnosticEvent, "native_initialize_completed_task_success_time", Boxing.m151435c(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m158199b(j3))), null, null, null, 28, null);
        return Unit.f175455a;
    }
}
