package androidx.constraintlayout.compose.carousel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateTo$2", m151441f = "CarouselSwipeable.kt", m151442l = {315}, m151443m = "emit")
final class CarouselSwipeableState$animateTo$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f31744l;

    /* JADX INFO: renamed from: m */
    Object f31745m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f31746n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CarouselSwipeableState$animateTo$2 f31747o;

    /* JADX INFO: renamed from: p */
    int f31748p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarouselSwipeableState$animateTo$2$emit$1(CarouselSwipeableState$animateTo$2 carouselSwipeableState$animateTo$2, Continuation continuation) {
        super(continuation);
        this.f31747o = carouselSwipeableState$animateTo$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31746n = obj;
        this.f31748p |= Integer.MIN_VALUE;
        return this.f31747o.emit(null, this);
    }
}
