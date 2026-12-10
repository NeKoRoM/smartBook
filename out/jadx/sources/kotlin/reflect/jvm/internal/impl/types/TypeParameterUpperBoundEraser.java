package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.checker.IntersectionTypeKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class TypeParameterUpperBoundEraser {

    /* JADX INFO: renamed from: f */
    public static final Companion f179869f = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final ErasureProjectionComputer f179870a;

    /* JADX INFO: renamed from: b */
    private final TypeParameterErasureOptions f179871b;

    /* JADX INFO: renamed from: c */
    private final LockBasedStorageManager f179872c;

    /* JADX INFO: renamed from: d */
    private final Lazy f179873d;

    /* JADX INFO: renamed from: e */
    private final MemoizedFunctionToNotNull f179874e;

    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:20:0x008a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0094  */
        /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:48:0x0122  */
        /* JADX WARN: Code duplicated, block: B:52:0x012c  */
        /* JADX WARN: Code duplicated, block: B:57:0x0142  */
        /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
        /* JADX INFO: renamed from: a */
        public final KotlinType m157347a(KotlinType kotlinType, TypeSubstitutor substitutor, Set set, boolean z2) {
            UnwrappedType unwrappedTypeM157361f;
            boolean z3;
            KotlinType type;
            boolean z4;
            KotlinType type2;
            boolean z5;
            KotlinType type3;
            Intrinsics.m151744j(kotlinType, "<this>");
            Intrinsics.m151744j(substitutor, "substitutor");
            UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
            if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
                FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo157219M0;
                SimpleType simpleTypeM157194R0 = flexibleType.m157194R0();
                if (!simpleTypeM157194R0.mo156539J0().getParameters().isEmpty() && simpleTypeM157194R0.mo156539J0().mo152538d() != null) {
                    List parameters = simpleTypeM157194R0.mo156539J0().getParameters();
                    Intrinsics.m151743i(parameters, "constructor.parameters");
                    List<TypeParameterDescriptor> list = parameters;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor : list) {
                        TypeProjection starProjectionImpl = (TypeProjection) CollectionsKt.m151154x0(kotlinType.mo156537H0(), typeParameterDescriptor.getIndex());
                        if (!z2 || starProjectionImpl == null || (type3 = starProjectionImpl.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (starProjectionImpl != null || z5) {
                                starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                            } else {
                                TypeSubstitution typeSubstitutionM157376j = substitutor.m157376j();
                                KotlinType type4 = starProjectionImpl.getType();
                                Intrinsics.m151743i(type4, "argument.type");
                                if (typeSubstitutionM157376j.mo153873e(type4) == null) {
                                    starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                                }
                            }
                        } else {
                            Intrinsics.m151743i(type3, "type");
                            if (TypeUtilsKt.m157604e(type3)) {
                                if (set == null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (starProjectionImpl != null) {
                                    starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                                } else {
                                    starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
                                }
                            }
                        }
                        arrayList.add(starProjectionImpl);
                    }
                    simpleTypeM157194R0 = TypeSubstitutionKt.m157361f(simpleTypeM157194R0, arrayList, null, 2, null);
                }
                SimpleType simpleTypeM157195S0 = flexibleType.m157195S0();
                if (!simpleTypeM157195S0.mo156539J0().getParameters().isEmpty() && simpleTypeM157195S0.mo156539J0().mo152538d() != null) {
                    List parameters2 = simpleTypeM157195S0.mo156539J0().getParameters();
                    Intrinsics.m151743i(parameters2, "constructor.parameters");
                    List<TypeParameterDescriptor> list2 = parameters2;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor2 : list2) {
                        TypeProjection starProjectionImpl2 = (TypeProjection) CollectionsKt.m151154x0(kotlinType.mo156537H0(), typeParameterDescriptor2.getIndex());
                        if (!z2 || starProjectionImpl2 == null || (type2 = starProjectionImpl2.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor2)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (starProjectionImpl2 != null || z4) {
                                starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                            } else {
                                TypeSubstitution typeSubstitutionM157376j2 = substitutor.m157376j();
                                KotlinType type5 = starProjectionImpl2.getType();
                                Intrinsics.m151743i(type5, "argument.type");
                                if (typeSubstitutionM157376j2.mo153873e(type5) == null) {
                                    starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                                }
                            }
                        } else {
                            Intrinsics.m151743i(type2, "type");
                            if (TypeUtilsKt.m157604e(type2)) {
                                if (set == null) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (starProjectionImpl2 != null) {
                                    starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                                } else {
                                    starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor2);
                                }
                            }
                        }
                        arrayList2.add(starProjectionImpl2);
                    }
                    simpleTypeM157195S0 = TypeSubstitutionKt.m157361f(simpleTypeM157195S0, arrayList2, null, 2, null);
                }
                unwrappedTypeM157361f = KotlinTypeFactory.m157223d(simpleTypeM157194R0, simpleTypeM157195S0);
            } else {
                if (!(unwrappedTypeMo157219M0 instanceof SimpleType)) {
                    throw new NoWhenBranchMatchedException();
                }
                SimpleType simpleType = (SimpleType) unwrappedTypeMo157219M0;
                if (simpleType.mo156539J0().getParameters().isEmpty() || simpleType.mo156539J0().mo152538d() == null) {
                    unwrappedTypeM157361f = simpleType;
                } else {
                    List parameters3 = simpleType.mo156539J0().getParameters();
                    Intrinsics.m151743i(parameters3, "constructor.parameters");
                    List<TypeParameterDescriptor> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list3, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor3 : list3) {
                        TypeProjection starProjectionImpl3 = (TypeProjection) CollectionsKt.m151154x0(kotlinType.mo156537H0(), typeParameterDescriptor3.getIndex());
                        if (!z2 || starProjectionImpl3 == null || (type = starProjectionImpl3.getType()) == null) {
                            if (set == null && set.contains(typeParameterDescriptor3)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (starProjectionImpl3 != null || z3) {
                                starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                            } else {
                                TypeSubstitution typeSubstitutionM157376j3 = substitutor.m157376j();
                                KotlinType type6 = starProjectionImpl3.getType();
                                Intrinsics.m151743i(type6, "argument.type");
                                if (typeSubstitutionM157376j3.mo153873e(type6) == null) {
                                    starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                                }
                            }
                        } else {
                            Intrinsics.m151743i(type, "type");
                            if (TypeUtilsKt.m157604e(type)) {
                                if (set == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (starProjectionImpl3 != null) {
                                    starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                                } else {
                                    starProjectionImpl3 = new StarProjectionImpl(typeParameterDescriptor3);
                                }
                            }
                        }
                        arrayList3.add(starProjectionImpl3);
                    }
                    unwrappedTypeM157361f = TypeSubstitutionKt.m157361f(simpleType, arrayList3, null, 2, null);
                }
            }
            KotlinType kotlinTypeM157379n = substitutor.m157379n(TypeWithEnhancementKt.m157412b(unwrappedTypeM157361f, unwrappedTypeMo157219M0), Variance.OUT_VARIANCE);
            Intrinsics.m151743i(kotlinTypeM157379n, "substitutor.safeSubstitu…s, Variance.OUT_VARIANCE)");
            return kotlinTypeM157379n;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    static final class DataToEraseUpperBound {

        /* JADX INFO: renamed from: a */
        private final TypeParameterDescriptor f179875a;

        /* JADX INFO: renamed from: b */
        private final ErasureTypeAttributes f179876b;

        public DataToEraseUpperBound(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
            Intrinsics.m151744j(typeParameter, "typeParameter");
            Intrinsics.m151744j(typeAttr, "typeAttr");
            this.f179875a = typeParameter;
            this.f179876b = typeAttr;
        }

        /* JADX INFO: renamed from: a */
        public final ErasureTypeAttributes m157348a() {
            return this.f179876b;
        }

        /* JADX INFO: renamed from: b */
        public final TypeParameterDescriptor m157349b() {
            return this.f179875a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof DataToEraseUpperBound)) {
                return false;
            }
            DataToEraseUpperBound dataToEraseUpperBound = (DataToEraseUpperBound) obj;
            return Intrinsics.m151739e(dataToEraseUpperBound.f179875a, this.f179875a) && Intrinsics.m151739e(dataToEraseUpperBound.f179876b, this.f179876b);
        }

        public int hashCode() {
            int iHashCode = this.f179875a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f179876b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f179875a + ", typeAttr=" + this.f179876b + ')';
        }
    }

    public TypeParameterUpperBoundEraser(ErasureProjectionComputer projectionComputer, TypeParameterErasureOptions options) {
        Intrinsics.m151744j(projectionComputer, "projectionComputer");
        Intrinsics.m151744j(options, "options");
        this.f179870a = projectionComputer;
        this.f179871b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f179872c = lockBasedStorageManager;
        this.f179873d = LazyKt.m150666b(new Function0<ErrorType>() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$erroneousErasedBound$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ErrorType invoke() {
                return ErrorUtils.m157577d(ErrorTypeKind.f180073y0, this.f179877g.toString());
            }
        });
        MemoizedFunctionToNotNull memoizedFunctionToNotNullMo157062i = lockBasedStorageManager.mo157062i(new Function1<DataToEraseUpperBound, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$getErasedUpperBound$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke(TypeParameterUpperBoundEraser.DataToEraseUpperBound dataToEraseUpperBound) {
                return this.f179878g.m157343d(dataToEraseUpperBound.m157349b(), dataToEraseUpperBound.m157348a());
            }
        });
        Intrinsics.m151743i(memoizedFunctionToNotNullMo157062i, "storage.createMemoizedFu…ameter, typeAttr) }\n    }");
        this.f179874e = memoizedFunctionToNotNullMo157062i;
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i3 & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }

    /* JADX INFO: renamed from: b */
    private final KotlinType m157342b(ErasureTypeAttributes erasureTypeAttributes) {
        KotlinType kotlinTypeM157624y;
        SimpleType simpleTypeMo153835a = erasureTypeAttributes.mo153835a();
        return (simpleTypeMo153835a == null || (kotlinTypeM157624y = TypeUtilsKt.m157624y(simpleTypeMo153835a)) == null) ? m157344e() : kotlinTypeM157624y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final KotlinType m157343d(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        TypeProjection typeProjectionMo153868a;
        Set setMo153837c = erasureTypeAttributes.mo153837c();
        if (setMo153837c != null && setMo153837c.contains(typeParameterDescriptor.mo152665a())) {
            return m157342b(erasureTypeAttributes);
        }
        SimpleType simpleTypeMo152678r = typeParameterDescriptor.mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "typeParameter.defaultType");
        Set<TypeParameterDescriptor> setM157606g = TypeUtilsKt.m157606g(simpleTypeMo152678r, setMo153837c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(setM157606g, 10)), 16));
        for (TypeParameterDescriptor typeParameterDescriptor2 : setM157606g) {
            if (setMo153837c == null || !setMo153837c.contains(typeParameterDescriptor2)) {
                typeProjectionMo153868a = this.f179870a.mo153868a(typeParameterDescriptor2, erasureTypeAttributes, this, m157346c(typeParameterDescriptor2, erasureTypeAttributes.mo153838d(typeParameterDescriptor)));
            } else {
                typeProjectionMo153868a = TypeUtils.m157405t(typeParameterDescriptor2, erasureTypeAttributes);
                Intrinsics.m151743i(typeProjectionMo153868a, "makeStarProjection(it, typeAttr)");
            }
            Pair pairM150704a = TuplesKt.m150704a(typeParameterDescriptor2.mo152527m(), typeProjectionMo153868a);
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        TypeSubstitutor typeSubstitutorM157368g = TypeSubstitutor.m157368g(TypeConstructorSubstitution.Companion.m157334e(TypeConstructorSubstitution.f179864c, linkedHashMap, false, 2, null));
        Intrinsics.m151743i(typeSubstitutorM157368g, "create(TypeConstructorSu…ap(erasedTypeParameters))");
        List upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m151743i(upperBounds, "typeParameter.upperBounds");
        Set setM157345f = m157345f(typeSubstitutorM157368g, upperBounds, erasureTypeAttributes);
        if (setM157345f.isEmpty()) {
            return m157342b(erasureTypeAttributes);
        }
        if (!this.f179871b.m157339a()) {
            if (setM157345f.size() == 1) {
                return (KotlinType) CollectionsKt.m151110X0(setM157345f);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listO1 = CollectionsKt.m151137o1(setM157345f);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO1, 10));
        Iterator it = listO1.iterator();
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).mo157219M0());
        }
        return IntersectionTypeKt.m157491a(arrayList);
    }

    /* JADX INFO: renamed from: e */
    private final ErrorType m157344e() {
        return (ErrorType) this.f179873d.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final Set m157345f(TypeSubstitutor typeSubstitutor, List list, ErasureTypeAttributes erasureTypeAttributes) {
        Set setB = SetsKt.m151239b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinType kotlinType = (KotlinType) it.next();
            ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
            if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
                setB.add(f179869f.m157347a(kotlinType, typeSubstitutor, erasureTypeAttributes.mo153837c(), this.f179871b.m157340b()));
            } else if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
                Set setMo153837c = erasureTypeAttributes.mo153837c();
                if (setMo153837c == null || !setMo153837c.contains(classifierDescriptorMo152538d)) {
                    List upperBounds = ((TypeParameterDescriptor) classifierDescriptorMo152538d).getUpperBounds();
                    Intrinsics.m151743i(upperBounds, "declaration.upperBounds");
                    setB.addAll(m157345f(typeSubstitutor, upperBounds, erasureTypeAttributes));
                } else {
                    setB.add(m157342b(erasureTypeAttributes));
                }
            }
            if (!this.f179871b.m157339a()) {
                break;
            }
        }
        return SetsKt.m151238a(setB);
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType m157346c(TypeParameterDescriptor typeParameter, ErasureTypeAttributes typeAttr) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        Intrinsics.m151744j(typeAttr, "typeAttr");
        Object objInvoke = this.f179874e.invoke(new DataToEraseUpperBound(typeParameter, typeAttr));
        Intrinsics.m151743i(objInvoke, "getErasedUpperBound(Data…typeParameter, typeAttr))");
        return (KotlinType) objInvoke;
    }
}
