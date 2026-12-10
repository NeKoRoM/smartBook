package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.ObserverKt;
import com.arkivanov.mvikotlin.core.store.Store;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\b\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u0010\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/StoreStateFlow;", "", "State", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/arkivanov/mvikotlin/core/store/Store;", "store", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/Store;)V", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/mvikotlin/core/store/Store;", "getValue", "()Ljava/lang/Object;", "value", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class StoreStateFlow<State> implements StateFlow<State> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Store store;

    /* JADX INFO: renamed from: com.arkivanov.mvikotlin.extensions.coroutines.StoreStateFlow$collect$1 */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.mvikotlin.extensions.coroutines.StoreStateFlow", m151441f = "StoreExt.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "collect")
    static final class C54301 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f61942l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f61943m;

        /* JADX INFO: renamed from: o */
        int f61945o;

        C54301(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f61943m = obj;
            this.f61945o |= Integer.MIN_VALUE;
            return StoreStateFlow.this.collect(null, this);
        }
    }

    public StoreStateFlow(Store store) {
        Intrinsics.m151744j(store, "store");
        this.store = store;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.SharedFlow, kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        C54301 c54301;
        Disposable disposable;
        if (continuation instanceof C54301) {
            c54301 = (C54301) continuation;
            int i3 = c54301.f61945o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c54301.f61945o = i3 - Integer.MIN_VALUE;
            } else {
                c54301 = new C54301(continuation);
            }
        } else {
            c54301 = new C54301(continuation);
        }
        Object obj = c54301.f61943m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c54301.f61945o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(this.store.getState());
            Disposable disposableMo55245a = this.store.mo55245a(ObserverKt.m55216b(null, new Function1<State, Unit>() { // from class: com.arkivanov.mvikotlin.extensions.coroutines.StoreStateFlow$collect$disposable$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m55300b(Object it) {
                    Intrinsics.m151744j(it, "it");
                    mutableStateFlowM159308a.setValue(it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m55300b(obj2);
                    return Unit.f175455a;
                }
            }, 1, null));
            try {
                c54301.f61942l = disposableMo55245a;
                c54301.f61945o = 1;
                if (mutableStateFlowM159308a.collect(flowCollector, c54301) == objF) {
                    return objF;
                }
                disposable = disposableMo55245a;
            } catch (Throwable th) {
                th = th;
                disposable = disposableMo55245a;
                disposable.dispose();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            disposable = (Disposable) c54301.f61942l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th2) {
                th = th2;
                disposable.dispose();
                throw th;
            }
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public Object getValue() {
        return this.store.getState();
    }
}
