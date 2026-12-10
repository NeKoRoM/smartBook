package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class AbstractTypeChecker {

    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker f179734a = new AbstractTypeChecker();

    /* JADX INFO: renamed from: b */
    public static boolean f179735b;

    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f179736a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f179737b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f179736a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f179737b = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    /* JADX INFO: renamed from: a */
    private final Boolean m157117a(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if (!typeSystemContextM157319j.mo156518t0(simpleTypeMarker) && !typeSystemContextM157319j.mo156518t0(simpleTypeMarker2)) {
            return null;
        }
        if (m157120d(typeSystemContextM157319j, simpleTypeMarker) && m157120d(typeSystemContextM157319j, simpleTypeMarker2)) {
            return Boolean.TRUE;
        }
        if (typeSystemContextM157319j.mo156518t0(simpleTypeMarker)) {
            if (m157121e(typeSystemContextM157319j, typeCheckerState, simpleTypeMarker, simpleTypeMarker2, false)) {
                return Boolean.TRUE;
            }
        } else if (typeSystemContextM157319j.mo156518t0(simpleTypeMarker2) && (m157119c(typeSystemContextM157319j, simpleTypeMarker) || m157121e(typeSystemContextM157319j, typeCheckerState, simpleTypeMarker2, simpleTypeMarker, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m157118b(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        if (!(simpleTypeMarker instanceof CapturedTypeMarker)) {
            return false;
        }
        TypeArgumentMarker typeArgumentMarkerMo156462J = typeSystemContext.mo156462J(typeSystemContext.mo156488e0((CapturedTypeMarker) simpleTypeMarker));
        return !typeSystemContext.mo156505n(typeArgumentMarkerMo156462J) && typeSystemContext.mo156518t0(typeSystemContext.mo156507o(typeSystemContext.mo156469Q(typeArgumentMarkerMo156462J)));
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m157119c(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        TypeConstructorMarker typeConstructorMarkerMo156487e = typeSystemContext.mo156487e(simpleTypeMarker);
        if (typeConstructorMarkerMo156487e instanceof IntersectionTypeConstructorMarker) {
            Collection collectionMo156508o0 = typeSystemContext.mo156508o0(typeConstructorMarkerMo156487e);
            if (!(collectionMo156508o0 instanceof Collection) || !collectionMo156508o0.isEmpty()) {
                Iterator it = collectionMo156508o0.iterator();
                while (it.hasNext()) {
                    SimpleTypeMarker simpleTypeMarkerMo156479a = typeSystemContext.mo156479a((KotlinTypeMarker) it.next());
                    if (simpleTypeMarkerMo156479a != null && typeSystemContext.mo156518t0(simpleTypeMarkerMo156479a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m157120d(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        return typeSystemContext.mo156518t0(simpleTypeMarker) || m157118b(typeSystemContext, simpleTypeMarker);
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m157121e(TypeSystemContext typeSystemContext, TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2, boolean z2) {
        Collection<KotlinTypeMarker> collectionMo156510p0 = typeSystemContext.mo156510p0(simpleTypeMarker);
        if ((collectionMo156510p0 instanceof Collection) && collectionMo156510p0.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : collectionMo156510p0) {
            if (Intrinsics.m151739e(typeSystemContext.mo156452D(kotlinTypeMarker), typeSystemContext.mo156487e(simpleTypeMarker2)) || (z2 && m157130t(f179734a, typeCheckerState, simpleTypeMarker2, kotlinTypeMarker, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0133  */
    /* JADX WARN: Code duplicated, block: B:84:0x013f  */
    /* JADX INFO: renamed from: f */
    private final Boolean m157122f(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        SimpleTypeMarker simpleTypeMarkerMo156503m;
        TypeParameterMarker typeParameterMarkerM157126m;
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        boolean z2 = false;
        if (typeSystemContextM157319j.mo156511q(simpleTypeMarker) || typeSystemContextM157319j.mo156511q(simpleTypeMarker2)) {
            if (typeCheckerState.m157322m()) {
                return Boolean.TRUE;
            }
            return (!typeSystemContextM157319j.mo156509p(simpleTypeMarker) || typeSystemContextM157319j.mo156509p(simpleTypeMarker2)) ? Boolean.valueOf(AbstractStrictEqualityTypeChecker.f179729a.m157113b(typeSystemContextM157319j, typeSystemContextM157319j.mo156489f(simpleTypeMarker, false), typeSystemContextM157319j.mo156489f(simpleTypeMarker2, false))) : Boolean.FALSE;
        }
        if (typeSystemContextM157319j.mo156523w(simpleTypeMarker) && typeSystemContextM157319j.mo156523w(simpleTypeMarker2)) {
            return Boolean.valueOf(f179734a.m157129p(typeSystemContextM157319j, simpleTypeMarker, simpleTypeMarker2) || typeCheckerState.m157323n());
        }
        if (typeSystemContextM157319j.mo156515s(simpleTypeMarker) || typeSystemContextM157319j.mo156515s(simpleTypeMarker2)) {
            return Boolean.valueOf(typeCheckerState.m157323n());
        }
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo156451C0 = typeSystemContextM157319j.mo156451C0(simpleTypeMarker2);
        if (definitelyNotNullTypeMarkerMo156451C0 == null || (simpleTypeMarkerMo156503m = typeSystemContextM157319j.mo156503m(definitelyNotNullTypeMarkerMo156451C0)) == null) {
            simpleTypeMarkerMo156503m = simpleTypeMarker2;
        }
        CapturedTypeMarker capturedTypeMarkerMo156481b = typeSystemContextM157319j.mo156481b(simpleTypeMarkerMo156503m);
        KotlinTypeMarker kotlinTypeMarkerMo156463K = capturedTypeMarkerMo156481b != null ? typeSystemContextM157319j.mo156463K(capturedTypeMarkerMo156481b) : null;
        if (capturedTypeMarkerMo156481b != null && kotlinTypeMarkerMo156463K != null) {
            if (typeSystemContextM157319j.mo156509p(simpleTypeMarker2)) {
                kotlinTypeMarkerMo156463K = typeSystemContextM157319j.mo156501l(kotlinTypeMarkerMo156463K, true);
            } else if (typeSystemContextM157319j.mo156456F(simpleTypeMarker2)) {
                kotlinTypeMarkerMo156463K = typeSystemContextM157319j.mo156522v0(kotlinTypeMarkerMo156463K);
            }
            KotlinTypeMarker kotlinTypeMarker = kotlinTypeMarkerMo156463K;
            int i3 = WhenMappings.f179737b[typeCheckerState.m157316g(simpleTypeMarker, capturedTypeMarkerMo156481b).ordinal()];
            if (i3 == 1) {
                return Boolean.valueOf(m157130t(f179734a, typeCheckerState, simpleTypeMarker, kotlinTypeMarker, false, 8, null));
            }
            if (i3 == 2 && m157130t(f179734a, typeCheckerState, simpleTypeMarker, kotlinTypeMarker, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        TypeConstructorMarker typeConstructorMarkerMo156487e = typeSystemContextM157319j.mo156487e(simpleTypeMarker2);
        if (typeSystemContextM157319j.mo156465M(typeConstructorMarkerMo156487e)) {
            typeSystemContextM157319j.mo156509p(simpleTypeMarker2);
            Collection collectionMo156508o0 = typeSystemContextM157319j.mo156508o0(typeConstructorMarkerMo156487e);
            if ((collectionMo156508o0 instanceof Collection) && collectionMo156508o0.isEmpty()) {
                z2 = true;
            } else {
                Iterator it = collectionMo156508o0.iterator();
                while (it.hasNext()) {
                    if (!m157130t(f179734a, typeCheckerState, simpleTypeMarker, (KotlinTypeMarker) it.next(), false, 8, null)) {
                    }
                }
                z2 = true;
            }
            return Boolean.valueOf(z2);
        }
        TypeConstructorMarker typeConstructorMarkerMo156487e2 = typeSystemContextM157319j.mo156487e(simpleTypeMarker);
        if (simpleTypeMarker instanceof CapturedTypeMarker) {
            typeParameterMarkerM157126m = f179734a.m157126m(typeCheckerState.m157319j(), simpleTypeMarker2, simpleTypeMarker);
            if (typeParameterMarkerM157126m != null && typeSystemContextM157319j.mo156472T(typeParameterMarkerM157126m, typeSystemContextM157319j.mo156487e(simpleTypeMarker2))) {
                return Boolean.TRUE;
            }
        } else if (typeSystemContextM157319j.mo156465M(typeConstructorMarkerMo156487e2)) {
            Collection collectionMo156508o1 = typeSystemContextM157319j.mo156508o0(typeConstructorMarkerMo156487e2);
            if ((collectionMo156508o1 instanceof Collection) && collectionMo156508o1.isEmpty()) {
                typeParameterMarkerM157126m = f179734a.m157126m(typeCheckerState.m157319j(), simpleTypeMarker2, simpleTypeMarker);
                if (typeParameterMarkerM157126m != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator it2 = collectionMo156508o1.iterator();
                while (it2.hasNext()) {
                    if (!(((KotlinTypeMarker) it2.next()) instanceof CapturedTypeMarker)) {
                    }
                }
                typeParameterMarkerM157126m = f179734a.m157126m(typeCheckerState.m157319j(), simpleTypeMarker2, simpleTypeMarker);
                if (typeParameterMarkerM157126m != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private final List m157123g(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicyMo156516s0;
        SimpleTypeMarker simpleTypeMarker2 = simpleTypeMarker;
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        List listMo156529z = typeSystemContextM157319j.mo156529z(simpleTypeMarker2, typeConstructorMarker);
        if (listMo156529z != null) {
            return listMo156529z;
        }
        if (!typeSystemContextM157319j.mo156464L(typeConstructorMarker) && typeSystemContextM157319j.mo156521v(simpleTypeMarker2)) {
            return CollectionsKt.m151042n();
        }
        if (typeSystemContextM157319j.mo156453D0(typeConstructorMarker)) {
            if (!typeSystemContextM157319j.mo156457F0(typeSystemContextM157319j.mo156487e(simpleTypeMarker2), typeConstructorMarker)) {
                return CollectionsKt.m151042n();
            }
            SimpleTypeMarker simpleTypeMarkerMo156449B0 = typeSystemContextM157319j.mo156449B0(simpleTypeMarker2, CaptureStatus.FOR_SUBTYPING);
            if (simpleTypeMarkerMo156449B0 != null) {
                simpleTypeMarker2 = simpleTypeMarkerMo156449B0;
            }
            return CollectionsKt.m151033e(simpleTypeMarker2);
        }
        SmartList smartList = new SmartList();
        typeCheckerState.m157320k();
        ArrayDeque arrayDequeM157317h = typeCheckerState.m157317h();
        Intrinsics.m151741g(arrayDequeM157317h);
        Set setM157318i = typeCheckerState.m157318i();
        Intrinsics.m151741g(setM157318i);
        arrayDequeM157317h.push(simpleTypeMarker2);
        while (!arrayDequeM157317h.isEmpty()) {
            if (setM157318i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker2 + ". Supertypes = " + CollectionsKt.m151091E0(setM157318i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = (SimpleTypeMarker) arrayDequeM157317h.pop();
            Intrinsics.m151743i(current, "current");
            if (setM157318i.add(current)) {
                SimpleTypeMarker simpleTypeMarkerMo156449B1 = typeSystemContextM157319j.mo156449B0(current, CaptureStatus.FOR_SUBTYPING);
                if (simpleTypeMarkerMo156449B1 == null) {
                    simpleTypeMarkerMo156449B1 = current;
                }
                if (typeSystemContextM157319j.mo156457F0(typeSystemContextM157319j.mo156487e(simpleTypeMarkerMo156449B1), typeConstructorMarker)) {
                    smartList.add(simpleTypeMarkerMo156449B1);
                    supertypesPolicyMo156516s0 = TypeCheckerState.SupertypesPolicy.None.f179862a;
                } else {
                    supertypesPolicyMo156516s0 = typeSystemContextM157319j.mo156495i(simpleTypeMarkerMo156449B1) == 0 ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a : typeCheckerState.m157319j().mo156516s0(simpleTypeMarkerMo156449B1);
                }
                if (Intrinsics.m151739e(supertypesPolicyMo156516s0, TypeCheckerState.SupertypesPolicy.None.f179862a)) {
                    supertypesPolicyMo156516s0 = null;
                }
                if (supertypesPolicyMo156516s0 != null) {
                    TypeSystemContext typeSystemContextM157319j2 = typeCheckerState.m157319j();
                    Iterator it = typeSystemContextM157319j2.mo156508o0(typeSystemContextM157319j2.mo156487e(current)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM157317h.add(supertypesPolicyMo156516s0.mo157330a(typeCheckerState, (KotlinTypeMarker) it.next()));
                    }
                }
            }
        }
        typeCheckerState.m157315e();
        return smartList;
    }

    /* JADX INFO: renamed from: h */
    private final List m157124h(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return m157133w(typeCheckerState, m157123g(typeCheckerState, simpleTypeMarker, typeConstructorMarker));
    }

    /* JADX INFO: renamed from: i */
    private final boolean m157125i(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z2) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        KotlinTypeMarker kotlinTypeMarkerM157324o = typeCheckerState.m157324o(typeCheckerState.m157325p(kotlinTypeMarker));
        KotlinTypeMarker kotlinTypeMarkerM157324o2 = typeCheckerState.m157324o(typeCheckerState.m157325p(kotlinTypeMarker2));
        AbstractTypeChecker abstractTypeChecker = f179734a;
        Boolean boolM157122f = abstractTypeChecker.m157122f(typeCheckerState, typeSystemContextM157319j.mo156466N(kotlinTypeMarkerM157324o), typeSystemContextM157319j.mo156507o(kotlinTypeMarkerM157324o2));
        if (boolM157122f == null) {
            Boolean boolM157314c = typeCheckerState.m157314c(kotlinTypeMarkerM157324o, kotlinTypeMarkerM157324o2, z2);
            return boolM157314c != null ? boolM157314c.booleanValue() : abstractTypeChecker.m157131u(typeCheckerState, typeSystemContextM157319j.mo156466N(kotlinTypeMarkerM157324o), typeSystemContextM157319j.mo156507o(kotlinTypeMarkerM157324o2));
        }
        boolean zBooleanValue = boolM157122f.booleanValue();
        typeCheckerState.m157314c(kotlinTypeMarkerM157324o, kotlinTypeMarkerM157324o2, z2);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: m */
    private final TypeParameterMarker m157126m(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker kotlinTypeMarkerMo156469Q;
        int iMo156495i = typeSystemContext.mo156495i(kotlinTypeMarker);
        int i3 = 0;
        while (true) {
            if (i3 >= iMo156495i) {
                return null;
            }
            TypeArgumentMarker typeArgumentMarkerMo156490f0 = typeSystemContext.mo156490f0(kotlinTypeMarker, i3);
            TypeArgumentMarker typeArgumentMarker = typeSystemContext.mo156505n(typeArgumentMarkerMo156490f0) ? null : typeArgumentMarkerMo156490f0;
            if (typeArgumentMarker != null && (kotlinTypeMarkerMo156469Q = typeSystemContext.mo156469Q(typeArgumentMarker)) != null) {
                boolean z2 = typeSystemContext.mo156474V(typeSystemContext.mo156506n0(typeSystemContext.mo156466N(kotlinTypeMarkerMo156469Q))) && typeSystemContext.mo156474V(typeSystemContext.mo156506n0(typeSystemContext.mo156466N(kotlinTypeMarker2)));
                if (Intrinsics.m151739e(kotlinTypeMarkerMo156469Q, kotlinTypeMarker2) || (z2 && Intrinsics.m151739e(typeSystemContext.mo156452D(kotlinTypeMarkerMo156469Q), typeSystemContext.mo156452D(kotlinTypeMarker2)))) {
                    return typeSystemContext.mo156475W(typeSystemContext.mo156452D(kotlinTypeMarker), i3);
                }
                TypeParameterMarker typeParameterMarkerM157126m = m157126m(typeSystemContext, kotlinTypeMarkerMo156469Q, kotlinTypeMarker2);
                if (typeParameterMarkerM157126m != null) {
                    return typeParameterMarkerM157126m;
                }
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: n */
    private final boolean m157127n(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        TypeConstructorMarker typeConstructorMarkerMo156487e = typeSystemContextM157319j.mo156487e(simpleTypeMarker);
        if (typeSystemContextM157319j.mo156464L(typeConstructorMarkerMo156487e)) {
            return typeSystemContextM157319j.mo156446A(typeConstructorMarkerMo156487e);
        }
        if (typeSystemContextM157319j.mo156446A(typeSystemContextM157319j.mo156487e(simpleTypeMarker))) {
            return true;
        }
        typeCheckerState.m157320k();
        ArrayDeque arrayDequeM157317h = typeCheckerState.m157317h();
        Intrinsics.m151741g(arrayDequeM157317h);
        Set setM157318i = typeCheckerState.m157318i();
        Intrinsics.m151741g(setM157318i);
        arrayDequeM157317h.push(simpleTypeMarker);
        while (!arrayDequeM157317h.isEmpty()) {
            if (setM157318i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker + ". Supertypes = " + CollectionsKt.m151091E0(setM157318i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = (SimpleTypeMarker) arrayDequeM157317h.pop();
            Intrinsics.m151743i(current, "current");
            if (setM157318i.add(current)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextM157319j.mo156521v(current) ? TypeCheckerState.SupertypesPolicy.None.f179862a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a;
                if (Intrinsics.m151739e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f179862a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextM157319j2 = typeCheckerState.m157319j();
                    Iterator it = typeSystemContextM157319j2.mo156508o0(typeSystemContextM157319j2.mo156487e(current)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerMo157330a = supertypesPolicy.mo157330a(typeCheckerState, (KotlinTypeMarker) it.next());
                        if (typeSystemContextM157319j.mo156446A(typeSystemContextM157319j.mo156487e(simpleTypeMarkerMo157330a))) {
                            typeCheckerState.m157315e();
                            return true;
                        }
                        arrayDequeM157317h.add(simpleTypeMarkerMo157330a);
                    }
                }
            }
        }
        typeCheckerState.m157315e();
        return false;
    }

    /* JADX INFO: renamed from: o */
    private final boolean m157128o(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!typeSystemContext.mo156454E(typeSystemContext.mo156452D(kotlinTypeMarker)) || typeSystemContext.mo156450C(kotlinTypeMarker) || typeSystemContext.mo156456F(kotlinTypeMarker) || typeSystemContext.mo156477Y(kotlinTypeMarker) || !Intrinsics.m151739e(typeSystemContext.mo156487e(typeSystemContext.mo156466N(kotlinTypeMarker)), typeSystemContext.mo156487e(typeSystemContext.mo156507o(kotlinTypeMarker)))) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m157129p(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        SimpleTypeMarker simpleTypeMarkerMo156503m;
        SimpleTypeMarker simpleTypeMarkerMo156503m2;
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo156451C0 = typeSystemContext.mo156451C0(simpleTypeMarker);
        if (definitelyNotNullTypeMarkerMo156451C0 == null || (simpleTypeMarkerMo156503m = typeSystemContext.mo156503m(definitelyNotNullTypeMarkerMo156451C0)) == null) {
            simpleTypeMarkerMo156503m = simpleTypeMarker;
        }
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo156451C1 = typeSystemContext.mo156451C0(simpleTypeMarker2);
        if (definitelyNotNullTypeMarkerMo156451C1 == null || (simpleTypeMarkerMo156503m2 = typeSystemContext.mo156503m(definitelyNotNullTypeMarkerMo156451C1)) == null) {
            simpleTypeMarkerMo156503m2 = simpleTypeMarker2;
        }
        if (typeSystemContext.mo156487e(simpleTypeMarkerMo156503m) != typeSystemContext.mo156487e(simpleTypeMarkerMo156503m2)) {
            return false;
        }
        if (typeSystemContext.mo156456F(simpleTypeMarker) || !typeSystemContext.mo156456F(simpleTypeMarker2)) {
            return !typeSystemContext.mo156509p(simpleTypeMarker) || typeSystemContext.mo156509p(simpleTypeMarker2);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m157130t(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        return abstractTypeChecker.m157139s(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z2);
    }

    /* JADX INFO: renamed from: u */
    private final boolean m157131u(final TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, final SimpleTypeMarker simpleTypeMarker2) {
        KotlinTypeMarker kotlinTypeMarkerMo156469Q;
        final TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if (f179735b) {
            if (!typeSystemContextM157319j.mo156483c(simpleTypeMarker) && !typeSystemContextM157319j.mo156465M(typeSystemContextM157319j.mo156487e(simpleTypeMarker))) {
                typeCheckerState.m157321l(simpleTypeMarker);
            }
            if (!typeSystemContextM157319j.mo156483c(simpleTypeMarker2)) {
                typeCheckerState.m157321l(simpleTypeMarker2);
            }
        }
        if (!AbstractNullabilityChecker.f179728a.m157110d(typeCheckerState, simpleTypeMarker, simpleTypeMarker2)) {
            return false;
        }
        AbstractTypeChecker abstractTypeChecker = f179734a;
        Boolean boolM157117a = abstractTypeChecker.m157117a(typeCheckerState, typeSystemContextM157319j.mo156466N(simpleTypeMarker), typeSystemContextM157319j.mo156507o(simpleTypeMarker2));
        if (boolM157117a != null) {
            boolean zBooleanValue = boolM157117a.booleanValue();
            TypeCheckerState.m157313d(typeCheckerState, simpleTypeMarker, simpleTypeMarker2, false, 4, null);
            return zBooleanValue;
        }
        TypeConstructorMarker typeConstructorMarkerMo156487e = typeSystemContextM157319j.mo156487e(simpleTypeMarker2);
        if ((typeSystemContextM157319j.mo156457F0(typeSystemContextM157319j.mo156487e(simpleTypeMarker), typeConstructorMarkerMo156487e) && typeSystemContextM157319j.mo156502l0(typeConstructorMarkerMo156487e) == 0) || typeSystemContextM157319j.mo156513r(typeSystemContextM157319j.mo156487e(simpleTypeMarker2))) {
            return true;
        }
        List<SimpleTypeMarker> listM157136l = abstractTypeChecker.m157136l(typeCheckerState, simpleTypeMarker, typeConstructorMarkerMo156487e);
        int i3 = 10;
        final ArrayList<SimpleTypeMarker> arrayList = new ArrayList(CollectionsKt.m151055y(listM157136l, 10));
        for (SimpleTypeMarker simpleTypeMarker3 : listM157136l) {
            SimpleTypeMarker simpleTypeMarkerMo156479a = typeSystemContextM157319j.mo156479a(typeCheckerState.m157324o(simpleTypeMarker3));
            if (simpleTypeMarkerMo156479a != null) {
                simpleTypeMarker3 = simpleTypeMarkerMo156479a;
            }
            arrayList.add(simpleTypeMarker3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f179734a.m157127n(typeCheckerState, simpleTypeMarker);
        }
        if (size == 1) {
            return f179734a.m157137q(typeCheckerState, typeSystemContextM157319j.mo156473U((SimpleTypeMarker) CollectionsKt.m151148u0(arrayList)), simpleTypeMarker2);
        }
        ArgumentList argumentList = new ArgumentList(typeSystemContextM157319j.mo156502l0(typeConstructorMarkerMo156487e));
        int iMo156502l0 = typeSystemContextM157319j.mo156502l0(typeConstructorMarkerMo156487e);
        int i4 = 0;
        boolean z2 = false;
        while (i4 < iMo156502l0) {
            z2 = z2 || typeSystemContextM157319j.mo156478Z(typeSystemContextM157319j.mo156475W(typeConstructorMarkerMo156487e, i4)) != TypeVariance.OUT;
            if (!z2) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, i3));
                for (SimpleTypeMarker simpleTypeMarker4 : arrayList) {
                    TypeArgumentMarker typeArgumentMarkerMo156498j0 = typeSystemContextM157319j.mo156498j0(simpleTypeMarker4, i4);
                    if (typeArgumentMarkerMo156498j0 != null) {
                        if (typeSystemContextM157319j.mo156467O(typeArgumentMarkerMo156498j0) != TypeVariance.INV) {
                            typeArgumentMarkerMo156498j0 = null;
                        }
                        if (typeArgumentMarkerMo156498j0 != null && (kotlinTypeMarkerMo156469Q = typeSystemContextM157319j.mo156469Q(typeArgumentMarkerMo156498j0)) != null) {
                            arrayList2.add(kotlinTypeMarkerMo156469Q);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + simpleTypeMarker4 + ", subType: " + simpleTypeMarker + ", superType: " + simpleTypeMarker2).toString());
                }
                argumentList.add(typeSystemContextM157319j.mo156486d0(typeSystemContextM157319j.mo156459H(arrayList2)));
            }
            i4++;
            i3 = 10;
        }
        if (z2 || !f179734a.m157137q(typeCheckerState, argumentList, simpleTypeMarker2)) {
            return typeCheckerState.m157326q(new Function1<TypeCheckerState.ForkPointContext, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m157140b(TypeCheckerState.ForkPointContext runForkingPoint) {
                    Intrinsics.m151744j(runForkingPoint, "$this$runForkingPoint");
                    for (final SimpleTypeMarker simpleTypeMarker5 : arrayList) {
                        final TypeCheckerState typeCheckerState2 = typeCheckerState;
                        final TypeSystemContext typeSystemContext = typeSystemContextM157319j;
                        final SimpleTypeMarker simpleTypeMarker6 = simpleTypeMarker2;
                        runForkingPoint.mo157327a(new Function0<Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$isSubtypeOfForSingleClassifierType$1$4.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                return Boolean.valueOf(AbstractTypeChecker.f179734a.m157137q(typeCheckerState2, typeSystemContext.mo156473U(simpleTypeMarker5), simpleTypeMarker6));
                            }
                        });
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m157140b((TypeCheckerState.ForkPointContext) obj);
                    return Unit.f175455a;
                }
            });
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m157132v(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, TypeConstructorMarker typeConstructorMarker) {
        TypeParameterMarker typeParameterMarkerMo156530z0;
        SimpleTypeMarker simpleTypeMarkerMo156479a = typeSystemContext.mo156479a(kotlinTypeMarker);
        if (!(simpleTypeMarkerMo156479a instanceof CapturedTypeMarker)) {
            return false;
        }
        CapturedTypeMarker capturedTypeMarker = (CapturedTypeMarker) simpleTypeMarkerMo156479a;
        if (typeSystemContext.mo156448B(capturedTypeMarker) || !typeSystemContext.mo156505n(typeSystemContext.mo156462J(typeSystemContext.mo156488e0(capturedTypeMarker))) || typeSystemContext.mo156460I(capturedTypeMarker) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        TypeConstructorMarker typeConstructorMarkerMo156452D = typeSystemContext.mo156452D(kotlinTypeMarker2);
        TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = typeConstructorMarkerMo156452D instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerMo156452D : null;
        return (typeVariableTypeConstructorMarker == null || (typeParameterMarkerMo156530z0 = typeSystemContext.mo156530z0(typeVariableTypeConstructorMarker)) == null || !typeSystemContext.mo156472T(typeParameterMarkerMo156530z0, typeConstructorMarker)) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    private final List m157133w(TypeCheckerState typeCheckerState, List list) {
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TypeArgumentListMarker typeArgumentListMarkerMo156473U = typeSystemContextM157319j.mo156473U((SimpleTypeMarker) obj);
            int iMo156480a0 = typeSystemContextM157319j.mo156480a0(typeArgumentListMarkerMo156473U);
            int i3 = 0;
            while (true) {
                if (i3 >= iMo156480a0) {
                    arrayList.add(obj);
                    break;
                }
                if (typeSystemContextM157319j.mo156458G(typeSystemContextM157319j.mo156469Q(typeSystemContextM157319j.mo156497j(typeArgumentListMarkerMo156473U, i3))) != null) {
                    break;
                }
                i3++;
            }
        }
        return !arrayList.isEmpty() ? arrayList : list;
    }

    /* JADX INFO: renamed from: j */
    public final TypeVariance m157134j(TypeVariance declared, TypeVariance useSite) {
        Intrinsics.m151744j(declared, "declared");
        Intrinsics.m151744j(useSite, "useSite");
        TypeVariance typeVariance = TypeVariance.INV;
        if (declared == typeVariance) {
            return useSite;
        }
        if (useSite == typeVariance || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m157135k(TypeCheckerState state, KotlinTypeMarker a3, KotlinTypeMarker b3) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        TypeSystemContext typeSystemContextM157319j = state.m157319j();
        if (a3 == b3) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f179734a;
        if (abstractTypeChecker.m157128o(typeSystemContextM157319j, a3) && abstractTypeChecker.m157128o(typeSystemContextM157319j, b3)) {
            KotlinTypeMarker kotlinTypeMarkerM157324o = state.m157324o(state.m157325p(a3));
            KotlinTypeMarker kotlinTypeMarkerM157324o2 = state.m157324o(state.m157325p(b3));
            SimpleTypeMarker simpleTypeMarkerMo156466N = typeSystemContextM157319j.mo156466N(kotlinTypeMarkerM157324o);
            if (!typeSystemContextM157319j.mo156457F0(typeSystemContextM157319j.mo156452D(kotlinTypeMarkerM157324o), typeSystemContextM157319j.mo156452D(kotlinTypeMarkerM157324o2))) {
                return false;
            }
            if (typeSystemContextM157319j.mo156495i(simpleTypeMarkerMo156466N) == 0) {
                return typeSystemContextM157319j.mo156514r0(kotlinTypeMarkerM157324o) || typeSystemContextM157319j.mo156514r0(kotlinTypeMarkerM157324o2) || typeSystemContextM157319j.mo156509p(simpleTypeMarkerMo156466N) == typeSystemContextM157319j.mo156509p(typeSystemContextM157319j.mo156466N(kotlinTypeMarkerM157324o2));
            }
        }
        return m157130t(abstractTypeChecker, state, a3, b3, false, 8, null) && m157130t(abstractTypeChecker, state, b3, a3, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    public final List m157136l(TypeCheckerState state, SimpleTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy supertypesPolicy;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superConstructor, "superConstructor");
        TypeSystemContext typeSystemContextM157319j = state.m157319j();
        if (typeSystemContextM157319j.mo156521v(subType)) {
            return f179734a.m157124h(state, subType, superConstructor);
        }
        if (!typeSystemContextM157319j.mo156464L(superConstructor) && !typeSystemContextM157319j.mo156517t(superConstructor)) {
            return f179734a.m157123g(state, subType, superConstructor);
        }
        SmartList<SimpleTypeMarker> smartList = new SmartList();
        state.m157320k();
        ArrayDeque arrayDequeM157317h = state.m157317h();
        Intrinsics.m151741g(arrayDequeM157317h);
        Set setM157318i = state.m157318i();
        Intrinsics.m151741g(setM157318i);
        arrayDequeM157317h.push(subType);
        while (!arrayDequeM157317h.isEmpty()) {
            if (setM157318i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt.m151091E0(setM157318i, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = (SimpleTypeMarker) arrayDequeM157317h.pop();
            Intrinsics.m151743i(current, "current");
            if (setM157318i.add(current)) {
                if (typeSystemContextM157319j.mo156521v(current)) {
                    smartList.add(current);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.f179862a;
                } else {
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f179861a;
                }
                if (Intrinsics.m151739e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f179862a)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy != null) {
                    TypeSystemContext typeSystemContextM157319j2 = state.m157319j();
                    Iterator it = typeSystemContextM157319j2.mo156508o0(typeSystemContextM157319j2.mo156487e(current)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM157317h.add(supertypesPolicy.mo157330a(state, (KotlinTypeMarker) it.next()));
                    }
                }
            }
        }
        state.m157315e();
        ArrayList arrayList = new ArrayList();
        for (SimpleTypeMarker it2 : smartList) {
            AbstractTypeChecker abstractTypeChecker = f179734a;
            Intrinsics.m151743i(it2, "it");
            CollectionsKt.m151060E(arrayList, abstractTypeChecker.m157124h(state, it2, superConstructor));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m157137q(TypeCheckerState typeCheckerState, TypeArgumentListMarker capturedSubArguments, SimpleTypeMarker superType) {
        boolean zM157135k;
        Intrinsics.m151744j(typeCheckerState, "<this>");
        Intrinsics.m151744j(capturedSubArguments, "capturedSubArguments");
        Intrinsics.m151744j(superType, "superType");
        TypeSystemContext typeSystemContextM157319j = typeCheckerState.m157319j();
        TypeConstructorMarker typeConstructorMarkerMo156487e = typeSystemContextM157319j.mo156487e(superType);
        int iMo156480a0 = typeSystemContextM157319j.mo156480a0(capturedSubArguments);
        int iMo156502l0 = typeSystemContextM157319j.mo156502l0(typeConstructorMarkerMo156487e);
        if (iMo156480a0 != iMo156502l0 || iMo156480a0 != typeSystemContextM157319j.mo156495i(superType)) {
            return false;
        }
        for (int i3 = 0; i3 < iMo156502l0; i3++) {
            TypeArgumentMarker typeArgumentMarkerMo156490f0 = typeSystemContextM157319j.mo156490f0(superType, i3);
            if (!typeSystemContextM157319j.mo156505n(typeArgumentMarkerMo156490f0)) {
                KotlinTypeMarker kotlinTypeMarkerMo156469Q = typeSystemContextM157319j.mo156469Q(typeArgumentMarkerMo156490f0);
                TypeArgumentMarker typeArgumentMarkerMo156497j = typeSystemContextM157319j.mo156497j(capturedSubArguments, i3);
                typeSystemContextM157319j.mo156467O(typeArgumentMarkerMo156497j);
                TypeVariance typeVariance = TypeVariance.INV;
                KotlinTypeMarker kotlinTypeMarkerMo156469Q2 = typeSystemContextM157319j.mo156469Q(typeArgumentMarkerMo156497j);
                AbstractTypeChecker abstractTypeChecker = f179734a;
                TypeVariance typeVarianceM157134j = abstractTypeChecker.m157134j(typeSystemContextM157319j.mo156478Z(typeSystemContextM157319j.mo156475W(typeConstructorMarkerMo156487e, i3)), typeSystemContextM157319j.mo156467O(typeArgumentMarkerMo156490f0));
                if (typeVarianceM157134j == null) {
                    return typeCheckerState.m157322m();
                }
                if (typeVarianceM157134j != typeVariance || (!abstractTypeChecker.m157132v(typeSystemContextM157319j, kotlinTypeMarkerMo156469Q2, kotlinTypeMarkerMo156469Q, typeConstructorMarkerMo156487e) && !abstractTypeChecker.m157132v(typeSystemContextM157319j, kotlinTypeMarkerMo156469Q, kotlinTypeMarkerMo156469Q2, typeConstructorMarkerMo156487e))) {
                    if (typeCheckerState.f179852g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + kotlinTypeMarkerMo156469Q2).toString());
                    }
                    typeCheckerState.f179852g++;
                    int i4 = WhenMappings.f179736a[typeVarianceM157134j.ordinal()];
                    if (i4 == 1) {
                        zM157135k = abstractTypeChecker.m157135k(typeCheckerState, kotlinTypeMarkerMo156469Q2, kotlinTypeMarkerMo156469Q);
                    } else if (i4 == 2) {
                        zM157135k = m157130t(abstractTypeChecker, typeCheckerState, kotlinTypeMarkerMo156469Q2, kotlinTypeMarkerMo156469Q, false, 8, null);
                    } else {
                        if (i4 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM157135k = m157130t(abstractTypeChecker, typeCheckerState, kotlinTypeMarkerMo156469Q, kotlinTypeMarkerMo156469Q2, false, 8, null);
                    }
                    typeCheckerState.f179852g--;
                    if (!zM157135k) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m157138r(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        return m157130t(this, state, subType, superType, false, 8, null);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m157139s(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean z2) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(subType, "subType");
        Intrinsics.m151744j(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo156531f(subType, superType)) {
            return m157125i(state, subType, superType, z2);
        }
        return false;
    }
}
