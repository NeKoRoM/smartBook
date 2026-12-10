package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", m151441f = "PagerState.kt", m151442l = {953}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PagerStateKt$animateScrollToPage$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9376l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f9377m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f9378n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f9379o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LazyLayoutAnimateScrollScope f9380p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f9381q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ AnimationSpec f9382r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerStateKt$animateScrollToPage$2(Function2 function2, int i3, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, float f3, AnimationSpec animationSpec, Continuation continuation) {
        super(2, continuation);
        this.f9378n = function2;
        this.f9379o = i3;
        this.f9380p = lazyLayoutAnimateScrollScope;
        this.f9381q = f3;
        this.f9382r = animationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PagerStateKt$animateScrollToPage$2 pagerStateKt$animateScrollToPage$2 = new PagerStateKt$animateScrollToPage$2(this.f9378n, this.f9379o, this.f9380p, this.f9381q, this.f9382r, continuation);
        pagerStateKt$animateScrollToPage$2.f9377m = obj;
        return pagerStateKt$animateScrollToPage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ScrollScope scrollScope, Continuation continuation) {
        return ((PagerStateKt$animateScrollToPage$2) create(scrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9376l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ScrollScope scrollScope = (ScrollScope) this.f9377m;
            this.f9378n.invoke(scrollScope, Boxing.m151437e(this.f9379o));
            boolean z2 = this.f9379o > this.f9380p.mo5736a();
            int iMo5738c = (this.f9380p.mo5738c() - this.f9380p.mo5736a()) + 1;
            if (((z2 && this.f9379o > this.f9380p.mo5738c()) || (!z2 && this.f9379o < this.f9380p.mo5736a())) && Math.abs(this.f9379o - this.f9380p.mo5736a()) >= 3) {
                this.f9380p.mo5737b(scrollScope, z2 ? RangesKt.m151903d(this.f9379o - iMo5738c, this.f9380p.mo5736a()) : RangesKt.m151907h(this.f9379o + iMo5738c, this.f9380p.mo5736a()), 0);
            }
            float fMo5739d = this.f9380p.mo5739d(this.f9379o) + this.f9381q;
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            AnimationSpec animationSpec = this.f9382r;
            Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6796b(float f3, float f4) {
                    floatRef.f175966b += scrollScope.mo4568a(f3 - floatRef.f175966b);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m6796b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                    return Unit.f175455a;
                }
            };
            this.f9376l = 1;
            if (SuspendAnimationKt.m3550e(0.0f, fMo5739d, 0.0f, animationSpec, function2, this, 4, null) == objF) {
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
