package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", m151441f = "LazyLayoutPager.kt", m151442l = {383}, m151443m = "performFling")
final class PagerWrapperFlingBehavior$performFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f9390l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PagerWrapperFlingBehavior f9391m;

    /* JADX INFO: renamed from: n */
    int f9392n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerWrapperFlingBehavior$performFling$1(PagerWrapperFlingBehavior pagerWrapperFlingBehavior, Continuation continuation) {
        super(continuation);
        this.f9391m = pagerWrapperFlingBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f9390l = obj;
        this.f9392n |= Integer.MIN_VALUE;
        return this.f9391m.mo4555b(null, 0.0f, this);
    }
}
