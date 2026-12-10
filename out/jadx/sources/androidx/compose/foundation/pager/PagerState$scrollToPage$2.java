package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", m151441f = "PagerState.kt", m151442l = {498}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PagerState$scrollToPage$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f9361l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PagerState f9362m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f9363n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f9364o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$scrollToPage$2(PagerState pagerState, float f3, int i3, Continuation continuation) {
        super(2, continuation);
        this.f9362m = pagerState;
        this.f9363n = f3;
        this.f9364o = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PagerState$scrollToPage$2(this.f9362m, this.f9363n, this.f9364o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ScrollScope scrollScope, Continuation continuation) {
        return ((PagerState$scrollToPage$2) create(scrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f9361l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PagerState pagerState = this.f9362m;
            this.f9361l = 1;
            if (pagerState.m6743p(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        float f3 = this.f9363n;
        double d3 = f3;
        boolean z2 = false;
        if (-0.5d <= d3 && d3 <= 0.5d) {
            z2 = true;
        }
        if (z2) {
            this.f9362m.m6766i0(this.f9362m.m6745r(this.f9364o), this.f9363n, true);
            return Unit.f175455a;
        }
        throw new IllegalArgumentException(("pageOffsetFraction " + f3 + " is not within the range -0.5 to 0.5").toString());
    }
}
