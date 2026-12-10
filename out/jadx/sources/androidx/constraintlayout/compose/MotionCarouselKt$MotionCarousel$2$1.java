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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$2$1", m151441f = "MotionCarousel.kt", m151442l = {209}, m151443m = "invokeSuspend")
final class MotionCarouselKt$MotionCarousel$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f31326l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CarouselSwipeableState f31327m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f31328n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableState f31329o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionCarouselKt$MotionCarousel$2$1(CarouselSwipeableState carouselSwipeableState, String str, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.f31327m = carouselSwipeableState;
        this.f31328n = str;
        this.f31329o = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotionCarouselKt$MotionCarousel$2$1(this.f31327m, this.f31328n, this.f31329o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MotionCarouselKt$MotionCarousel$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f31326l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (MotionCarouselKt.m24141e(this.f31329o).getIndex() > 0) {
                CarouselState carouselStateM24141e = MotionCarouselKt.m24141e(this.f31329o);
                carouselStateM24141e.m23959d(carouselStateM24141e.getIndex() - 1);
            }
            CarouselSwipeableState carouselSwipeableState = this.f31327m;
            String str = this.f31328n;
            this.f31326l = 1;
            if (carouselSwipeableState.m24325I(str, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        MotionCarouselKt.m24141e(this.f31329o).m23958c(MotionCarouselDirection.FORWARD);
        return Unit.f175455a;
    }
}
