package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.monetization.ads.base.model.MediationNetwork;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class q71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final su0 f157143a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final CoroutineContext f157144b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CoroutineContext f157145c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Object f157146d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q71$a */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.bidding.NetworksHeaderBiddingDataLoader$loadNetworksBiddingData$2", m151441f = "NetworksHeaderBiddingDataLoader.kt", m151442l = {36}, m151443m = "invokeSuspend")
    static final class C22297a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONArray>, Object> {

        /* JADX INFO: renamed from: b */
        int f157147b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f157149d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ms1 f157150e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List<MediationNetwork> f157151f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22297a(Context context, ms1 ms1Var, List<MediationNetwork> list, Continuation<? super C22297a> continuation) {
            super(2, continuation);
            this.f157149d = context;
            this.f157150e = ms1Var;
            this.f157151f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return q71.this.new C22297a(this.f157149d, this.f157150e, this.f157151f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22297a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157147b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                q71 q71Var = q71.this;
                Context context = this.f157149d;
                ms1 ms1Var = this.f157150e;
                List<MediationNetwork> list = this.f157151f;
                this.f157147b = 1;
                obj = q71Var.m139985b(context, ms1Var, list, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q71$b */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.bidding.NetworksHeaderBiddingDataLoader$loadNetworksBiddingDataInternal$3", m151441f = "NetworksHeaderBiddingDataLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C22298b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONArray>, Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CountDownLatch f157153c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList<JSONObject> f157154d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C21346bj f157155e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22298b(CountDownLatch countDownLatch, ArrayList<JSONObject> arrayList, C21346bj c21346bj, Continuation<? super C22298b> continuation) {
            super(2, continuation);
            this.f157153c = countDownLatch;
            this.f157154d = arrayList;
            this.f157155e = c21346bj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return q71.this.new C22298b(this.f157153c, this.f157154d, this.f157155e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22298b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            return q71.m139983a(q71.this, this.f157153c, this.f157154d, this.f157155e);
        }
    }

    public /* synthetic */ q71(mt0 mt0Var) {
        this(mt0Var, new su0(mt0Var), Dispatchers.m158455c().mo158676G0(), wn0.m142470b());
    }

    public q71(@NotNull mt0 mediatedAdapterReporter, @NotNull su0 mediationNetworkBiddingDataLoader, @NotNull CoroutineContext mainThreadContext, @NotNull CoroutineContext loadingContext) {
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediationNetworkBiddingDataLoader, "mediationNetworkBiddingDataLoader");
        Intrinsics.m151744j(mainThreadContext, "mainThreadContext");
        Intrinsics.m151744j(loadingContext, "loadingContext");
        this.f157143a = mediationNetworkBiddingDataLoader;
        this.f157144b = mainThreadContext;
        this.f157145c = loadingContext;
        this.f157146d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static final JSONArray m139983a(q71 q71Var, CountDownLatch countDownLatch, ArrayList arrayList, C21346bj c21346bj) {
        JSONArray jSONArray;
        q71Var.getClass();
        try {
            if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                dl0.m135497b(new Object[0]);
            }
            c21346bj.m134497b();
            synchronized (q71Var.f157146d) {
                jSONArray = new JSONArray((Collection) arrayList);
            }
            return jSONArray;
        } catch (InterruptedException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139984a(q71 this$0, CountDownLatch resultsCollectingLatch, ArrayList networksBiddingDataList, JSONObject jSONObject) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(resultsCollectingLatch, "$resultsCollectingLatch");
        Intrinsics.m151744j(networksBiddingDataList, "$networksBiddingDataList");
        if (jSONObject != null) {
            synchronized (this$0.f157146d) {
                networksBiddingDataList.add(jSONObject);
            }
        }
        resultsCollectingLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: b */
    public final Object m139985b(Context context, ms1 ms1Var, List<MediationNetwork> list, Continuation<? super JSONArray> continuation) {
        final ArrayList arrayList = new ArrayList(list.size());
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        C21346bj c21346bj = new C21346bj();
        Iterator<MediationNetwork> it = list.iterator();
        while (it.hasNext()) {
            this.f157143a.m140876a(context, ms1Var, it.next(), c21346bj, new su0.InterfaceC22464a() { // from class: com.yandex.mobile.ads.impl.tr2
                @Override // com.yandex.mobile.ads.impl.su0.InterfaceC22464a
                /* JADX INFO: renamed from: a */
                public final void mo140877a(JSONObject jSONObject) {
                    q71.m139984a(this.f158918a, countDownLatch, arrayList, jSONObject);
                }
            });
        }
        return BuildersKt.m158288g(this.f157145c, new C22298b(countDownLatch, arrayList, c21346bj, null), continuation);
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m139987a(@NotNull Context context, @Nullable ms1 ms1Var, @NotNull List<MediationNetwork> list, @NotNull Continuation<? super JSONArray> continuation) {
        return BuildersKt.m158288g(this.f157144b, new C22297a(context, ms1Var, list, null), continuation);
    }
}
