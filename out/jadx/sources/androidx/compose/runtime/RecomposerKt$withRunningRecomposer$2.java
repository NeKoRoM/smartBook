package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.runtime.RecomposerKt$withRunningRecomposer$2", m151441f = "Recomposer.kt", m151442l = {76, 78}, m151443m = "invokeSuspend")
final class RecomposerKt$withRunningRecomposer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f25000l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f25001m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function3 f25002n;

    /* JADX INFO: renamed from: androidx.compose.runtime.RecomposerKt$withRunningRecomposer$2$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.runtime.RecomposerKt$withRunningRecomposer$2$1", m151441f = "Recomposer.kt", m151442l = {75}, m151443m = "invokeSuspend")
    static final class C13881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f25003l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Recomposer f25004m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13881(Recomposer recomposer, Continuation continuation) {
            super(2, continuation);
            this.f25004m = recomposer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C13881(this.f25004m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C13881) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f25003l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Recomposer recomposer = this.f25004m;
                this.f25003l = 1;
                if (recomposer.m15497L0(this) == objF) {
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
    RecomposerKt$withRunningRecomposer$2(Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f25002n = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RecomposerKt$withRunningRecomposer$2 recomposerKt$withRunningRecomposer$2 = new RecomposerKt$withRunningRecomposer$2(this.f25002n, continuation);
        recomposerKt$withRunningRecomposer$2.f25001m = obj;
        return recomposerKt$withRunningRecomposer$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RecomposerKt$withRunningRecomposer$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Recomposer recomposer;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f25000l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f25001m;
            recomposer = new Recomposer(coroutineScope.getCoroutineContext());
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C13881(recomposer, null), 3, null);
            Function3 function3 = this.f25002n;
            this.f25001m = recomposer;
            this.f25000l = 1;
            obj = function3.invoke(coroutineScope, recomposer, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.f25001m;
                ResultKt.m150695b(obj);
                return obj2;
            }
            recomposer = (Recomposer) this.f25001m;
            ResultKt.m150695b(obj);
        }
        recomposer.m15499j0();
        this.f25001m = obj;
        this.f25000l = 2;
        return recomposer.m15502v0(this) == objF ? objF : obj;
    }
}
