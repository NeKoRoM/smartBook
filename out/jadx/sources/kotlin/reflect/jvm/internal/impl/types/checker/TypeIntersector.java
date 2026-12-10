package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TypeIntersector {

    /* JADX INFO: renamed from: a */
    public static final TypeIntersector f179941a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class ResultNullability {

        /* JADX INFO: renamed from: b */
        public static final ResultNullability f179942b = new START("START", 0);

        /* JADX INFO: renamed from: c */
        public static final ResultNullability f179943c = new ACCEPT_NULL("ACCEPT_NULL", 1);

        /* JADX INFO: renamed from: d */
        public static final ResultNullability f179944d = new UNKNOWN("UNKNOWN", 2);

        /* JADX INFO: renamed from: f */
        public static final ResultNullability f179945f = new NOT_NULL("NOT_NULL", 3);

        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ ResultNullability[] f179946g = m157544a();

        /* JADX INFO: loaded from: classes10.dex */
        static final class ACCEPT_NULL extends ResultNullability {
            ACCEPT_NULL(String str, int i3) {
                super(str, i3, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            /* JADX INFO: renamed from: b */
            public ResultNullability mo157545b(UnwrappedType nextType) {
                Intrinsics.m151744j(nextType, "nextType");
                return m157546c(nextType);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        static final class NOT_NULL extends ResultNullability {
            NOT_NULL(String str, int i3) {
                super(str, i3, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public NOT_NULL mo157545b(UnwrappedType nextType) {
                Intrinsics.m151744j(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        static final class START extends ResultNullability {
            START(String str, int i3) {
                super(str, i3, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            /* JADX INFO: renamed from: b */
            public ResultNullability mo157545b(UnwrappedType nextType) {
                Intrinsics.m151744j(nextType, "nextType");
                return m157546c(nextType);
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        static final class UNKNOWN extends ResultNullability {
            UNKNOWN(String str, int i3) {
                super(str, i3, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            /* JADX INFO: renamed from: b */
            public ResultNullability mo157545b(UnwrappedType nextType) {
                Intrinsics.m151744j(nextType, "nextType");
                ResultNullability resultNullabilityM157546c = m157546c(nextType);
                return resultNullabilityM157546c == ResultNullability.f179943c ? this : resultNullabilityM157546c;
            }
        }

        private ResultNullability(String str, int i3) {
            super(str, i3);
        }

        public /* synthetic */ ResultNullability(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i3);
        }

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ ResultNullability[] m157544a() {
            return new ResultNullability[]{f179942b, f179943c, f179944d, f179945f};
        }

        public static ResultNullability valueOf(String str) {
            return (ResultNullability) Enum.valueOf(ResultNullability.class, str);
        }

        public static ResultNullability[] values() {
            return (ResultNullability[]) f179946g.clone();
        }

        /* JADX INFO: renamed from: b */
        public abstract ResultNullability mo157545b(UnwrappedType unwrappedType);

        /* JADX INFO: renamed from: c */
        protected final ResultNullability m157546c(UnwrappedType unwrappedType) {
            Intrinsics.m151744j(unwrappedType, "<this>");
            if (unwrappedType.mo153952K0()) {
                return f179943c;
            }
            if ((unwrappedType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) unwrappedType).m157173V0() instanceof StubTypeForBuilderInference)) {
                return f179945f;
            }
            if (!(unwrappedType instanceof StubTypeForBuilderInference) && NullabilityChecker.f179935a.m157528a(unwrappedType)) {
                return f179945f;
            }
            return f179944d;
        }
    }

    private TypeIntersector() {
    }

    /* JADX INFO: renamed from: b */
    private final Collection m157540b(Collection collection, Function2 function2) {
        ArrayList<SimpleType> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics.m151743i(it, "filteredTypes.iterator()");
        while (it.hasNext()) {
            SimpleType upper = (SimpleType) it.next();
            if (!arrayList.isEmpty()) {
                for (SimpleType lower : arrayList) {
                    if (lower != upper) {
                        Intrinsics.m151743i(lower, "lower");
                        Intrinsics.m151743i(upper, "upper");
                        if (((Boolean) function2.invoke(lower, upper)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private final SimpleType m157541d(final Set set) {
        if (set.size() == 1) {
            return (SimpleType) CollectionsKt.m151110X0(set);
        }
        new Function0<String>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "This collections cannot be empty! input types: " + CollectionsKt.m151091E0(set, null, null, null, 0, null, null, 63, null);
            }
        };
        Set set2 = set;
        Collection collectionM157540b = m157540b(set2, new C25097x702eebb8(this));
        collectionM157540b.isEmpty();
        SimpleType simpleTypeM156591b = IntegerLiteralTypeConstructor.f179244f.m156591b(collectionM157540b);
        if (simpleTypeM156591b != null) {
            return simpleTypeM156591b;
        }
        Collection collectionM157540b2 = m157540b(collectionM157540b, new C25098xc97d8c34(NewKotlinTypeChecker.f179929b.m157523a()));
        collectionM157540b2.isEmpty();
        return collectionM157540b2.size() < 2 ? (SimpleType) CollectionsKt.m151110X0(collectionM157540b2) : new IntersectionTypeConstructor(set2).m157210g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final boolean m157542e(KotlinType kotlinType, KotlinType kotlinType2) {
        NewKotlinTypeCheckerImpl newKotlinTypeCheckerImplM157523a = NewKotlinTypeChecker.f179929b.m157523a();
        return newKotlinTypeCheckerImplM157523a.mo157493d(kotlinType, kotlinType2) && !newKotlinTypeCheckerImplM157523a.mo157493d(kotlinType2, kotlinType);
    }

    /* JADX INFO: renamed from: c */
    public final SimpleType m157543c(List types) {
        Intrinsics.m151744j(types, "types");
        types.size();
        ArrayList<SimpleType> arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            SimpleType simpleType = (SimpleType) it.next();
            if (simpleType.mo156539J0() instanceof IntersectionTypeConstructor) {
                Collection collectionMo152897i = simpleType.mo156539J0().mo152897i();
                Intrinsics.m151743i(collectionMo152897i, "type.constructor.supertypes");
                Collection<KotlinType> collection = collectionMo152897i;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(collection, 10));
                for (KotlinType it2 : collection) {
                    Intrinsics.m151743i(it2, "it");
                    SimpleType simpleTypeM157205d = FlexibleTypesKt.m157205d(it2);
                    if (simpleType.mo153952K0()) {
                        simpleTypeM157205d = simpleTypeM157205d.mo153881N0(true);
                    }
                    arrayList2.add(simpleTypeM157205d);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(simpleType);
            }
        }
        ResultNullability resultNullabilityMo157545b = ResultNullability.f179942b;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            resultNullabilityMo157545b = resultNullabilityMo157545b.mo157545b((UnwrappedType) it3.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (SimpleType simpleTypeM157259i : arrayList) {
            if (resultNullabilityMo157545b == ResultNullability.f179945f) {
                if (simpleTypeM157259i instanceof NewCapturedType) {
                    simpleTypeM157259i = SpecialTypesKt.m157261k((NewCapturedType) simpleTypeM157259i);
                }
                simpleTypeM157259i = SpecialTypesKt.m157259i(simpleTypeM157259i, false, 1, null);
            }
            linkedHashSet.add(simpleTypeM157259i);
        }
        List list = types;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((SimpleType) it4.next()).mo156538I0());
        }
        Iterator it5 = arrayList3.iterator();
        if (!it5.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it5.next();
        while (it5.hasNext()) {
            next = ((TypeAttributes) next).m157300k((TypeAttributes) it5.next());
        }
        return m157541d(linkedHashSet).mo153883P0((TypeAttributes) next);
    }
}
