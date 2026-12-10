package androidx.constraintlayout.compose;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.compose.carousel.CarouselSwipeableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$1$1", m151441f = "MotionCarousel.kt", m151442l = {197}, m151443m = "invokeSuspend")
final class MotionCarouselKt$MotionCarousel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f31321l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ androidx.compose.runtime.State f31322m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CarouselSwipeableState f31323n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f31324o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ MutableState f31325p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionCarouselKt$MotionCarousel$1$1(androidx.compose.runtime.State state, CarouselSwipeableState carouselSwipeableState, String str, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.f31322m = state;
        this.f31323n = carouselSwipeableState;
        this.f31324o = str;
        this.f31325p = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotionCarouselKt$MotionCarousel$1$1(this.f31322m, this.f31323n, this.f31324o, this.f31325p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MotionCarouselKt$MotionCarousel$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f31321l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (MotionCarouselKt.m24141e(this.f31325p).getIndex() + 1 < ((MotionItemsProvider) this.f31322m.getValue()).getItemsCount()) {
                CarouselState carouselStateM24141e = MotionCarouselKt.m24141e(this.f31325p);
                carouselStateM24141e.m23959d(carouselStateM24141e.getIndex() + 1);
                CarouselSwipeableState carouselSwipeableState = this.f31323n;
                String str = this.f31324o;
                this.f31321l = 1;
                if (carouselSwipeableState.m24325I(str, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        MotionCarouselKt.m24141e(this.f31325p).m23958c(MotionCarouselDirection.FORWARD);
        return Unit.f175455a;
    }
}
