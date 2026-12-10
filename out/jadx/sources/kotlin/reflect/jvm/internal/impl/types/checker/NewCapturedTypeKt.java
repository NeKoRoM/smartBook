package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewCapturedTypeKt {
    /* JADX INFO: renamed from: a */
    private static final List m157518a(UnwrappedType unwrappedType, CaptureStatus captureStatus) {
        if (unwrappedType.mo156537H0().size() != unwrappedType.mo156539J0().getParameters().size()) {
            return null;
        }
        List listMo156537H0 = unwrappedType.mo156537H0();
        List list = listMo156537H0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TypeProjection) it.next()).mo157264c() != Variance.INVARIANT) {
                    List parameters = unwrappedType.mo156539J0().getParameters();
                    Intrinsics.m151743i(parameters, "type.constructor.parameters");
                    List<Pair> listY1 = CollectionsKt.m151157y1(list, parameters);
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listY1, 10));
                    for (Pair pair : listY1) {
                        TypeProjection typeProjectionM157600a = (TypeProjection) pair.getFirst();
                        TypeParameterDescriptor parameter = (TypeParameterDescriptor) pair.getSecond();
                        if (typeProjectionM157600a.mo157264c() != Variance.INVARIANT) {
                            UnwrappedType unwrappedTypeMo157219M0 = (typeProjectionM157600a.mo157263b() || typeProjectionM157600a.mo157264c() != Variance.IN_VARIANCE) ? null : typeProjectionM157600a.getType().mo157219M0();
                            Intrinsics.m151743i(parameter, "parameter");
                            typeProjectionM157600a = TypeUtilsKt.m157600a(new NewCapturedType(captureStatus, unwrappedTypeMo157219M0, typeProjectionM157600a, parameter));
                        }
                        arrayList.add(typeProjectionM157600a);
                    }
                    TypeSubstitutor typeSubstitutorM157353c = TypeConstructorSubstitution.f179864c.m157336b(unwrappedType.mo156539J0(), arrayList).m157353c();
                    int size = listMo156537H0.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        TypeProjection typeProjection = (TypeProjection) listMo156537H0.get(i3);
                        TypeProjection typeProjection2 = (TypeProjection) arrayList.get(i3);
                        if (typeProjection.mo157264c() != Variance.INVARIANT) {
                            List upperBounds = ((TypeParameterDescriptor) unwrappedType.mo156539J0().getParameters().get(i3)).getUpperBounds();
                            Intrinsics.m151743i(upperBounds, "type.constructor.parameters[index].upperBounds");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.Default.f179910a.mo157159a(typeSubstitutorM157353c.m157379n((KotlinType) it2.next(), Variance.INVARIANT).mo157219M0()));
                            }
                            if (!typeProjection.mo157263b() && typeProjection.mo157264c() == Variance.OUT_VARIANCE) {
                                arrayList2.add(KotlinTypePreparator.Default.f179910a.mo157159a(typeProjection.getType().mo157219M0()));
                            }
                            KotlinType type = typeProjection2.getType();
                            Intrinsics.m151742h(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((NewCapturedType) type).mo156539J0().m157516j(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final SimpleType m157519b(SimpleType type, CaptureStatus status) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(status, "status");
        List listM157518a = m157518a(type, status);
        if (listM157518a != null) {
            return m157520c(type, listM157518a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static final SimpleType m157520c(UnwrappedType unwrappedType, List list) {
        return KotlinTypeFactory.m157229j(unwrappedType.mo156538I0(), unwrappedType.mo156539J0(), list, unwrappedType.mo153952K0(), null, 16, null);
    }
}
