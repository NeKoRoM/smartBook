package androidx.constraintlayout.compose.carousel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState", m151441f = "CarouselSwipeable.kt", m151442l = {146, 171, 174}, m151443m = "processNewAnchors$constraintlayout_compose_release")
final class CarouselSwipeableState$processNewAnchors$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f31753l;

    /* JADX INFO: renamed from: m */
    Object f31754m;

    /* JADX INFO: renamed from: n */
    float f31755n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f31756o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CarouselSwipeableState f31757p;

    /* JADX INFO: renamed from: q */
    int f31758q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarouselSwipeableState$processNewAnchors$1(CarouselSwipeableState carouselSwipeableState, Continuation continuation) {
        super(continuation);
        this.f31757p = carouselSwipeableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31756o = obj;
        this.f31758q |= Integer.MIN_VALUE;
        return this.f31757p.m24320A(null, null, this);
    }
}
