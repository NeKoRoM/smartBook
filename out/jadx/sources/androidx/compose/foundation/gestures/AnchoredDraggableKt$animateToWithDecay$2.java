package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "latestTarget"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", m151441f = "AnchoredDraggable.kt", m151442l = {1059, 1077, 1092}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AnchoredDraggableKt$animateToWithDecay$2 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6221l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6222m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6223n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6224o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AnchoredDraggableState f6225p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f6226q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.FloatRef f6227r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableKt$animateToWithDecay$2(AnchoredDraggableState anchoredDraggableState, float f3, Ref.FloatRef floatRef, Continuation continuation) {
        super(4, continuation);
        this.f6225p = anchoredDraggableState;
        this.f6226q = f3;
        this.f6227r = floatRef;
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object mo2346z(AnchoredDragScope anchoredDragScope, DraggableAnchors draggableAnchors, Object obj, Continuation continuation) {
        AnchoredDraggableKt$animateToWithDecay$2 anchoredDraggableKt$animateToWithDecay$2 = new AnchoredDraggableKt$animateToWithDecay$2(this.f6225p, this.f6226q, this.f6227r, continuation);
        anchoredDraggableKt$animateToWithDecay$2.f6222m = anchoredDragScope;
        anchoredDraggableKt$animateToWithDecay$2.f6223n = draggableAnchors;
        anchoredDraggableKt$animateToWithDecay$2.f6224o = obj;
        return anchoredDraggableKt$animateToWithDecay$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6221l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.f6222m;
            DraggableAnchors draggableAnchors = (DraggableAnchors) this.f6223n;
            Object obj2 = this.f6224o;
            final float fMo4667e = draggableAnchors.mo4667e(obj2);
            if (!Float.isNaN(fMo4667e)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                float fM4483s = Float.isNaN(this.f6225p.m4483s()) ? 0.0f : this.f6225p.m4483s();
                floatRef.f175966b = fM4483s;
                if (fM4483s != fMo4667e) {
                    float f3 = this.f6226q;
                    if ((fMo4667e - fM4483s) * f3 < 0.0f || f3 == 0.0f) {
                        AnchoredDraggableState anchoredDraggableState = this.f6225p;
                        this.f6222m = null;
                        this.f6223n = null;
                        this.f6221l = 1;
                        if (AnchoredDraggableKt.m4422h(anchoredDraggableState, f3, anchoredDragScope, draggableAnchors, obj2, this) == objF) {
                            return objF;
                        }
                        this.f6227r.f175966b = 0.0f;
                    } else {
                        float fM3341a = DecayAnimationSpecKt.m3341a(this.f6225p.getDecayAnimationSpec(), floatRef.f175966b, this.f6226q);
                        float f4 = this.f6226q;
                        if (f4 <= 0.0f ? fM3341a > fMo4667e : fM3341a < fMo4667e) {
                            AnchoredDraggableState anchoredDraggableState2 = this.f6225p;
                            this.f6222m = null;
                            this.f6223n = null;
                            this.f6221l = 3;
                            if (AnchoredDraggableKt.m4422h(anchoredDraggableState2, f4, anchoredDragScope, draggableAnchors, obj2, this) == objF) {
                                return objF;
                            }
                            this.f6227r.f175966b = 0.0f;
                        } else {
                            AnimationState animationStateM3272c = AnimationStateKt.m3272c(floatRef.f175966b, f4, 0L, 0L, false, 28, null);
                            DecayAnimationSpec decayAnimationSpec = this.f6225p.getDecayAnimationSpec();
                            final Ref.FloatRef floatRef2 = this.f6227r;
                            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m4433b(AnimationScope animationScope) {
                                    if (Math.abs(((Number) animationScope.m3235e()).floatValue()) < Math.abs(fMo4667e)) {
                                        anchoredDragScope.mo4412a(((Number) animationScope.m3235e()).floatValue(), ((Number) animationScope.m3236f()).floatValue());
                                        floatRef2.f175966b = ((Number) animationScope.m3236f()).floatValue();
                                        floatRef.f175966b = ((Number) animationScope.m3235e()).floatValue();
                                    } else {
                                        float fM4424j = AnchoredDraggableKt.m4424j(((Number) animationScope.m3235e()).floatValue(), fMo4667e);
                                        anchoredDragScope.mo4412a(fM4424j, ((Number) animationScope.m3236f()).floatValue());
                                        floatRef2.f175966b = Float.isNaN(((Number) animationScope.m3236f()).floatValue()) ? 0.0f : ((Number) animationScope.m3236f()).floatValue();
                                        floatRef.f175966b = fM4424j;
                                        animationScope.m3231a();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                    m4433b((AnimationScope) obj3);
                                    return Unit.f175455a;
                                }
                            };
                            this.f6222m = null;
                            this.f6223n = null;
                            this.f6221l = 2;
                            if (SuspendAnimationKt.m3554i(animationStateM3272c, decayAnimationSpec, false, function1, this, 2, null) == objF) {
                                return objF;
                            }
                        }
                    }
                }
            }
        } else if (i3 == 1) {
            ResultKt.m150695b(obj);
            this.f6227r.f175966b = 0.0f;
        } else if (i3 == 2) {
            ResultKt.m150695b(obj);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f6227r.f175966b = 0.0f;
        }
        return Unit.f175455a;
    }
}
