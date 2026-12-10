package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes4.dex */
public final class RawProjectionComputer extends ErasureProjectionComputer {

    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f177721a;

        static {
            int[] iArr = new int[JavaTypeFlexibility.values().length];
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f177721a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer
    /* JADX INFO: renamed from: a */
    public TypeProjection mo153868a(TypeParameterDescriptor parameter, ErasureTypeAttributes typeAttr, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, KotlinType erasedUpperBound) {
        TypeProjection typeProjectionImpl;
        Intrinsics.m151744j(parameter, "parameter");
        Intrinsics.m151744j(typeAttr, "typeAttr");
        Intrinsics.m151744j(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.m151744j(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof JavaTypeAttributes)) {
            return super.mo153868a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        JavaTypeAttributes javaTypeAttributesM153845l = (JavaTypeAttributes) typeAttr;
        if (!javaTypeAttributesM153845l.m153842i()) {
            javaTypeAttributesM153845l = javaTypeAttributesM153845l.m153845l(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i3 = WhenMappings.f177721a[javaTypeAttributesM153845l.m153840g().ordinal()];
        if (i3 == 1) {
            return new TypeProjectionImpl(Variance.INVARIANT, erasedUpperBound);
        }
        if (i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (parameter.mo152677j().m157416b()) {
            List parameters = erasedUpperBound.mo156539J0().getParameters();
            Intrinsics.m151743i(parameters, "erasedUpperBound.constructor.parameters");
            typeProjectionImpl = !parameters.isEmpty() ? new TypeProjectionImpl(Variance.OUT_VARIANCE, erasedUpperBound) : TypeUtils.m157405t(parameter, javaTypeAttributesM153845l);
        } else {
            typeProjectionImpl = new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtilsKt.m156621j(parameter).m152425H());
        }
        Intrinsics.m151743i(typeProjectionImpl, "{\n                if (!p…          }\n            }");
        return typeProjectionImpl;
    }
}
