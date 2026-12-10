package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class DynamicType extends FlexibleType implements DynamicTypeMarker {

    /* JADX INFO: renamed from: f */
    private final TypeAttributes f179778f;

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicType(KotlinBuiltIns builtIns, TypeAttributes attributes) {
        Intrinsics.m151744j(builtIns, "builtIns");
        Intrinsics.m151744j(attributes, "attributes");
        SimpleType simpleTypeM152425H = builtIns.m152425H();
        Intrinsics.m151743i(simpleTypeM152425H, "builtIns.nothingType");
        SimpleType simpleTypeM152426I = builtIns.m152426I();
        Intrinsics.m151743i(simpleTypeM152426I, "builtIns.nullableAnyType");
        super(simpleTypeM152425H, simpleTypeM152426I);
        this.f179778f = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes mo156538I0() {
        return this.f179778f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType, kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: K0 */
    public boolean mo153952K0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: Q0 */
    public SimpleType mo153884Q0() {
        return m157195S0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.FlexibleType
    /* JADX INFO: renamed from: T0 */
    public String mo153885T0(DescriptorRenderer renderer, DescriptorRendererOptions options) {
        Intrinsics.m151744j(renderer, "renderer");
        Intrinsics.m151744j(options, "options");
        return "dynamic";
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public DynamicType mo153881N0(boolean z2) {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public DynamicType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public DynamicType mo153883P0(TypeAttributes newAttributes) {
        Intrinsics.m151744j(newAttributes, "newAttributes");
        return new DynamicType(TypeUtilsKt.m157608i(mo153884Q0()), newAttributes);
    }
}
