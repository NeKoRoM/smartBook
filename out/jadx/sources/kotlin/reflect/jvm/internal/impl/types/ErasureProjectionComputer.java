package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

/* JADX INFO: loaded from: classes10.dex */
public class ErasureProjectionComputer {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TypeProjection m157191b(ErasureProjectionComputer erasureProjectionComputer, TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType kotlinType, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i3 & 8) != 0) {
            kotlinType = typeParameterUpperBoundEraser.m157346c(typeParameterDescriptor, erasureTypeAttributes);
        }
        return erasureProjectionComputer.mo153868a(typeParameterDescriptor, erasureTypeAttributes, typeParameterUpperBoundEraser, kotlinType);
    }

    /* JADX INFO: renamed from: a */
    public TypeProjection mo153868a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType erasedUpperBound) {
        Intrinsics.m151744j(parameter, "parameter");
        Intrinsics.m151744j(typeAttr, "typeAttr");
        Intrinsics.m151744j(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.m151744j(erasedUpperBound, "erasedUpperBound");
        return new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound);
    }
}
