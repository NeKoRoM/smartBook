package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1", m151441f = "SdkBidderTokenLoader.kt", m151442l = {108, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT, 86}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class qn1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: b */
    C22874z4 f157358b;

    /* JADX INFO: renamed from: c */
    EnumC22809y4 f157359c;

    /* JADX INFO: renamed from: d */
    rn1 f157360d;

    /* JADX INFO: renamed from: e */
    C21279aj f157361e;

    /* JADX INFO: renamed from: f */
    Object f157362f;

    /* JADX INFO: renamed from: g */
    int f157363g;

    /* JADX INFO: renamed from: h */
    private /* synthetic */ Object f157364h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ rn1 f157365i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ C21279aj f157366j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ InterfaceC22204oq f157367k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$a */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$1", m151441f = "SdkBidderTokenLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C22327a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC22204oq f157368b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f157369c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22327a(InterfaceC22204oq interfaceC22204oq, String str, Continuation<? super C22327a> continuation) {
            super(2, continuation);
            this.f157368b = interfaceC22204oq;
            this.f157369c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C22327a(this.f157368b, this.f157369c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new C22327a(this.f157368b, this.f157369c, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            this.f157368b.onBidderTokenLoaded(this.f157369c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$2", m151441f = "SdkBidderTokenLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C22328b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC22204oq f157370b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22328b(InterfaceC22204oq interfaceC22204oq, Continuation<? super C22328b> continuation) {
            super(2, continuation);
            this.f157370b = interfaceC22204oq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C22328b(this.f157370b, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new C22328b(this.f157370b, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            this.f157370b.mo139522a();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$c */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$bidderToken$1$stubReason$1$1", m151441f = "SdkBidderTokenLoader.kt", m151442l = {61}, m151443m = "invokeSuspend")
    static final class C22329c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f157371b;

        C22329c(Continuation<? super C22329c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C22329c(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new C22329c((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157371b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f157371b = 1;
                if (DelayKt.m158438b(2000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$d */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$bidderToken$1$stubReason$1$2", m151441f = "SdkBidderTokenLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C22330d extends SuspendLambda implements Function1<Continuation<? super sn1>, Object> {
        C22330d(Continuation<? super C22330d> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new C22330d(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            new C22330d((Continuation) obj);
            Unit unit = Unit.f175455a;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(unit);
            return sn1.f158404d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            return sn1.f158404d;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$e */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$bidderToken$1$stubReason$1$3", m151441f = "SdkBidderTokenLoader.kt", m151442l = {67}, m151443m = "invokeSuspend")
    static final class C22331e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b */
        int f157372b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ rn1 f157373c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22331e(rn1 rn1Var, Continuation<? super C22331e> continuation) {
            super(2, continuation);
            this.f157373c = rn1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C22331e(this.f157373c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new C22331e(this.f157373c, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157372b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                dp1 dp1Var = this.f157373c.f157850e;
                this.f157372b = 1;
                obj = dp1Var.m135528a(this);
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

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qn1$f */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.bidder.SdkBidderTokenLoader$loadBidderToken$1$bidderToken$1$stubReason$1$4", m151441f = "SdkBidderTokenLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C22332f extends SuspendLambda implements Function2<Boolean, Continuation<? super sn1>, Object> {

        /* JADX INFO: renamed from: b */
        /* synthetic */ boolean f157374b;

        C22332f(Continuation<? super C22332f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C22332f c22332f = new C22332f(continuation);
            c22332f.f157374b = ((Boolean) obj).booleanValue();
            return c22332f;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            C22332f c22332f = new C22332f((Continuation) obj2);
            c22332f.f157374b = bool.booleanValue();
            return c22332f.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            boolean z2 = this.f157374b;
            sn1 sn1Var = sn1.f158403c;
            if (z2) {
                return null;
            }
            return sn1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    qn1(rn1 rn1Var, C21279aj c21279aj, InterfaceC22204oq interfaceC22204oq, Continuation<? super qn1> continuation) {
        super(2, continuation);
        this.f157365i = rn1Var;
        this.f157366j = c21279aj;
        this.f157367k = interfaceC22204oq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        qn1 qn1Var = new qn1(this.f157365i, this.f157366j, this.f157367k, continuation);
        qn1Var.f157364h = obj;
        return qn1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((qn1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C22874z4 c22874z4;
        EnumC22809y4 adLoadingPhaseType;
        C21279aj c21279aj;
        Object objM159643D;
        rn1 rn1Var;
        C21279aj c21279aj2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f157363g;
        if (i3 != 0) {
            if (i3 == 1) {
                C21279aj c21279aj3 = this.f157361e;
                rn1Var = this.f157360d;
                EnumC22809y4 enumC22809y4 = this.f157359c;
                C22874z4 c22874z5 = this.f157358b;
                ResultKt.m150695b(obj);
                c21279aj2 = c21279aj3;
                adLoadingPhaseType = enumC22809y4;
                c22874z4 = c22874z5;
                objM159643D = obj;
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f157365i.f157851f.m136854a(hm0.f153260b, this.f157365i);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f157364h;
        this.f157365i.f157851f.m136855b(hm0.f153260b, this.f157365i);
        c22874z4 = this.f157365i.f157847b;
        adLoadingPhaseType = EnumC22809y4.f161275v;
        rn1 rn1Var2 = this.f157365i;
        C21279aj c21279aj4 = this.f157366j;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f157364h = coroutineScope;
        this.f157358b = c22874z4;
        this.f157359c = adLoadingPhaseType;
        this.f157360d = rn1Var2;
        this.f157361e = c21279aj4;
        this.f157363g = 1;
        SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(this);
        try {
            c21279aj = c21279aj4;
            try {
                selectBuilderImpl.mo159640a(BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C22329c(null), 3, null).mo148627W(), new C22330d(null));
                selectBuilderImpl.mo159641g(BuildersKt__Builders_commonKt.m158292b(coroutineScope, null, null, new C22331e(rn1Var2, null), 3, null).mo158359l0(), new C22332f(null));
            } catch (Throwable th) {
                th = th;
                selectBuilderImpl.m159644E(th);
            }
        } catch (Throwable th2) {
            th = th2;
            c21279aj = c21279aj4;
        }
        objM159643D = selectBuilderImpl.m159643D();
        if (objM159643D == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(this);
        }
        if (objM159643D == objF) {
            return objF;
        }
        rn1Var = rn1Var2;
        c21279aj2 = c21279aj;
        String strM139847a = rn1Var.f157852g.m139847a(rn1Var.f157846a, rn1Var.f157849d, rn1Var.f157848c.m134686c(), c21279aj2, (sn1) objM159643D);
        c22874z4.m143497a(adLoadingPhaseType);
        if (strM139847a != null) {
            this.f157365i.f157853h.m137382b(this.f157366j);
            CoroutineContext coroutineContext = this.f157365i.f157855j;
            C22327a c22327a = new C22327a(this.f157367k, strM139847a, null);
            this.f157364h = null;
            this.f157358b = null;
            this.f157359c = null;
            this.f157360d = null;
            this.f157361e = null;
            this.f157363g = 2;
            if (BuildersKt.m158288g(coroutineContext, c22327a, this) == objF) {
                return objF;
            }
        } else {
            this.f157365i.f157853h.m137381a(this.f157366j);
            CoroutineContext coroutineContext2 = this.f157365i.f157855j;
            C22328b c22328b = new C22328b(this.f157367k, null);
            this.f157364h = null;
            this.f157358b = null;
            this.f157359c = null;
            this.f157360d = null;
            this.f157361e = null;
            this.f157363g = 3;
            if (BuildersKt.m158288g(coroutineContext2, c22328b, this) == objF) {
                return objF;
            }
        }
        this.f157365i.f157851f.m136854a(hm0.f153260b, this.f157365i);
        return Unit.f175455a;
    }
}
