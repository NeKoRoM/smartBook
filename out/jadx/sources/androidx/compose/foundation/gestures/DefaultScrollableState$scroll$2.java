package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", m151441f = "ScrollableState.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD}, m151443m = "invokeSuspend")
final class DefaultScrollableState$scroll$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6410l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DefaultScrollableState f6411m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f6412n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f6413o;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", m151441f = "ScrollableState.kt", m151442l = {204}, m151443m = "invokeSuspend")
    static final class C06251 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6414l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6415m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DefaultScrollableState f6416n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function2 f6417o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06251(DefaultScrollableState defaultScrollableState, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.f6416n = defaultScrollableState;
            this.f6417o = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06251 c06251 = new C06251(this.f6416n, this.f6417o, continuation);
            c06251.f6415m = obj;
            return c06251;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ScrollScope scrollScope, Continuation continuation) {
            return ((C06251) create(scrollScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6414l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    ScrollScope scrollScope = (ScrollScope) this.f6415m;
                    this.f6416n.isScrollingState.setValue(Boxing.m151433a(true));
                    Function2 function2 = this.f6417o;
                    this.f6414l = 1;
                    if (function2.invoke(scrollScope, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f6416n.isScrollingState.setValue(Boxing.m151433a(false));
                return Unit.f175455a;
            } catch (Throwable th) {
                this.f6416n.isScrollingState.setValue(Boxing.m151433a(false));
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultScrollableState$scroll$2(DefaultScrollableState defaultScrollableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f6411m = defaultScrollableState;
        this.f6412n = mutatePriority;
        this.f6413o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultScrollableState$scroll$2(this.f6411m, this.f6412n, this.f6413o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultScrollableState$scroll$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6410l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutatorMutex mutatorMutex = this.f6411m.scrollMutex;
            ScrollScope scrollScope = this.f6411m.scrollScope;
            MutatePriority mutatePriority = this.f6412n;
            C06251 c06251 = new C06251(this.f6411m, this.f6413o, null);
            this.f6410l = 1;
            if (mutatorMutex.m4178f(scrollScope, mutatePriority, c06251, this) == objF) {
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
