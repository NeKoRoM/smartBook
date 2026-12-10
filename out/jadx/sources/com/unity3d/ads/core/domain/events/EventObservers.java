package com.unity3d.ads.core.domain.events;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u000f\u001a\u00020\u0010H\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lcom/unity3d/ads/core/domain/events/EventObservers;", "", "operativeEventObserver", "Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;", "diagnosticEventObserver", "Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "transactionEventObserver", "Lcom/unity3d/ads/core/domain/events/TransactionEventObserver;", "(Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;Lcom/unity3d/ads/core/domain/events/TransactionEventObserver;)V", "getDiagnosticEventObserver", "()Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "getOperativeEventObserver", "()Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;", "getTransactionEventObserver", "()Lcom/unity3d/ads/core/domain/events/TransactionEventObserver;", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EventObservers {

    @NotNull
    private final DiagnosticEventObserver diagnosticEventObserver;

    @NotNull
    private final OperativeEventObserver operativeEventObserver;

    @NotNull
    private final TransactionEventObserver transactionEventObserver;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.EventObservers$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.unity3d.ads.core.domain.events.EventObservers", m151441f = "EventObservers.kt", m151442l = {16, 17, 18}, m151443m = "invoke")
    static final class C185631 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C185631(Continuation<? super C185631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventObservers.this.invoke(this);
        }
    }

    public EventObservers(@NotNull OperativeEventObserver operativeEventObserver, @NotNull DiagnosticEventObserver diagnosticEventObserver, @NotNull TransactionEventObserver transactionEventObserver) {
        Intrinsics.m151744j(operativeEventObserver, "operativeEventObserver");
        Intrinsics.m151744j(diagnosticEventObserver, "diagnosticEventObserver");
        Intrinsics.m151744j(transactionEventObserver, "transactionEventObserver");
        this.operativeEventObserver = operativeEventObserver;
        this.diagnosticEventObserver = diagnosticEventObserver;
        this.transactionEventObserver = transactionEventObserver;
    }

    @NotNull
    public final DiagnosticEventObserver getDiagnosticEventObserver() {
        return this.diagnosticEventObserver;
    }

    @NotNull
    public final OperativeEventObserver getOperativeEventObserver() {
        return this.operativeEventObserver;
    }

    @NotNull
    public final TransactionEventObserver getTransactionEventObserver() {
        return this.transactionEventObserver;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super Unit> continuation) {
        C185631 c185631;
        EventObservers eventObservers;
        TransactionEventObserver transactionEventObserver;
        if (continuation instanceof C185631) {
            c185631 = (C185631) continuation;
            int i3 = c185631.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c185631.label = i3 - Integer.MIN_VALUE;
            } else {
                c185631 = new C185631(continuation);
            }
        } else {
            c185631 = new C185631(continuation);
        }
        Object obj = c185631.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c185631.label;
        if (i4 != 0) {
            if (i4 == 1) {
                eventObservers = (EventObservers) c185631.L$0;
                ResultKt.m150695b(obj);
            } else if (i4 == 2) {
                eventObservers = (EventObservers) c185631.L$0;
                ResultKt.m150695b(obj);
                transactionEventObserver = eventObservers.transactionEventObserver;
                c185631.L$0 = null;
                c185631.label = 3;
                if (transactionEventObserver.invoke(c185631) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        OperativeEventObserver operativeEventObserver = this.operativeEventObserver;
        c185631.L$0 = this;
        c185631.label = 1;
        if (operativeEventObserver.invoke(c185631) == objF) {
            return objF;
        }
        eventObservers = this;
        DiagnosticEventObserver diagnosticEventObserver = eventObservers.diagnosticEventObserver;
        c185631.L$0 = eventObservers;
        c185631.label = 2;
        if (diagnosticEventObserver.invoke(c185631) == objF) {
            return objF;
        }
        transactionEventObserver = eventObservers.transactionEventObserver;
        c185631.L$0 = null;
        c185631.label = 3;
        if (transactionEventObserver.invoke(c185631) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
