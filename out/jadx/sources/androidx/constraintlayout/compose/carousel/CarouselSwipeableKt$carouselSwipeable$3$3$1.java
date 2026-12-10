package androidx.constraintlayout.compose.carousel;

import androidx.compose.p005ui.unit.Density;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3$3$1", m151441f = "CarouselSwipeable.kt", m151442l = {584}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class CarouselSwipeableKt$carouselSwipeable$3$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f31675l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CarouselSwipeableState f31676m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Map f31677n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResistanceConfig f31678o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Density f31679p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f31680q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ float f31681r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarouselSwipeableKt$carouselSwipeable$3$3$1(CarouselSwipeableState carouselSwipeableState, Map map, ResistanceConfig resistanceConfig, Density density, Function2 function2, float f3, Continuation continuation) {
        super(2, continuation);
        this.f31676m = carouselSwipeableState;
        this.f31677n = map;
        this.f31678o = resistanceConfig;
        this.f31679p = density;
        this.f31680q = function2;
        this.f31681r = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CarouselSwipeableKt$carouselSwipeable$3$3$1(this.f31676m, this.f31677n, this.f31678o, this.f31679p, this.f31680q, this.f31681r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CarouselSwipeableKt$carouselSwipeable$3$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f31675l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Map mapM24328m = this.f31676m.m24328m();
            this.f31676m.m24321B(this.f31677n);
            this.f31676m.m24322E(this.f31678o);
            CarouselSwipeableState carouselSwipeableState = this.f31676m;
            final Map map = this.f31677n;
            final Function2 function2 = this.f31680q;
            final Density density = this.f31679p;
            carouselSwipeableState.m24323F(new Function2<Float, Float, Float>() { // from class: androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$3$3$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final Float m24300b(float f3, float f4) {
                    return Float.valueOf(((ThresholdConfig) function2.invoke(MapsKt.m151207l(map, Float.valueOf(f3)), MapsKt.m151207l(map, Float.valueOf(f4)))).mo24355a(density, f3, f4));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    return m24300b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                }
            });
            this.f31676m.m24324G(this.f31679p.mo4383D1(this.f31681r));
            CarouselSwipeableState carouselSwipeableState2 = this.f31676m;
            Map map2 = this.f31677n;
            this.f31675l = 1;
            if (carouselSwipeableState2.m24320A(mapM24328m, map2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
