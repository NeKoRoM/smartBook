package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: Add missing generic type declarations: [T, V] */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/animation/core/AnimationResult;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Landroidx/compose/animation/core/AnimationVector;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.Animatable$runAnimation$2", m151441f = "Animatable.kt", m151442l = {312}, m151443m = "invokeSuspend")
final class Animatable$runAnimation$2<T, V> extends SuspendLambda implements Function1<Continuation<? super AnimationResult<T, V>>, Object> {

    /* JADX INFO: renamed from: l */
    Object f4778l;

    /* JADX INFO: renamed from: m */
    Object f4779m;

    /* JADX INFO: renamed from: n */
    int f4780n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Animatable f4781o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f4782p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Animation f4783q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ long f4784r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function1 f4785s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Animatable$runAnimation$2(Animatable animatable, Object obj, Animation animation, long j3, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.f4781o = animatable;
        this.f4782p = obj;
        this.f4783q = animation;
        this.f4784r = j3;
        this.f4785s = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Animatable$runAnimation$2(this.f4781o, this.f4782p, this.f4783q, this.f4784r, this.f4785s, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((Animatable$runAnimation$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnimationState animationState;
        Ref.BooleanRef booleanRef;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f4780n;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f4781o.getInternalState().m3269x((AnimationVector) this.f4781o.getTypeConverter().getConvertToVector().invoke(this.f4782p));
                this.f4781o.m3186s(this.f4783q.getMutableTargetValue());
                this.f4781o.m3185r(true);
                final AnimationState animationStateM3277h = AnimationStateKt.m3277h(this.f4781o.getInternalState(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                Animation animation = this.f4783q;
                long j3 = this.f4784r;
                final Animatable animatable = this.f4781o;
                final Function1 function1 = this.f4785s;
                Function1<AnimationScope<T, V>, Unit> function2 = new Function1<AnimationScope<T, V>, Unit>() { // from class: androidx.compose.animation.core.Animatable$runAnimation$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3198b(AnimationScope animationScope) {
                        SuspendAnimationKt.m3561p(animationScope, animatable.getInternalState());
                        Object objM3182h = animatable.m3182h(animationScope.m3235e());
                        if (Intrinsics.m151739e(objM3182h, animationScope.m3235e())) {
                            Function1 function3 = function1;
                            if (function3 != null) {
                                function3.invoke(animatable);
                                return;
                            }
                            return;
                        }
                        animatable.getInternalState().m3268w(objM3182h);
                        animationStateM3277h.m3268w(objM3182h);
                        Function1 function4 = function1;
                        if (function4 != null) {
                            function4.invoke(animatable);
                        }
                        animationScope.m3231a();
                        booleanRef2.f175962b = true;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m3198b((AnimationScope) obj2);
                        return Unit.f175455a;
                    }
                };
                this.f4778l = animationStateM3277h;
                this.f4779m = booleanRef2;
                this.f4780n = 1;
                if (SuspendAnimationKt.m3548c(animationStateM3277h, animation, j3, function2, this) == objF) {
                    return objF;
                }
                animationState = animationStateM3277h;
                booleanRef = booleanRef2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.f4779m;
                animationState = (AnimationState) this.f4778l;
                ResultKt.m150695b(obj);
            }
            AnimationEndReason animationEndReason = booleanRef.f175962b ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
            this.f4781o.m3183i();
            return new AnimationResult(animationState, animationEndReason);
        } catch (CancellationException e3) {
            this.f4781o.m3183i();
            throw e3;
        }
    }
}
