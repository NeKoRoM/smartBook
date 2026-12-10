package androidx.constraintlayout.compose.carousel;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class CarouselSwipeableState$snapTo$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Object f31763b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CarouselSwipeableState f31764c;

    CarouselSwipeableState$snapTo$2(Object obj, CarouselSwipeableState carouselSwipeableState) {
        this.f31763b = obj;
        this.f31764c = carouselSwipeableState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Map map, Continuation continuation) {
        CarouselSwipeableState$snapTo$2$emit$1 carouselSwipeableState$snapTo$2$emit$1;
        CarouselSwipeableState$snapTo$2<T> carouselSwipeableState$snapTo$2;
        if (continuation instanceof CarouselSwipeableState$snapTo$2$emit$1) {
            carouselSwipeableState$snapTo$2$emit$1 = (CarouselSwipeableState$snapTo$2$emit$1) continuation;
            int i3 = carouselSwipeableState$snapTo$2$emit$1.f31768o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                carouselSwipeableState$snapTo$2$emit$1.f31768o = i3 - Integer.MIN_VALUE;
            } else {
                carouselSwipeableState$snapTo$2$emit$1 = new CarouselSwipeableState$snapTo$2$emit$1(this, continuation);
            }
        } else {
            carouselSwipeableState$snapTo$2$emit$1 = new CarouselSwipeableState$snapTo$2$emit$1(this, continuation);
        }
        Object obj = carouselSwipeableState$snapTo$2$emit$1.f31766m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = carouselSwipeableState$snapTo$2$emit$1.f31768o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Float fM24294g = CarouselSwipeableKt.m24294g(map, this.f31763b);
            if (fM24294g == null) {
                throw new IllegalArgumentException("The target value must have an associated anchor.");
            }
            CarouselSwipeableState carouselSwipeableState = this.f31764c;
            float fFloatValue = fM24294g.floatValue();
            carouselSwipeableState$snapTo$2$emit$1.f31765l = this;
            carouselSwipeableState$snapTo$2$emit$1.f31768o = 1;
            if (carouselSwipeableState.m24309H(fFloatValue, carouselSwipeableState$snapTo$2$emit$1) == objF) {
                return objF;
            }
            carouselSwipeableState$snapTo$2 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            carouselSwipeableState$snapTo$2 = (CarouselSwipeableState$snapTo$2) carouselSwipeableState$snapTo$2$emit$1.f31765l;
            ResultKt.m150695b(obj);
        }
        carouselSwipeableState$snapTo$2.f31764c.m24308D(carouselSwipeableState$snapTo$2.f31763b);
        return Unit.f175455a;
    }
}
