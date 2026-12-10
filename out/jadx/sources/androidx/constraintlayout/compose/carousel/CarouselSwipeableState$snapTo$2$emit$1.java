package androidx.constraintlayout.compose.carousel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$snapTo$2", m151441f = "CarouselSwipeable.kt", m151442l = {299}, m151443m = "emit")
final class CarouselSwipeableState$snapTo$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f31765l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f31766m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CarouselSwipeableState$snapTo$2 f31767n;

    /* JADX INFO: renamed from: o */
    int f31768o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarouselSwipeableState$snapTo$2$emit$1(CarouselSwipeableState$snapTo$2 carouselSwipeableState$snapTo$2, Continuation continuation) {
        super(continuation);
        this.f31767n = carouselSwipeableState$snapTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31766m = obj;
        this.f31768o |= Integer.MIN_VALUE;
        return this.f31767n.emit(null, this);
    }
}
