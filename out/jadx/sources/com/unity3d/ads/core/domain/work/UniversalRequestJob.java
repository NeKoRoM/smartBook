package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.core.p349di.IServiceComponent;
import com.unity3d.services.core.p349di.IServiceProvider;
import gatewayprotocol.p375v1.UniversalRequestOuterClass;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u001b\u001a\u00020\u001cH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001dR\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/work/UniversalRequestJob;", "Landroidx/work/CoroutineWorker;", "Lcom/unity3d/services/core/di/IServiceComponent;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "requestPolicy", "Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "getRequestPolicy", "()Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "setRequestPolicy", "(Lcom/unity3d/ads/gatewayclient/RequestPolicy;)V", "universalRequestDataSource", "Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "getUniversalRequestDataSource", "()Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "universalRequestDataSource$delegate", "Lkotlin/Lazy;", "universalRequestEventSender", "Lcom/unity3d/ads/core/domain/events/UniversalRequestEventSender;", "getUniversalRequestEventSender", "()Lcom/unity3d/ads/core/domain/events/UniversalRequestEventSender;", "universalRequestEventSender$delegate", "getWorkerParams", "()Landroidx/work/WorkerParameters;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class UniversalRequestJob extends CoroutineWorker implements IServiceComponent {
    public RequestPolicy requestPolicy;

    /* JADX INFO: renamed from: universalRequestDataSource$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy universalRequestDataSource;

    /* JADX INFO: renamed from: universalRequestEventSender$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy universalRequestEventSender;

    @NotNull
    private final WorkerParameters workerParams;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.work.UniversalRequestJob$doWork$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.work.UniversalRequestJob", m151441f = "UniversalRequestJob.kt", m151442l = {25, Service.MONITORING_FIELD_NUMBER, DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER}, m151443m = "doWork$suspendImpl")
    static final class C186111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C186111(Continuation<? super C186111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UniversalRequestJob.doWork$suspendImpl(UniversalRequestJob.this, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalRequestJob(@NotNull Context context, @NotNull WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(workerParams, "workerParams");
        this.workerParams = workerParams;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        this.universalRequestEventSender = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<UniversalRequestEventSender>() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final UniversalRequestEventSender invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(UniversalRequestEventSender.class));
            }
        });
        this.universalRequestDataSource = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<UniversalRequestDataSource>() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final UniversalRequestDataSource invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, Reflection.m151767b(UniversalRequestDataSource.class));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource] */
    static /* synthetic */ Object doWork$suspendImpl(UniversalRequestJob universalRequestJob, Continuation<? super ListenableWorker.Result> continuation) throws InvalidProtocolBufferException {
        C186111 c186111;
        Object objM150685b;
        ?? r8;
        ?? r2;
        ?? universalRequestDataSource;
        ?? r3;
        String str;
        if (continuation instanceof C186111) {
            c186111 = (C186111) continuation;
            int i3 = c186111.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c186111.label = i3 - Integer.MIN_VALUE;
            } else {
                c186111 = new C186111(continuation);
            }
        } else {
            c186111 = new C186111(continuation);
        }
        Object obj = c186111.result;
        Object objF = IntrinsicsKt.m151432f();
        ?? r4 = c186111.label;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    String str2 = (String) c186111.L$1;
                    UniversalRequestJob universalRequestJob2 = (UniversalRequestJob) c186111.L$0;
                    ResultKt.m150695b(obj);
                    r3 = universalRequestJob2;
                    str = str2;
                } else if (r4 == 2) {
                    String str3 = (String) c186111.L$1;
                    UniversalRequestJob universalRequestJob3 = (UniversalRequestJob) c186111.L$0;
                    ResultKt.m150695b(obj);
                    r4 = universalRequestJob3;
                    universalRequestJob = str3;
                    objM150685b = Result.m150685b(Unit.f175455a);
                    r2 = r4;
                    r8 = universalRequestJob;
                    if (Result.m150691i(objM150685b)) {
                        ListenableWorker.Result resultM41899c = ListenableWorker.Result.m41899c();
                        Intrinsics.m151743i(resultM41899c, "{\n            Result.retry()\n        }");
                        return resultM41899c;
                    }
                    universalRequestDataSource = r2.getUniversalRequestDataSource();
                    c186111.L$0 = null;
                    c186111.L$1 = null;
                    c186111.label = 3;
                    if (universalRequestDataSource.remove(r8, c186111) == objF) {
                        return objF;
                    }
                } else {
                    if (r4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                ListenableWorker.Result resultM41900d = ListenableWorker.Result.m41900d();
                Intrinsics.m151743i(resultM41900d, "{\n            universalR…esult.success()\n        }");
                return resultM41900d;
            }
            ResultKt.m150695b(obj);
            String strM41878k = ((UniversalRequestJob) universalRequestJob).workerParams.m41970d().m41878k(UniversalRequestWorkerData.KEY_UNIVERSAL_REQUEST_ID);
            if (strM41878k == null) {
                ListenableWorker.Result resultM41900d2 = ListenableWorker.Result.m41900d();
                Intrinsics.m151743i(resultM41900d2, "success()");
                return resultM41900d2;
            }
            UniversalRequestDataSource universalRequestDataSource2 = universalRequestJob.getUniversalRequestDataSource();
            c186111.L$0 = universalRequestJob;
            c186111.L$1 = strM41878k;
            c186111.label = 1;
            Object obj2 = universalRequestDataSource2.get(c186111);
            if (obj2 == objF) {
                return objF;
            }
            r3 = universalRequestJob;
            str = strM41878k;
            obj = obj2;
            UniversalRequestOuterClass.UniversalRequest universalRequest = UniversalRequestOuterClass.UniversalRequest.parseFrom(((UniversalRequestStoreOuterClass.UniversalRequestStore) obj).getUniversalRequestMapOrThrow(str));
            Result.Companion companion = Result.INSTANCE;
            UniversalRequestEventSender universalRequestEventSender = r3.getUniversalRequestEventSender();
            Intrinsics.m151743i(universalRequest, "universalRequest");
            RequestPolicy requestPolicy = r3.getRequestPolicy();
            c186111.L$0 = r3;
            c186111.L$1 = str;
            c186111.label = 2;
            r4 = r3;
            universalRequestJob = str;
            if (universalRequestEventSender.invoke(universalRequest, requestPolicy, c186111) == objF) {
                return objF;
            }
            objM150685b = Result.m150685b(Unit.f175455a);
            r2 = r4;
            r8 = universalRequestJob;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
            r2 = r4;
            r8 = universalRequestJob;
        }
        if (Result.m150691i(objM150685b)) {
            ListenableWorker.Result resultM41899c2 = ListenableWorker.Result.m41899c();
            Intrinsics.m151743i(resultM41899c2, "{\n            Result.retry()\n        }");
            return resultM41899c2;
        }
        universalRequestDataSource = r2.getUniversalRequestDataSource();
        c186111.L$0 = null;
        c186111.L$1 = null;
        c186111.label = 3;
        if (universalRequestDataSource.remove(r8, c186111) == objF) {
            return objF;
        }
        ListenableWorker.Result resultM41900d3 = ListenableWorker.Result.m41900d();
        Intrinsics.m151743i(resultM41900d3, "{\n            universalR…esult.success()\n        }");
        return resultM41900d3;
    }

    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull Continuation<? super ListenableWorker.Result> continuation) {
        return doWork$suspendImpl(this, continuation);
    }

    @NotNull
    public final RequestPolicy getRequestPolicy() {
        RequestPolicy requestPolicy = this.requestPolicy;
        if (requestPolicy != null) {
            return requestPolicy;
        }
        Intrinsics.m151734B("requestPolicy");
        return null;
    }

    @Override // com.unity3d.services.core.p349di.IServiceComponent
    @NotNull
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @NotNull
    public final UniversalRequestDataSource getUniversalRequestDataSource() {
        return (UniversalRequestDataSource) this.universalRequestDataSource.getValue();
    }

    @NotNull
    public final UniversalRequestEventSender getUniversalRequestEventSender() {
        return (UniversalRequestEventSender) this.universalRequestEventSender.getValue();
    }

    @NotNull
    protected final WorkerParameters getWorkerParams() {
        return this.workerParams;
    }

    public final void setRequestPolicy(@NotNull RequestPolicy requestPolicy) {
        Intrinsics.m151744j(requestPolicy, "<set-?>");
        this.requestPolicy = requestPolicy;
    }
}
