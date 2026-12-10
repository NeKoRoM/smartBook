package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1 */
/* JADX INFO: loaded from: classes8.dex */
final class C25101x8e300b6 extends Lambda implements Function1<DescriptorRendererOptions, Unit> {

    /* JADX INFO: renamed from: g */
    public static final C25101x8e300b6 f180104g = new C25101x8e300b6();

    C25101x8e300b6() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m157644b(DescriptorRendererOptions withOptions) {
        Intrinsics.m151744j(withOptions, "$this$withOptions");
        withOptions.mo156202o(ClassifierNamePolicy.FULLY_QUALIFIED.f179044a);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m157644b((DescriptorRendererOptions) obj);
        return Unit.f175455a;
    }
}
