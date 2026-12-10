package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.BiddingSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ai */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.BaseAdLoadController$loadBiddingData$1", m151441f = "BaseAdLoadController.kt", m151442l = {182, 183}, m151443m = "invokeSuspend")
final class C21278ai extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: b */
    C21645g3 f149947b;

    /* JADX INFO: renamed from: c */
    int f149948c;

    /* JADX INFO: renamed from: d */
    private /* synthetic */ Object f149949d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ AbstractC21342bi<Object> f149950e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ g12 f149951f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ BiddingSettings f149952g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ai$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.BaseAdLoadController$loadBiddingData$1$headerBiddingData$1", m151441f = "BaseAdLoadController.kt", m151442l = {179}, m151443m = "invokeSuspend")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: b */
        int f149953b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC21342bi<Object> f149954c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ BiddingSettings f149955d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC21342bi<Object> abstractC21342bi, BiddingSettings biddingSettings, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f149954c = abstractC21342bi;
            this.f149955d = biddingSettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f149954c, this.f149955d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new a(this.f149954c, this.f149955d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f149953b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                jb0 jb0Var = ((AbstractC21342bi) this.f149954c).f150413l;
                Context contextM134474j = this.f149954c.m134474j();
                BiddingSettings biddingSettings = this.f149955d;
                this.f149953b = 1;
                obj = jb0Var.m137722a(contextM134474j, biddingSettings, this);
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

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ai$b */
    @DebugMetadata(m151440c = "com.monetization.ads.base.BaseAdLoadController$loadBiddingData$1$prefetchedMediationData$1", m151441f = "BaseAdLoadController.kt", m151442l = {176}, m151443m = "invokeSuspend")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: b */
        int f149956b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC21342bi<Object> f149957c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ BiddingSettings f149958d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC21342bi<Object> abstractC21342bi, BiddingSettings biddingSettings, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f149957c = abstractC21342bi;
            this.f149958d = biddingSettings;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f149957c, this.f149958d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new b(this.f149957c, this.f149958d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f149956b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                fe1 fe1Var = ((AbstractC21342bi) this.f149957c).f150414m;
                Context contextM134474j = this.f149957c.m134474j();
                BiddingSettings biddingSettings = this.f149958d;
                this.f149956b = 1;
                obj = fe1Var.m136145a(contextM134474j, biddingSettings, this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C21278ai(AbstractC21342bi<Object> abstractC21342bi, g12 g12Var, BiddingSettings biddingSettings, Continuation<? super C21278ai> continuation) {
        super(2, continuation);
        this.f149950e = abstractC21342bi;
        this.f149951f = g12Var;
        this.f149952g = biddingSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        C21278ai c21278ai = new C21278ai(this.f149950e, this.f149951f, this.f149952g, continuation);
        c21278ai.f149949d = obj;
        return c21278ai;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C21278ai) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Deferred deferred;
        C21645g3 c21645g3;
        C21645g3 c21645g4;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f149948c;
        if (i3 != 0) {
            if (i3 == 1) {
                c21645g3 = this.f149947b;
                deferred = (Deferred) this.f149949d;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c21645g4 = (C21645g3) this.f149949d;
                ResultKt.m150695b(obj);
            }
            c21645g4.m136561e((String) obj);
            this.f149950e.m134472h().m143497a(EnumC22809y4.f161261h);
            this.f149950e.m134457a(this.f149951f);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f149949d;
        Deferred deferredM158292b = BuildersKt__Builders_commonKt.m158292b(coroutineScope, null, null, new b(this.f149950e, this.f149952g, null), 3, null);
        Deferred deferredM158292b2 = BuildersKt__Builders_commonKt.m158292b(coroutineScope, null, null, new a(this.f149950e, this.f149952g, null), 3, null);
        C21645g3 c21645g3M134469e = this.f149950e.m134469e();
        this.f149949d = deferredM158292b;
        this.f149947b = c21645g3M134469e;
        this.f149948c = 1;
        obj = deferredM158292b2.mo158357d(this);
        if (obj == objF) {
            return objF;
        }
        deferred = deferredM158292b;
        c21645g3 = c21645g3M134469e;
        c21645g3.m136559d((String) obj);
        C21645g3 c21645g3M134469e2 = this.f149950e.m134469e();
        this.f149949d = c21645g3M134469e2;
        this.f149947b = null;
        this.f149948c = 2;
        Object objMo158357d = deferred.mo158357d(this);
        if (objMo158357d == objF) {
            return objF;
        }
        c21645g4 = c21645g3M134469e2;
        obj = objMo158357d;
        c21645g4.m136561e((String) obj);
        this.f149950e.m134472h().m143497a(EnumC22809y4.f161261h);
        this.f149950e.m134457a(this.f149951f);
        return Unit.f175455a;
    }
}
