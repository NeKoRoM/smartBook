package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public abstract class AbstractSignatureParts<TAnnotation> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    static final class TypeAndDefaultQualifiers {

        /* JADX INFO: renamed from: a */
        private final KotlinTypeMarker f177735a;

        /* JADX INFO: renamed from: b */
        private final JavaTypeQualifiersByElementType f177736b;

        /* JADX INFO: renamed from: c */
        private final TypeParameterMarker f177737c;

        public TypeAndDefaultQualifiers(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, TypeParameterMarker typeParameterMarker) {
            this.f177735a = kotlinTypeMarker;
            this.f177736b = javaTypeQualifiersByElementType;
            this.f177737c = typeParameterMarker;
        }

        /* JADX INFO: renamed from: a */
        public final JavaTypeQualifiersByElementType m153925a() {
            return this.f177736b;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinTypeMarker m153926b() {
            return this.f177735a;
        }

        /* JADX INFO: renamed from: c */
        public final TypeParameterMarker m153927c() {
            return this.f177737c;
        }
    }

    /* JADX INFO: renamed from: B */
    private final NullabilityQualifierWithMigrationStatus m153896B(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus == null) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus2 == null) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.m153964d() && !nullabilityQualifierWithMigrationStatus2.m153964d()) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus.m153964d() || !nullabilityQualifierWithMigrationStatus2.m153964d()) {
            return (nullabilityQualifierWithMigrationStatus.m153963c().compareTo(nullabilityQualifierWithMigrationStatus2.m153963c()) >= 0 && nullabilityQualifierWithMigrationStatus.m153963c().compareTo(nullabilityQualifierWithMigrationStatus2.m153963c()) > 0) ? nullabilityQualifierWithMigrationStatus : nullabilityQualifierWithMigrationStatus2;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: C */
    private final List m153897C(KotlinTypeMarker kotlinTypeMarker) {
        final TypeSystemContext typeSystemContextMo153920v = mo153920v();
        return m153902f(new TypeAndDefaultQualifiers(kotlinTypeMarker, m153899c(kotlinTypeMarker, mo153913n()), null), new Function1<TypeAndDefaultQualifiers, Iterable<? extends TypeAndDefaultQualifiers>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$toIndexed$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Iterable invoke(AbstractSignatureParts.TypeAndDefaultQualifiers it) {
                TypeConstructorMarker typeConstructorMarkerMo156452D;
                List listMo156526x0;
                AbstractSignatureParts.TypeAndDefaultQualifiers typeAndDefaultQualifiers;
                FlexibleTypeMarker flexibleTypeMarkerMo156458G;
                Intrinsics.m151744j(it, "it");
                if (this.f177742g.mo153919u()) {
                    KotlinTypeMarker kotlinTypeMarkerM153926b = it.m153926b();
                    if (((kotlinTypeMarkerM153926b == null || (flexibleTypeMarkerMo156458G = typeSystemContextMo153920v.mo156458G(kotlinTypeMarkerM153926b)) == null) ? null : typeSystemContextMo153920v.mo156512q0(flexibleTypeMarkerMo156458G)) != null) {
                        return null;
                    }
                }
                KotlinTypeMarker kotlinTypeMarkerM153926b2 = it.m153926b();
                if (kotlinTypeMarkerM153926b2 == null || (typeConstructorMarkerMo156452D = typeSystemContextMo153920v.mo156452D(kotlinTypeMarkerM153926b2)) == null || (listMo156526x0 = typeSystemContextMo153920v.mo156526x0(typeConstructorMarkerMo156452D)) == null) {
                    return null;
                }
                List list = listMo156526x0;
                List listMo156482b0 = typeSystemContextMo153920v.mo156482b0(it.m153926b());
                TypeSystemContext typeSystemContext = typeSystemContextMo153920v;
                AbstractSignatureParts abstractSignatureParts = this.f177742g;
                Iterator it2 = list.iterator();
                Iterator it3 = listMo156482b0.iterator();
                ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m151055y(list, 10), CollectionsKt.m151055y(listMo156482b0, 10)));
                while (it2.hasNext() && it3.hasNext()) {
                    Object next = it2.next();
                    TypeArgumentMarker typeArgumentMarker = (TypeArgumentMarker) it3.next();
                    TypeParameterMarker typeParameterMarker = (TypeParameterMarker) next;
                    if (typeSystemContext.mo156505n(typeArgumentMarker)) {
                        typeAndDefaultQualifiers = new AbstractSignatureParts.TypeAndDefaultQualifiers(null, it.m153925a(), typeParameterMarker);
                    } else {
                        KotlinTypeMarker kotlinTypeMarkerMo156469Q = typeSystemContext.mo156469Q(typeArgumentMarker);
                        typeAndDefaultQualifiers = new AbstractSignatureParts.TypeAndDefaultQualifiers(kotlinTypeMarkerMo156469Q, abstractSignatureParts.m153899c(kotlinTypeMarkerMo156469Q, it.m153925a()), typeParameterMarker);
                    }
                    arrayList.add(typeAndDefaultQualifiers);
                }
                return arrayList;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m153899c(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return mo153909i().m153332c(javaTypeQualifiersByElementType, mo153910j(kotlinTypeMarker));
    }

    /* JADX INFO: renamed from: d */
    private final JavaTypeQualifiers m153900d(KotlinTypeMarker kotlinTypeMarker) {
        NullabilityQualifier nullabilityQualifierM153905t;
        NullabilityQualifier nullabilityQualifierM153905t2 = m153905t(kotlinTypeMarker);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifierM153905t2 == null) {
            KotlinTypeMarker kotlinTypeMarkerMo153916q = mo153916q(kotlinTypeMarker);
            nullabilityQualifierM153905t = kotlinTypeMarkerMo153916q != null ? m153905t(kotlinTypeMarkerMo153916q) : null;
        } else {
            nullabilityQualifierM153905t = nullabilityQualifierM153905t2;
        }
        TypeSystemContext typeSystemContextMo153920v = mo153920v();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f176642a;
        if (javaToKotlinClassMap.m152578l(mo153918s(typeSystemContextMo153920v.mo156466N(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.READ_ONLY;
        } else if (javaToKotlinClassMap.m152577k(mo153918s(typeSystemContextMo153920v.mo156507o(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.MUTABLE;
        }
        return new JavaTypeQualifiers(nullabilityQualifierM153905t, mutabilityQualifier, mo153920v().mo156456F(kotlinTypeMarker) || mo153906A(kotlinTypeMarker), nullabilityQualifierM153905t != nullabilityQualifierM153905t2);
    }

    /* JADX INFO: renamed from: e */
    private final JavaTypeQualifiers m153901e(final TypeAndDefaultQualifiers typeAndDefaultQualifiers) {
        List listN;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153396d;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153904k;
        KotlinTypeMarker kotlinTypeMarkerM153926b;
        TypeConstructorMarker typeConstructorMarkerMo156452D;
        if (typeAndDefaultQualifiers.m153926b() == null) {
            TypeSystemContext typeSystemContextMo153920v = mo153920v();
            TypeParameterMarker typeParameterMarkerM153927c = typeAndDefaultQualifiers.m153927c();
            if ((typeParameterMarkerM153927c != null ? typeSystemContextMo153920v.mo156478Z(typeParameterMarkerM153927c) : null) == TypeVariance.IN) {
                return JavaTypeQualifiers.f177752e.m153948a();
            }
        }
        boolean z2 = false;
        boolean z3 = typeAndDefaultQualifiers.m153927c() == null;
        KotlinTypeMarker kotlinTypeMarkerM153926b2 = typeAndDefaultQualifiers.m153926b();
        if (kotlinTypeMarkerM153926b2 == null || (listN = mo153910j(kotlinTypeMarkerM153926b2)) == null) {
            listN = CollectionsKt.m151042n();
        }
        TypeSystemContext typeSystemContextMo153920v2 = mo153920v();
        KotlinTypeMarker kotlinTypeMarkerM153926b3 = typeAndDefaultQualifiers.m153926b();
        TypeParameterMarker typeParameterMarkerMo156476X = (kotlinTypeMarkerM153926b3 == null || (typeConstructorMarkerMo156452D = typeSystemContextMo153920v2.mo156452D(kotlinTypeMarkerM153926b3)) == null) ? null : typeSystemContextMo153920v2.mo156476X(typeConstructorMarkerMo156452D);
        boolean z4 = mo153912m() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (z3) {
            if (z4 || !mo153915p() || (kotlinTypeMarkerM153926b = typeAndDefaultQualifiers.m153926b()) == null || !mo153921w(kotlinTypeMarkerM153926b)) {
                listN = CollectionsKt.m151104R0(mo153911l(), listN);
            } else {
                Iterable iterableMo153911l = mo153911l();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableMo153911l) {
                    if (!mo153909i().m153338m(obj)) {
                        arrayList.add(obj);
                    }
                }
                listN = CollectionsKt.m151106T0(arrayList, listN);
            }
        }
        MutabilityQualifier mutabilityQualifierM153333e = mo153909i().m153333e(listN);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153334f = mo153909i().m153334f(listN, new Function1<TAnnotation, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$extractQualifiersFromAnnotations$annotationsNullability$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object extractNullability) {
                Intrinsics.m151744j(extractNullability, "$this$extractNullability");
                return Boolean.valueOf(this.f177740g.mo153908h(extractNullability, typeAndDefaultQualifiers.m153926b()));
            }
        });
        if (nullabilityQualifierWithMigrationStatusM153334f != null) {
            NullabilityQualifier nullabilityQualifierM153963c = nullabilityQualifierWithMigrationStatusM153334f.m153963c();
            if (nullabilityQualifierWithMigrationStatusM153334f.m153963c() == NullabilityQualifier.NOT_NULL && typeParameterMarkerMo156476X != null) {
                z2 = true;
            }
            return new JavaTypeQualifiers(nullabilityQualifierM153963c, mutabilityQualifierM153333e, z2, nullabilityQualifierWithMigrationStatusM153334f.m153964d());
        }
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeMo153912m = (z3 || z4) ? mo153912m() : AnnotationQualifierApplicabilityType.TYPE_USE;
        JavaTypeQualifiersByElementType javaTypeQualifiersByElementTypeM153925a = typeAndDefaultQualifiers.m153925a();
        JavaDefaultQualifiers javaDefaultQualifiersM153432a = javaTypeQualifiersByElementTypeM153925a != null ? javaTypeQualifiersByElementTypeM153925a.m153432a(annotationQualifierApplicabilityTypeMo153912m) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153904k2 = typeParameterMarkerMo156476X != null ? m153904k(typeParameterMarkerMo156476X) : null;
        if (nullabilityQualifierWithMigrationStatusM153904k2 == null || (nullabilityQualifierWithMigrationStatusM153396d = NullabilityQualifierWithMigrationStatus.m153961b(nullabilityQualifierWithMigrationStatusM153904k2, NullabilityQualifier.NOT_NULL, false, 2, null)) == null) {
            nullabilityQualifierWithMigrationStatusM153396d = javaDefaultQualifiersM153432a != null ? javaDefaultQualifiersM153432a.m153396d() : null;
        }
        boolean z5 = (nullabilityQualifierWithMigrationStatusM153904k2 != null ? nullabilityQualifierWithMigrationStatusM153904k2.m153963c() : null) == NullabilityQualifier.NOT_NULL || !(typeParameterMarkerMo156476X == null || javaDefaultQualifiersM153432a == null || !javaDefaultQualifiersM153432a.m153395c());
        TypeParameterMarker typeParameterMarkerM153927c2 = typeAndDefaultQualifiers.m153927c();
        if (typeParameterMarkerM153927c2 == null || (nullabilityQualifierWithMigrationStatusM153904k = m153904k(typeParameterMarkerM153927c2)) == null) {
            nullabilityQualifierWithMigrationStatusM153904k = null;
        } else if (nullabilityQualifierWithMigrationStatusM153904k.m153963c() == NullabilityQualifier.NULLABLE) {
            nullabilityQualifierWithMigrationStatusM153904k = NullabilityQualifierWithMigrationStatus.m153961b(nullabilityQualifierWithMigrationStatusM153904k, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153896B = m153896B(nullabilityQualifierWithMigrationStatusM153904k, nullabilityQualifierWithMigrationStatusM153396d);
        NullabilityQualifier nullabilityQualifierM153963c2 = nullabilityQualifierWithMigrationStatusM153896B != null ? nullabilityQualifierWithMigrationStatusM153896B.m153963c() : null;
        if (nullabilityQualifierWithMigrationStatusM153896B != null && nullabilityQualifierWithMigrationStatusM153896B.m153964d()) {
            z2 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifierM153963c2, mutabilityQualifierM153333e, z5, z2);
    }

    /* JADX INFO: renamed from: f */
    private final List m153902f(Object obj, Function1 function1) {
        ArrayList arrayList = new ArrayList(1);
        m153903g(obj, arrayList, function1);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private final void m153903g(Object obj, List list, Function1 function1) {
        list.add(obj);
        Iterable iterable = (Iterable) function1.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m153903g(it.next(), list, function1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[LOOP:3: B:46:0x00b3->B:72:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    private final NullabilityQualifierWithMigrationStatus m153904k(TypeParameterMarker typeParameterMarker) {
        List arrayList;
        List list;
        Iterator it;
        NullabilityQualifier nullabilityQualifier;
        boolean z2;
        TypeSystemContext typeSystemContextMo153920v = mo153920v();
        if (!mo153924z(typeParameterMarker)) {
            return null;
        }
        List listMo156525x = typeSystemContextMo153920v.mo156525x(typeParameterMarker);
        List list2 = listMo156525x;
        boolean z3 = list2 instanceof Collection;
        if (!z3 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!typeSystemContextMo153920v.mo156511q((KotlinTypeMarker) it2.next())) {
                    if (!z3 || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (m153905t((KotlinTypeMarker) it3.next()) != null) {
                                    arrayList = listMo156525x;
                                }
                            }
                            list = arrayList;
                            if ((list instanceof Collection) && list.isEmpty()) {
                                nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                break;
                            }
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                    break;
                                }
                                if (!typeSystemContextMo153920v.mo156494h0((KotlinTypeMarker) it.next())) {
                                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                    break;
                                }
                            }
                            if (arrayList != listMo156525x) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, z2);
                        }
                    }
                    if (!z3 || !list2.isEmpty()) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            if (mo153916q((KotlinTypeMarker) it4.next()) != null) {
                                arrayList = new ArrayList();
                                Iterator it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    KotlinTypeMarker kotlinTypeMarkerMo153916q = mo153916q((KotlinTypeMarker) it5.next());
                                    if (kotlinTypeMarkerMo153916q != null) {
                                        arrayList.add(kotlinTypeMarkerMo153916q);
                                    }
                                }
                                list = arrayList;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!typeSystemContextMo153920v.mo156494h0((KotlinTypeMarker) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            nullabilityQualifier = NullabilityQualifier.NULLABLE;
                                            break;
                                        }
                                        if (!typeSystemContextMo153920v.mo156494h0((KotlinTypeMarker) it.next())) {
                                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                                            break;
                                        }
                                    }
                                }
                                if (arrayList != listMo156525x) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, z2);
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private final NullabilityQualifier m153905t(KotlinTypeMarker kotlinTypeMarker) {
        TypeSystemContext typeSystemContextMo153920v = mo153920v();
        if (typeSystemContextMo153920v.mo156509p(typeSystemContextMo153920v.mo156466N(kotlinTypeMarker))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (typeSystemContextMo153920v.mo156509p(typeSystemContextMo153920v.mo156507o(kotlinTypeMarker))) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    /* JADX INFO: renamed from: A */
    public boolean mo153906A(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final Function1 m153907b(KotlinTypeMarker kotlinTypeMarker, Iterable overrides, final TypeEnhancementInfo typeEnhancementInfo, boolean z2) {
        int size;
        KotlinTypeMarker kotlinTypeMarkerM153926b;
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        Intrinsics.m151744j(overrides, "overrides");
        List listM153897C = m153897C(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(overrides, 10));
        Iterator it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m153897C((KotlinTypeMarker) it.next()));
        }
        if (m153917r()) {
            size = 1;
        } else {
            if (mo153922x() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!mo153923y(kotlinTypeMarker, (KotlinTypeMarker) it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listM153897C.size();
        }
        final JavaTypeQualifiers[] javaTypeQualifiersArr = new JavaTypeQualifiers[size];
        int i3 = 0;
        while (i3 < size) {
            JavaTypeQualifiers javaTypeQualifiersM153901e = m153901e((TypeAndDefaultQualifiers) listM153897C.get(i3));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                TypeAndDefaultQualifiers typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) CollectionsKt.m151154x0((List) it3.next(), i3);
                JavaTypeQualifiers javaTypeQualifiersM153900d = (typeAndDefaultQualifiers == null || (kotlinTypeMarkerM153926b = typeAndDefaultQualifiers.m153926b()) == null) ? null : m153900d(kotlinTypeMarkerM153926b);
                if (javaTypeQualifiersM153900d != null) {
                    arrayList2.add(javaTypeQualifiersM153900d);
                }
            }
            javaTypeQualifiersArr[i3] = TypeEnhancementUtilsKt.m154039a(javaTypeQualifiersM153901e, arrayList2, i3 == 0 && mo153922x(), i3 == 0 && mo153914o(), z2);
            i3++;
        }
        return new Function1<Integer, JavaTypeQualifiers>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$computeIndexedQualifiers$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final JavaTypeQualifiers m153928b(int i4) {
                Map mapM154029a;
                JavaTypeQualifiers javaTypeQualifiers;
                TypeEnhancementInfo typeEnhancementInfo2 = typeEnhancementInfo;
                if (typeEnhancementInfo2 != null && (mapM154029a = typeEnhancementInfo2.m154029a()) != null && (javaTypeQualifiers = (JavaTypeQualifiers) mapM154029a.get(Integer.valueOf(i4))) != null) {
                    return javaTypeQualifiers;
                }
                JavaTypeQualifiers[] javaTypeQualifiersArr2 = javaTypeQualifiersArr;
                return (i4 < 0 || i4 > ArraysKt.m151008w0(javaTypeQualifiersArr2)) ? JavaTypeQualifiers.f177752e.m153948a() : javaTypeQualifiersArr2[i4];
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m153928b(((Number) obj).intValue());
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo153908h(Object obj, KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: i */
    public abstract AbstractAnnotationTypeQualifierResolver mo153909i();

    /* JADX INFO: renamed from: j */
    public abstract Iterable mo153910j(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: l */
    public abstract Iterable mo153911l();

    /* JADX INFO: renamed from: m */
    public abstract AnnotationQualifierApplicabilityType mo153912m();

    /* JADX INFO: renamed from: n */
    public abstract JavaTypeQualifiersByElementType mo153913n();

    /* JADX INFO: renamed from: o */
    public abstract boolean mo153914o();

    /* JADX INFO: renamed from: p */
    public abstract boolean mo153915p();

    /* JADX INFO: renamed from: q */
    public abstract KotlinTypeMarker mo153916q(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: r */
    public boolean m153917r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public abstract FqNameUnsafe mo153918s(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: u */
    public abstract boolean mo153919u();

    /* JADX INFO: renamed from: v */
    public abstract TypeSystemContext mo153920v();

    /* JADX INFO: renamed from: w */
    public abstract boolean mo153921w(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: x */
    public abstract boolean mo153922x();

    /* JADX INFO: renamed from: y */
    public abstract boolean mo153923y(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo153924z(TypeParameterMarker typeParameterMarker);
}
