package com.yandex.mobile.ads.impl;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "com.monetization.ads.feed.ui.FeedAdapterInternal$observePagedData$1", m151441f = "FeedAdapterInternal.kt", m151442l = {66}, m151443m = "invokeSuspend")
final class l50 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: b */
    int f154885b;

    /* JADX INFO: renamed from: c */
    private /* synthetic */ Object f154886c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ k50 f154887d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l50$a */
    /* JADX INFO: loaded from: classes.dex */
    static final class C21972a<T> implements FlowCollector {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ k50 f154888a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CoroutineScope f154889b;

        C21972a(k50 k50Var, CoroutineScope coroutineScope) {
            this.f154888a = k50Var;
            this.f154889b = coroutineScope;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            q60 q60Var = (q60) obj;
            j60 j60VarM139973c = q60Var.m139973c();
            if (j60VarM139973c instanceof j60.C21841a) {
                C22224p3 c22224p3M137685a = ((j60.C21841a) q60Var.m139973c()).m137685a();
                this.f154888a.submitList(q60Var.m139972b());
                CoroutineScopeKt.m158411e(this.f154889b, c22224p3M137685a.m139732d(), null, 2, null);
            } else if (j60VarM139973c instanceof j60.C21843c) {
                this.f154888a.submitList(CollectionsKt.m151107U0(q60Var.m139972b(), m60.f155393a));
            } else if (j60VarM139973c instanceof j60.C21842b) {
                this.f154888a.submitList(q60Var.m139972b());
            } else if (j60VarM139973c instanceof j60.C21844d) {
                if (q60Var.m139972b().isEmpty()) {
                    this.f154888a.submitList(q60Var.m139972b());
                } else {
                    this.f154888a.submitList(CollectionsKt.m151107U0(q60Var.m139972b(), m60.f155393a));
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l50(k50 k50Var, Continuation<? super l50> continuation) {
        super(2, continuation);
        this.f154887d = k50Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        l50 l50Var = new l50(this.f154887d, continuation);
        l50Var.f154886c = obj;
        return l50Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        l50 l50Var = new l50(this.f154887d, (Continuation) obj2);
        l50Var.f154886c = (CoroutineScope) obj;
        return l50Var.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f154885b;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f154886c;
            StateFlow<q60> stateFlowM140652c = this.f154887d.f154399a.m140652c();
            C21972a c21972a = new C21972a(this.f154887d, coroutineScope);
            this.f154885b = 1;
            if (stateFlowM140652c.collect(c21972a, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
