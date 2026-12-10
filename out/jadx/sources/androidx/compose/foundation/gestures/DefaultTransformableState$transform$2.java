package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2", m151441f = "TransformableState.kt", m151442l = {249}, m151443m = "invokeSuspend")
final class DefaultTransformableState$transform$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6423l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DefaultTransformableState f6424m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f6425n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f6426o;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DefaultTransformableState$transform$2$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2$1", m151441f = "TransformableState.kt", m151442l = {252}, m151443m = "invokeSuspend")
    static final class C06261 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f6427l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f6428m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DefaultTransformableState f6429n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function2 f6430o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06261(DefaultTransformableState defaultTransformableState, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.f6429n = defaultTransformableState;
            this.f6430o = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06261 c06261 = new C06261(this.f6429n, this.f6430o, continuation);
            c06261.f6428m = obj;
            return c06261;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TransformScope transformScope, Continuation continuation) {
            return ((C06261) create(transformScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f6427l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    TransformScope transformScope = (TransformScope) this.f6428m;
                    this.f6429n.isTransformingState.setValue(Boxing.m151433a(true));
                    Function2 function2 = this.f6430o;
                    this.f6427l = 1;
                    if (function2.invoke(transformScope, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f6429n.isTransformingState.setValue(Boxing.m151433a(false));
                return Unit.f175455a;
            } catch (Throwable th) {
                this.f6429n.isTransformingState.setValue(Boxing.m151433a(false));
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultTransformableState$transform$2(DefaultTransformableState defaultTransformableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f6424m = defaultTransformableState;
        this.f6425n = mutatePriority;
        this.f6426o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultTransformableState$transform$2(this.f6424m, this.f6425n, this.f6426o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultTransformableState$transform$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6423l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutatorMutex mutatorMutex = this.f6424m.transformMutex;
            TransformScope transformScope = this.f6424m.transformScope;
            MutatePriority mutatePriority = this.f6425n;
            C06261 c06261 = new C06261(this.f6424m, this.f6426o, null);
            this.f6423l = 1;
            if (mutatorMutex.m4178f(transformScope, mutatePriority, c06261, this) == objF) {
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
