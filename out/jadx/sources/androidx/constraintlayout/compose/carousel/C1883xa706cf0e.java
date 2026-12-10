package androidx.constraintlayout.compose.carousel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1", m151441f = "CarouselSwipeable.kt", m151442l = {842}, m151443m = "onPostFling-RZ2iAVY")
final class C1883xa706cf0e extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f31657l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f31658m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1 f31659n;

    /* JADX INFO: renamed from: o */
    int f31660o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1883xa706cf0e(CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1 carouselSwipeableKt$PreUpPostDownNestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f31659n = carouselSwipeableKt$PreUpPostDownNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31658m = obj;
        this.f31660o |= Integer.MIN_VALUE;
        return this.f31659n.mo4742Q(0L, 0L, this);
    }
}
