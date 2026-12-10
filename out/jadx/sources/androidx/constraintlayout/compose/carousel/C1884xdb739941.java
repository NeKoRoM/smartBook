package androidx.constraintlayout.compose.carousel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1", m151441f = "CarouselSwipeable.kt", m151442l = {833}, m151443m = "onPreFling-QWom1Mo")
final class C1884xdb739941 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f31661l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f31662m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1 f31663n;

    /* JADX INFO: renamed from: o */
    int f31664o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1884xdb739941(CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1 carouselSwipeableKt$PreUpPostDownNestedScrollConnection$1, Continuation continuation) {
        super(continuation);
        this.f31663n = carouselSwipeableKt$PreUpPostDownNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31662m = obj;
        this.f31664o |= Integer.MIN_VALUE;
        return this.f31663n.mo4741D0(0L, this);
    }
}
