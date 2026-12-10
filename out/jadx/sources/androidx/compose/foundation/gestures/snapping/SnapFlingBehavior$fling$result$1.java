package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", m151441f = "SnapFlingBehavior.kt", m151442l = {142, 161}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {

    /* JADX INFO: renamed from: l */
    Object f7124l;

    /* JADX INFO: renamed from: m */
    int f7125m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SnapFlingBehavior f7126n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f7127o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function1 f7128p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ScrollScope f7129q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$fling$result$1(SnapFlingBehavior snapFlingBehavior, float f3, Function1 function1, ScrollScope scrollScope, Continuation continuation) {
        super(2, continuation);
        this.f7126n = snapFlingBehavior;
        this.f7127o = f3;
        this.f7128p = function1;
        this.f7129q = scrollScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SnapFlingBehavior$fling$result$1(this.f7126n, this.f7127o, this.f7128p, this.f7129q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SnapFlingBehavior$fling$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.FloatRef floatRef;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f7125m;
        if (i3 != 0) {
            if (i3 == 1) {
                floatRef = (Ref.FloatRef) this.f7124l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        }
        ResultKt.m150695b(obj);
        float fMo4907b = this.f7126n.snapLayoutInfoProvider.mo4907b(this.f7127o, DecayAnimationSpecKt.m3341a(this.f7126n.decayAnimationSpec, 0.0f, this.f7127o));
        if (Float.isNaN(fMo4907b)) {
            throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
        }
        floatRef = new Ref.FloatRef();
        float fAbs = Math.abs(fMo4907b) * Math.signum(this.f7127o);
        floatRef.f175966b = fAbs;
        this.f7128p.invoke(Boxing.m151436d(fAbs));
        SnapFlingBehavior snapFlingBehavior = this.f7126n;
        ScrollScope scrollScope = this.f7129q;
        float f3 = floatRef.f175966b;
        float f4 = this.f7127o;
        final Function1 function1 = this.f7128p;
        Function1<Float, Unit> function2 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1$animationState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4934b(float f5) {
                Ref.FloatRef floatRef2 = floatRef;
                float f6 = floatRef2.f175966b - f5;
                floatRef2.f175966b = f6;
                function1.invoke(Float.valueOf(f6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m4934b(((Number) obj2).floatValue());
                return Unit.f175455a;
            }
        };
        this.f7124l = floatRef;
        this.f7125m = 1;
        obj = snapFlingBehavior.m4932k(scrollScope, f3, f4, function2, this);
        if (obj == objF) {
            return objF;
        }
        AnimationState animationState = (AnimationState) obj;
        float fMo4906a = this.f7126n.snapLayoutInfoProvider.mo4906a(((Number) animationState.m3262m()).floatValue());
        if (Float.isNaN(fMo4906a)) {
            throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        floatRef.f175966b = fMo4906a;
        ScrollScope scrollScope2 = this.f7129q;
        AnimationState animationStateM3276g = AnimationStateKt.m3276g(animationState, 0.0f, 0.0f, 0L, 0L, false, 30, null);
        AnimationSpec animationSpec = this.f7126n.snapAnimationSpec;
        final Function1 function3 = this.f7128p;
        Function1<Float, Unit> function4 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4933b(float f5) {
                Ref.FloatRef floatRef2 = floatRef;
                float f6 = floatRef2.f175966b - f5;
                floatRef2.f175966b = f6;
                function3.invoke(Float.valueOf(f6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m4933b(((Number) obj2).floatValue());
                return Unit.f175455a;
            }
        };
        this.f7124l = null;
        this.f7125m = 2;
        obj = SnapFlingBehaviorKt.m4942h(scrollScope2, fMo4906a, fMo4906a, animationStateM3276g, animationSpec, function4, this);
        return obj == objF ? objF : obj;
    }
}
