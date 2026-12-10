package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeCheckerStateKt;
import kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RawTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* JADX INFO: loaded from: classes14.dex */
public final class OverridingUtilTypeSystemContext implements ClassicTypeSystemContext {

    /* JADX INFO: renamed from: a */
    private final Map f179218a;

    /* JADX INFO: renamed from: b */
    private final KotlinTypeChecker.TypeConstructorEquality f179219b;

    /* JADX INFO: renamed from: c */
    private final KotlinTypeRefiner f179220c;

    /* JADX INFO: renamed from: d */
    private final KotlinTypePreparator f179221d;

    /* JADX INFO: renamed from: e */
    private final Function2 f179222e;

    public OverridingUtilTypeSystemContext(Map map, KotlinTypeChecker.TypeConstructorEquality equalityAxioms, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2 function2) {
        Intrinsics.m151744j(equalityAxioms, "equalityAxioms");
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.m151744j(kotlinTypePreparator, "kotlinTypePreparator");
        this.f179218a = map;
        this.f179219b = equalityAxioms;
        this.f179220c = kotlinTypeRefiner;
        this.f179221d = kotlinTypePreparator;
        this.f179222e = function2;
    }

    /* JADX INFO: renamed from: H0 */
    private final boolean m156445H0(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        if (this.f179219b.mo156318a(typeConstructor, typeConstructor2)) {
            return true;
        }
        Map map = this.f179218a;
        if (map == null) {
            return false;
        }
        TypeConstructor typeConstructor3 = (TypeConstructor) map.get(typeConstructor);
        TypeConstructor typeConstructor4 = (TypeConstructor) this.f179218a.get(typeConstructor2);
        if (typeConstructor3 == null || !Intrinsics.m151739e(typeConstructor3, typeConstructor2)) {
            return typeConstructor4 != null && Intrinsics.m151739e(typeConstructor4, typeConstructor);
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: A */
    public boolean mo156446A(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157436Q(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: A0 */
    public boolean mo156447A0(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return (kotlinTypeMarker instanceof SimpleTypeMarker) && mo156509p((SimpleTypeMarker) kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: B */
    public boolean mo156448B(CapturedTypeMarker capturedTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157438S(this, capturedTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: B0 */
    public SimpleTypeMarker mo156449B0(SimpleTypeMarker simpleTypeMarker, CaptureStatus captureStatus) {
        return ClassicTypeSystemContext.DefaultImpls.m157466k(this, simpleTypeMarker, captureStatus);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: C */
    public boolean mo156450C(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        FlexibleTypeMarker flexibleTypeMarkerMo156458G = mo156458G(kotlinTypeMarker);
        return (flexibleTypeMarkerMo156458G != null ? mo156455E0(flexibleTypeMarkerMo156458G) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: C0 */
    public DefinitelyNotNullTypeMarker mo156451C0(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157454e(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: D */
    public TypeConstructorMarker mo156452D(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        if (simpleTypeMarkerMo156479a == null) {
            simpleTypeMarkerMo156479a = mo156466N(kotlinTypeMarker);
        }
        return mo156487e(simpleTypeMarkerMo156479a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: D0 */
    public boolean mo156453D0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157428I(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: E */
    public boolean mo156454E(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157429J(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: E0 */
    public DynamicTypeMarker mo156455E0(FlexibleTypeMarker flexibleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157456f(this, flexibleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: F */
    public boolean mo156456F(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        return (simpleTypeMarkerMo156479a != null ? mo156451C0(simpleTypeMarkerMo156479a) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: F0 */
    public boolean mo156457F0(TypeConstructorMarker c3, TypeConstructorMarker c4) {
        Intrinsics.m151744j(c3, "c1");
        Intrinsics.m151744j(c4, "c2");
        if (!(c3 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c4 instanceof TypeConstructor) {
            return ClassicTypeSystemContext.DefaultImpls.m157446a(this, c3, c4) || m156445H0((TypeConstructor) c3, (TypeConstructor) c4);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: G */
    public FlexibleTypeMarker mo156458G(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157458g(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: H */
    public KotlinTypeMarker mo156459H(List list) {
        return ClassicTypeSystemContext.DefaultImpls.m157425F(this, list);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: I */
    public CaptureStatus mo156460I(CapturedTypeMarker capturedTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157468l(this, capturedTypeMarker);
    }

    /* JADX INFO: renamed from: I0 */
    public TypeCheckerState m156461I0(final boolean z2, final boolean z3) {
        if (this.f179222e == null) {
            return ClassicTypeCheckerStateKt.m157418a(z2, z3, this, this.f179221d, this.f179220c);
        }
        final KotlinTypePreparator kotlinTypePreparator = this.f179221d;
        final KotlinTypeRefiner kotlinTypeRefiner = this.f179220c;
        return new TypeCheckerState(z2, z3, this, kotlinTypePreparator, kotlinTypeRefiner) { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilTypeSystemContext$newTypeCheckerState$1

            /* JADX INFO: renamed from: k */
            final /* synthetic */ OverridingUtilTypeSystemContext f179223k;

            {
                this.f179223k = this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState
            /* JADX INFO: renamed from: f */
            public boolean mo156531f(KotlinTypeMarker subType, KotlinTypeMarker superType) {
                Intrinsics.m151744j(subType, "subType");
                Intrinsics.m151744j(superType, "superType");
                if (!(subType instanceof KotlinType)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (superType instanceof KotlinType) {
                    return ((Boolean) this.f179223k.f179222e.invoke(subType, superType)).booleanValue();
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: J */
    public TypeArgumentMarker mo156462J(CapturedTypeConstructorMarker capturedTypeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157465j0(this, capturedTypeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: K */
    public KotlinTypeMarker mo156463K(CapturedTypeMarker capturedTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157453d0(this, capturedTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: L */
    public boolean mo156464L(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157427H(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: M */
    public boolean mo156465M(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157433N(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: N */
    public SimpleTypeMarker mo156466N(KotlinTypeMarker kotlinTypeMarker) {
        SimpleTypeMarker simpleTypeMarkerMo156485d;
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        FlexibleTypeMarker flexibleTypeMarkerMo156458G = mo156458G(kotlinTypeMarker);
        if (flexibleTypeMarkerMo156458G != null && (simpleTypeMarkerMo156485d = mo156485d(flexibleTypeMarkerMo156458G)) != null) {
            return simpleTypeMarkerMo156485d;
        }
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        Intrinsics.m151741g(simpleTypeMarkerMo156479a);
        return simpleTypeMarkerMo156479a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: O */
    public TypeVariance mo156467O(TypeArgumentMarker typeArgumentMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157420A(this, typeArgumentMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: P */
    public boolean mo156468P(KotlinTypeMarker kotlinTypeMarker, FqName fqName) {
        return ClassicTypeSystemContext.DefaultImpls.m157422C(this, kotlinTypeMarker, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: Q */
    public KotlinTypeMarker mo156469Q(TypeArgumentMarker typeArgumentMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157484v(this, typeArgumentMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: R */
    public KotlinTypeMarker mo156470R(KotlinTypeMarker kotlinTypeMarker) {
        SimpleTypeMarker simpleTypeMarkerMo156489f;
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        return (simpleTypeMarkerMo156479a == null || (simpleTypeMarkerMo156489f = mo156489f(simpleTypeMarkerMo156479a, true)) == null) ? kotlinTypeMarker : simpleTypeMarkerMo156489f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: S */
    public boolean mo156471S(CapturedTypeMarker capturedTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157440U(this, capturedTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: T */
    public boolean mo156472T(TypeParameterMarker typeParameterMarker, TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157423D(this, typeParameterMarker, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: U */
    public TypeArgumentListMarker mo156473U(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157450c(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: V */
    public boolean mo156474V(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        return (simpleTypeMarkerMo156479a != null ? mo156481b(simpleTypeMarkerMo156479a) : null) != null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: W */
    public TypeParameterMarker mo156475W(TypeConstructorMarker typeConstructorMarker, int i3) {
        return ClassicTypeSystemContext.DefaultImpls.m157478q(this, typeConstructorMarker, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: X */
    public TypeParameterMarker mo156476X(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157486x(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: Y */
    public boolean mo156477Y(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157435P(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: Z */
    public TypeVariance mo156478Z(TypeParameterMarker typeParameterMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157421B(this, typeParameterMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: a */
    public SimpleTypeMarker mo156479a(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157462i(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: a0 */
    public int mo156480a0(TypeArgumentListMarker typeArgumentListMarker) {
        Intrinsics.m151744j(typeArgumentListMarker, "<this>");
        if (typeArgumentListMarker instanceof SimpleTypeMarker) {
            return mo156495i((KotlinTypeMarker) typeArgumentListMarker);
        }
        if (typeArgumentListMarker instanceof ArgumentList) {
            return ((ArgumentList) typeArgumentListMarker).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + typeArgumentListMarker + ", " + Reflection.m151767b(typeArgumentListMarker.getClass())).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: b */
    public CapturedTypeMarker mo156481b(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157452d(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: b0 */
    public List mo156482b0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157474o(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: c */
    public boolean mo156483c(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157441V(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: c0 */
    public boolean mo156484c0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157431L(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: d */
    public SimpleTypeMarker mo156485d(FlexibleTypeMarker flexibleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157451c0(this, flexibleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: d0 */
    public TypeArgumentMarker mo156486d0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157464j(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: e */
    public TypeConstructorMarker mo156487e(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157473n0(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: e0 */
    public CapturedTypeConstructorMarker mo156488e0(CapturedTypeMarker capturedTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157471m0(this, capturedTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: f */
    public SimpleTypeMarker mo156489f(SimpleTypeMarker simpleTypeMarker, boolean z2) {
        return ClassicTypeSystemContext.DefaultImpls.m157479q0(this, simpleTypeMarker, z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: f0 */
    public TypeArgumentMarker mo156490f0(KotlinTypeMarker kotlinTypeMarker, int i3) {
        return ClassicTypeSystemContext.DefaultImpls.m157472n(this, kotlinTypeMarker, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: g */
    public SimpleTypeMarker mo156491g(FlexibleTypeMarker flexibleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157475o0(this, flexibleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: g0 */
    public PrimitiveType mo156492g0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157482t(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: h */
    public boolean mo156493h(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157449b0(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: h0 */
    public boolean mo156494h0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157437R(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: i */
    public int mo156495i(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157448b(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: i0 */
    public boolean mo156496i0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157447a0(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: j */
    public TypeArgumentMarker mo156497j(TypeArgumentListMarker typeArgumentListMarker, int i3) {
        Intrinsics.m151744j(typeArgumentListMarker, "<this>");
        if (typeArgumentListMarker instanceof SimpleTypeMarker) {
            return mo156490f0((KotlinTypeMarker) typeArgumentListMarker, i3);
        }
        if (typeArgumentListMarker instanceof ArgumentList) {
            TypeArgumentMarker typeArgumentMarker = ((ArgumentList) typeArgumentListMarker).get(i3);
            Intrinsics.m151743i(typeArgumentMarker, "get(index)");
            return typeArgumentMarker;
        }
        throw new IllegalStateException(("unknown type argument list type: " + typeArgumentListMarker + ", " + Reflection.m151767b(typeArgumentListMarker.getClass())).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: j0 */
    public TypeArgumentMarker mo156498j0(SimpleTypeMarker simpleTypeMarker, int i3) {
        Intrinsics.m151744j(simpleTypeMarker, "<this>");
        if (i3 < 0 || i3 >= mo156495i(simpleTypeMarker)) {
            return null;
        }
        return mo156490f0(simpleTypeMarker, i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.ClassicTypeSystemContext
    /* JADX INFO: renamed from: k */
    public KotlinTypeMarker mo156499k(SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        return ClassicTypeSystemContext.DefaultImpls.m157470m(this, simpleTypeMarker, simpleTypeMarker2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: k0 */
    public boolean mo156500k0(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157439T(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: l */
    public KotlinTypeMarker mo156501l(KotlinTypeMarker kotlinTypeMarker, boolean z2) {
        return ClassicTypeSystemContext.DefaultImpls.m157477p0(this, kotlinTypeMarker, z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: l0 */
    public int mo156502l0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157461h0(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: m */
    public SimpleTypeMarker mo156503m(DefinitelyNotNullTypeMarker definitelyNotNullTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157459g0(this, definitelyNotNullTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: m0 */
    public PrimitiveType mo156504m0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157481s(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: n */
    public boolean mo156505n(TypeArgumentMarker typeArgumentMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157443X(this, typeArgumentMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: n0 */
    public SimpleTypeMarker mo156506n0(SimpleTypeMarker simpleTypeMarker) {
        SimpleTypeMarker simpleTypeMarkerMo156503m;
        Intrinsics.m151744j(simpleTypeMarker, "<this>");
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerMo156451C0 = mo156451C0(simpleTypeMarker);
        return (definitelyNotNullTypeMarkerMo156451C0 == null || (simpleTypeMarkerMo156503m = mo156503m(definitelyNotNullTypeMarkerMo156451C0)) == null) ? simpleTypeMarker : simpleTypeMarkerMo156503m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: o */
    public SimpleTypeMarker mo156507o(KotlinTypeMarker kotlinTypeMarker) {
        SimpleTypeMarker simpleTypeMarkerMo156491g;
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        FlexibleTypeMarker flexibleTypeMarkerMo156458G = mo156458G(kotlinTypeMarker);
        if (flexibleTypeMarkerMo156458G != null && (simpleTypeMarkerMo156491g = mo156491g(flexibleTypeMarkerMo156458G)) != null) {
            return simpleTypeMarkerMo156491g;
        }
        SimpleTypeMarker simpleTypeMarkerMo156479a = mo156479a(kotlinTypeMarker);
        Intrinsics.m151741g(simpleTypeMarkerMo156479a);
        return simpleTypeMarkerMo156479a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: o0 */
    public Collection mo156508o0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157469l0(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: p */
    public boolean mo156509p(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157434O(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: p0 */
    public Collection mo156510p0(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157463i0(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: q */
    public boolean mo156511q(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157430K(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: q0 */
    public RawTypeMarker mo156512q0(FlexibleTypeMarker flexibleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157460h(this, flexibleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: r */
    public boolean mo156513r(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157426G(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: r0 */
    public boolean mo156514r0(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return mo156509p(mo156466N(kotlinTypeMarker)) != mo156509p(mo156507o(kotlinTypeMarker));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: s */
    public boolean mo156515s(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157444Y(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: s0 */
    public TypeCheckerState.SupertypesPolicy mo156516s0(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157467k0(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: t */
    public boolean mo156517t(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157432M(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: t0 */
    public boolean mo156518t0(SimpleTypeMarker simpleTypeMarker) {
        Intrinsics.m151744j(simpleTypeMarker, "<this>");
        return mo156517t(mo156487e(simpleTypeMarker));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemOptimizationContext
    /* JADX INFO: renamed from: u */
    public boolean mo156519u(SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        return ClassicTypeSystemContext.DefaultImpls.m157424E(this, simpleTypeMarker, simpleTypeMarker2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: u0 */
    public FqNameUnsafe mo156520u0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157476p(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: v */
    public boolean mo156521v(SimpleTypeMarker simpleTypeMarker) {
        Intrinsics.m151744j(simpleTypeMarker, "<this>");
        return mo156464L(mo156487e(simpleTypeMarker));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: v0 */
    public KotlinTypeMarker mo156522v0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157455e0(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: w */
    public boolean mo156523w(SimpleTypeMarker simpleTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157445Z(this, simpleTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: w0 */
    public KotlinTypeMarker mo156524w0(KotlinTypeMarker kotlinTypeMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157487y(this, kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: x */
    public List mo156525x(TypeParameterMarker typeParameterMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157488z(this, typeParameterMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: x0 */
    public List mo156526x0(TypeConstructorMarker typeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157480r(this, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: y */
    public KotlinTypeMarker mo156527y(TypeParameterMarker typeParameterMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157483u(this, typeParameterMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: y0 */
    public boolean mo156528y0(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.m151744j(kotlinTypeMarker, "<this>");
        return mo156446A(mo156452D(kotlinTypeMarker)) && !mo156494h0(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: z */
    public List mo156529z(SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker constructor) {
        Intrinsics.m151744j(simpleTypeMarker, "<this>");
        Intrinsics.m151744j(constructor, "constructor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    /* JADX INFO: renamed from: z0 */
    public TypeParameterMarker mo156530z0(TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker) {
        return ClassicTypeSystemContext.DefaultImpls.m157485w(this, typeVariableTypeConstructorMarker);
    }
}
