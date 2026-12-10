package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltipStateImpl$show$2", m151441f = "BasicTooltip.kt", m151442l = {152, 154}, m151443m = "invokeSuspend")
final class BasicTooltipStateImpl$show$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f22266l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BasicTooltipStateImpl f22267m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f22268n;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltipStateImpl$show$2$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.internal.BasicTooltipStateImpl$show$2$1", m151441f = "BasicTooltip.kt", m151442l = {154}, m151443m = "invokeSuspend")
    static final class C13321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f22269l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Function1 f22270m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13321(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f22270m = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C13321(this.f22270m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13321) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f22269l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function1 function1 = this.f22270m;
                this.f22269l = 1;
                if (function1.invoke(this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BasicTooltipStateImpl$show$2(BasicTooltipStateImpl basicTooltipStateImpl, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.f22267m = basicTooltipStateImpl;
        this.f22268n = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new BasicTooltipStateImpl$show$2(this.f22267m, this.f22268n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((BasicTooltipStateImpl$show$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f22266l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (this.f22267m.getIsPersistent()) {
                    Function1 function1 = this.f22268n;
                    this.f22266l = 1;
                    if (function1.invoke(this) == objF) {
                        return objF;
                    }
                } else {
                    C13321 c13321 = new C13321(this.f22268n, null);
                    this.f22266l = 2;
                    if (TimeoutKt.m158662c(1500L, c13321, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f22267m.m13710f(false);
            return Unit.f175455a;
        } catch (Throwable th) {
            this.f22267m.m13710f(false);
            throw th;
        }
    }
}
