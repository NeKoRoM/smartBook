package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", m151441f = "Scrollable.kt", m151442l = {967}, m151443m = "invokeSuspend")
final class ScrollableKt$semanticsScrollBy$2 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6798l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6799m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ScrollingLogic f6800n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f6801o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Ref.FloatRef f6802p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableKt$semanticsScrollBy$2(ScrollingLogic scrollingLogic, long j3, Ref.FloatRef floatRef, Continuation continuation) {
        super(2, continuation);
        this.f6800n = scrollingLogic;
        this.f6801o = j3;
        this.f6802p = floatRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(this.f6800n, this.f6801o, this.f6802p, continuation);
        scrollableKt$semanticsScrollBy$2.f6799m = obj;
        return scrollableKt$semanticsScrollBy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(NestedScrollScope nestedScrollScope, Continuation continuation) {
        return ((ScrollableKt$semanticsScrollBy$2) create(nestedScrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6798l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final NestedScrollScope nestedScrollScope = (NestedScrollScope) this.f6799m;
            float fM4781A = this.f6800n.m4781A(this.f6801o);
            final Ref.FloatRef floatRef = this.f6802p;
            final ScrollingLogic scrollingLogic = this.f6800n;
            Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4739b(float f3, float f4) {
                    float f5 = f3 - floatRef.f175966b;
                    ScrollingLogic scrollingLogic2 = scrollingLogic;
                    floatRef.f175966b += scrollingLogic2.m4788t(scrollingLogic2.m4781A(nestedScrollScope.mo4705b(scrollingLogic2.m4782B(scrollingLogic2.m4788t(f5)), NestedScrollSource.INSTANCE.m19254b())));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m4739b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                    return Unit.f175455a;
                }
            };
            this.f6798l = 1;
            if (SuspendAnimationKt.m3550e(0.0f, fM4781A, 0.0f, null, function2, this, 12, null) == objF) {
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
