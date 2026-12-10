package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;

/* JADX INFO: loaded from: classes13.dex */
public abstract class FlexibleType extends UnwrappedType implements FlexibleTypeMarker {

    /* JADX INFO: renamed from: c */
    private final SimpleType f179782c;

    /* JADX INFO: renamed from: d */
    private final SimpleType f179783d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexibleType(SimpleType lowerBound, SimpleType upperBound) {
        super(null);
        Intrinsics.m151744j(lowerBound, "lowerBound");
        Intrinsics.m151744j(upperBound, "upperBound");
        this.f179782c = lowerBound;
        this.f179783d = upperBound;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: H0 */
    public List mo156537H0() {
        return mo153884Q0().mo156537H0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return mo153884Q0().mo156538I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo156539J0() {
        return mo153884Q0().mo156539J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return mo153884Q0().mo153952K0();
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract SimpleType mo153884Q0();

    /* JADX INFO: renamed from: R0 */
    public final SimpleType m157194R0() {
        return this.f179782c;
    }

    /* JADX INFO: renamed from: S0 */
    public final SimpleType m157195S0() {
        return this.f179783d;
    }

    /* JADX INFO: renamed from: T0 */
    public abstract String mo153885T0(DescriptorRenderer descriptorRenderer, DescriptorRendererOptions descriptorRendererOptions);

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: q */
    public MemberScope mo153889q() {
        return mo153884Q0().mo153889q();
    }

    public String toString() {
        return DescriptorRenderer.f179056j.mo156052w(this);
    }
}
