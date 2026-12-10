package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class SliderKt$RangeSlider$2$2$1 extends FunctionReferenceImpl implements Function1<Float, Float> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ClosedFloatingPointRange f14098b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Ref.FloatRef f14099c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Ref.FloatRef f14100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SliderKt$RangeSlider$2$2$1(ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
        this.f14098b = closedFloatingPointRange;
        this.f14099c = floatRef;
        this.f14100d = floatRef2;
    }

    /* JADX INFO: renamed from: M */
    public final Float m10067M(float f3) {
        return Float.valueOf(SliderKt$RangeSlider$2.m10064g(this.f14098b, this.f14099c, this.f14100d, f3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m10067M(((Number) obj).floatValue());
    }
}
