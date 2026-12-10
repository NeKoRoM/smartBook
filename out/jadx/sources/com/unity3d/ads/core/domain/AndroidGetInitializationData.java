package com.unity3d.ads.core.domain;

import gatewayprotocol.p375v1.InitializationDataKt;
import gatewayprotocol.p375v1.InitializationDataOuterClass;
import gatewayprotocol.p375v1.InitializationRequestOuterClass;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetInitializationData;", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "getInitializeRequestPayload", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "getUniversalRequestSharedData", "Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;", "(Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;)V", "invoke", "Lgatewayprotocol/v1/InitializationDataOuterClass$InitializationData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidGetInitializationData implements GetInitializationData {

    @NotNull
    private final GetInitializationRequestPayload getInitializeRequestPayload;

    @NotNull
    private final GetUniversalRequestSharedData getUniversalRequestSharedData;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationData$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.AndroidGetInitializationData", m151441f = "AndroidGetInitializationData.kt", m151442l = {10, 11}, m151443m = "invoke")
    static final class C185051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C185051(Continuation<? super C185051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetInitializationData.this.invoke(this);
        }
    }

    public AndroidGetInitializationData(@NotNull GetInitializationRequestPayload getInitializeRequestPayload, @NotNull GetUniversalRequestSharedData getUniversalRequestSharedData) {
        Intrinsics.m151744j(getInitializeRequestPayload, "getInitializeRequestPayload");
        Intrinsics.m151744j(getUniversalRequestSharedData, "getUniversalRequestSharedData");
        this.getInitializeRequestPayload = getInitializeRequestPayload;
        this.getUniversalRequestSharedData = getUniversalRequestSharedData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetInitializationData
    @Nullable
    public Object invoke(@NotNull Continuation<? super InitializationDataOuterClass.InitializationData> continuation) {
        C185051 c185051;
        InitializationDataKt.Dsl dsl_create;
        AndroidGetInitializationData androidGetInitializationData;
        InitializationDataKt.Dsl dsl;
        InitializationDataKt.Dsl dsl2;
        InitializationDataKt.Dsl dsl3;
        InitializationDataKt.Dsl dsl4;
        if (continuation instanceof C185051) {
            c185051 = (C185051) continuation;
            int i3 = c185051.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185051.label = i3 - Integer.MIN_VALUE;
            } else {
                c185051 = new C185051(continuation);
            }
        } else {
            c185051 = new C185051(continuation);
        }
        Object objInvoke = c185051.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185051.label;
        if (i4 != 0) {
            if (i4 == 1) {
                InitializationDataKt.Dsl dsl5 = (InitializationDataKt.Dsl) c185051.L$3;
                dsl = (InitializationDataKt.Dsl) c185051.L$2;
                InitializationDataKt.Dsl dsl6 = (InitializationDataKt.Dsl) c185051.L$1;
                androidGetInitializationData = (AndroidGetInitializationData) c185051.L$0;
                ResultKt.m150695b(objInvoke);
                dsl2 = dsl5;
                dsl_create = dsl6;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dsl4 = (InitializationDataKt.Dsl) c185051.L$1;
                dsl3 = (InitializationDataKt.Dsl) c185051.L$0;
                ResultKt.m150695b(objInvoke);
            }
            dsl4.setSharedData((UniversalRequestOuterClass.UniversalRequest.SharedData) objInvoke);
            return dsl3._build();
        }
        ResultKt.m150695b(objInvoke);
        InitializationDataKt.Dsl.Companion companion = InitializationDataKt.Dsl.INSTANCE;
        InitializationDataOuterClass.InitializationData.Builder builderNewBuilder = InitializationDataOuterClass.InitializationData.newBuilder();
        Intrinsics.m151743i(builderNewBuilder, "newBuilder()");
        dsl_create = companion._create(builderNewBuilder);
        GetInitializationRequestPayload getInitializationRequestPayload = this.getInitializeRequestPayload;
        c185051.L$0 = this;
        c185051.L$1 = dsl_create;
        c185051.L$2 = dsl_create;
        c185051.L$3 = dsl_create;
        c185051.label = 1;
        objInvoke = getInitializationRequestPayload.invoke(c185051);
        if (objInvoke == objF) {
            return objF;
        }
        androidGetInitializationData = this;
        dsl = dsl_create;
        dsl2 = dsl;
        dsl2.setInitializationRequest((InitializationRequestOuterClass.InitializationRequest) objInvoke);
        GetUniversalRequestSharedData getUniversalRequestSharedData = androidGetInitializationData.getUniversalRequestSharedData;
        c185051.L$0 = dsl_create;
        c185051.L$1 = dsl;
        c185051.L$2 = null;
        c185051.L$3 = null;
        c185051.label = 2;
        objInvoke = getUniversalRequestSharedData.invoke(c185051);
        if (objInvoke == objF) {
            return objF;
        }
        dsl3 = dsl_create;
        dsl4 = dsl;
        dsl4.setSharedData((UniversalRequestOuterClass.UniversalRequest.SharedData) objInvoke);
        return dsl3._build();
    }
}
