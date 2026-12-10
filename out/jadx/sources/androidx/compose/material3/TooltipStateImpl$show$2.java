package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.TooltipStateImpl$show$2", m151441f = "Tooltip.kt", m151442l = {PglCryptUtils.BASE64_FAILED, 506}, m151443m = "invokeSuspend")
final class TooltipStateImpl$show$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f21870l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TooltipStateImpl f21871m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f21872n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutatePriority f21873o;

    /* JADX INFO: renamed from: androidx.compose.material3.TooltipStateImpl$show$2$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material3.TooltipStateImpl$show$2$1", m151441f = "Tooltip.kt", m151442l = {506}, m151443m = "invokeSuspend")
    static final class C13041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f21874l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Function1 f21875m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13041(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f21875m = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C13041(this.f21875m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13041) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f21874l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Function1 function1 = this.f21875m;
                this.f21874l = 1;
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
    TooltipStateImpl$show$2(TooltipStateImpl tooltipStateImpl, Function1 function1, MutatePriority mutatePriority, Continuation continuation) {
        super(1, continuation);
        this.f21871m = tooltipStateImpl;
        this.f21872n = function1;
        this.f21873o = mutatePriority;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TooltipStateImpl$show$2(this.f21871m, this.f21872n, this.f21873o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((TooltipStateImpl$show$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f21870l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (this.f21871m.getIsPersistent()) {
                    Function1 function1 = this.f21872n;
                    this.f21870l = 1;
                    if (function1.invoke(this) == objF) {
                        return objF;
                    }
                } else {
                    C13041 c13041 = new C13041(this.f21872n, null);
                    this.f21870l = 2;
                    if (TimeoutKt.m158662c(1500L, c13041, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (this.f21873o != MutatePriority.PreventUserInput) {
                this.f21871m.dismiss();
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            if (this.f21873o != MutatePriority.PreventUserInput) {
                this.f21871m.dismiss();
            }
            throw th;
        }
    }
}
