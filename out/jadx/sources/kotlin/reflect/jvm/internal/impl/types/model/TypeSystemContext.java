package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public interface TypeSystemContext extends TypeSystemOptimizationContext {
    /* JADX INFO: renamed from: A */
    boolean mo156446A(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: A0 */
    boolean mo156447A0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: B */
    boolean mo156448B(CapturedTypeMarker capturedTypeMarker);

    /* JADX INFO: renamed from: B0 */
    SimpleTypeMarker mo156449B0(SimpleTypeMarker simpleTypeMarker, CaptureStatus captureStatus);

    /* JADX INFO: renamed from: C */
    boolean mo156450C(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: C0 */
    DefinitelyNotNullTypeMarker mo156451C0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: D */
    TypeConstructorMarker mo156452D(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: D0 */
    boolean mo156453D0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: E */
    boolean mo156454E(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: E0 */
    DynamicTypeMarker mo156455E0(FlexibleTypeMarker flexibleTypeMarker);

    /* JADX INFO: renamed from: F */
    boolean mo156456F(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: F0 */
    boolean mo156457F0(TypeConstructorMarker typeConstructorMarker, TypeConstructorMarker typeConstructorMarker2);

    /* JADX INFO: renamed from: G */
    FlexibleTypeMarker mo156458G(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: H */
    KotlinTypeMarker mo156459H(List list);

    /* JADX INFO: renamed from: I */
    CaptureStatus mo156460I(CapturedTypeMarker capturedTypeMarker);

    /* JADX INFO: renamed from: J */
    TypeArgumentMarker mo156462J(CapturedTypeConstructorMarker capturedTypeConstructorMarker);

    /* JADX INFO: renamed from: K */
    KotlinTypeMarker mo156463K(CapturedTypeMarker capturedTypeMarker);

    /* JADX INFO: renamed from: L */
    boolean mo156464L(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: M */
    boolean mo156465M(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: N */
    SimpleTypeMarker mo156466N(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: O */
    TypeVariance mo156467O(TypeArgumentMarker typeArgumentMarker);

    /* JADX INFO: renamed from: Q */
    KotlinTypeMarker mo156469Q(TypeArgumentMarker typeArgumentMarker);

    /* JADX INFO: renamed from: S */
    boolean mo156471S(CapturedTypeMarker capturedTypeMarker);

    /* JADX INFO: renamed from: T */
    boolean mo156472T(TypeParameterMarker typeParameterMarker, TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: U */
    TypeArgumentListMarker mo156473U(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: V */
    boolean mo156474V(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: W */
    TypeParameterMarker mo156475W(TypeConstructorMarker typeConstructorMarker, int i3);

    /* JADX INFO: renamed from: X */
    TypeParameterMarker mo156476X(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: Y */
    boolean mo156477Y(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: Z */
    TypeVariance mo156478Z(TypeParameterMarker typeParameterMarker);

    /* JADX INFO: renamed from: a */
    SimpleTypeMarker mo156479a(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: a0 */
    int mo156480a0(TypeArgumentListMarker typeArgumentListMarker);

    /* JADX INFO: renamed from: b */
    CapturedTypeMarker mo156481b(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: b0 */
    List mo156482b0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: c */
    boolean mo156483c(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: d */
    SimpleTypeMarker mo156485d(FlexibleTypeMarker flexibleTypeMarker);

    /* JADX INFO: renamed from: d0 */
    TypeArgumentMarker mo156486d0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: e */
    TypeConstructorMarker mo156487e(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: e0 */
    CapturedTypeConstructorMarker mo156488e0(CapturedTypeMarker capturedTypeMarker);

    /* JADX INFO: renamed from: f */
    SimpleTypeMarker mo156489f(SimpleTypeMarker simpleTypeMarker, boolean z2);

    /* JADX INFO: renamed from: f0 */
    TypeArgumentMarker mo156490f0(KotlinTypeMarker kotlinTypeMarker, int i3);

    /* JADX INFO: renamed from: g */
    SimpleTypeMarker mo156491g(FlexibleTypeMarker flexibleTypeMarker);

    /* JADX INFO: renamed from: h0 */
    boolean mo156494h0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: i */
    int mo156495i(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: i0 */
    boolean mo156496i0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: j */
    TypeArgumentMarker mo156497j(TypeArgumentListMarker typeArgumentListMarker, int i3);

    /* JADX INFO: renamed from: j0 */
    TypeArgumentMarker mo156498j0(SimpleTypeMarker simpleTypeMarker, int i3);

    /* JADX INFO: renamed from: k0 */
    boolean mo156500k0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: l */
    KotlinTypeMarker mo156501l(KotlinTypeMarker kotlinTypeMarker, boolean z2);

    /* JADX INFO: renamed from: l0 */
    int mo156502l0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: m */
    SimpleTypeMarker mo156503m(DefinitelyNotNullTypeMarker definitelyNotNullTypeMarker);

    /* JADX INFO: renamed from: n */
    boolean mo156505n(TypeArgumentMarker typeArgumentMarker);

    /* JADX INFO: renamed from: n0 */
    SimpleTypeMarker mo156506n0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: o */
    SimpleTypeMarker mo156507o(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: o0 */
    Collection mo156508o0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: p */
    boolean mo156509p(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: p0 */
    Collection mo156510p0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: q */
    boolean mo156511q(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: q0 */
    RawTypeMarker mo156512q0(FlexibleTypeMarker flexibleTypeMarker);

    /* JADX INFO: renamed from: r */
    boolean mo156513r(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: r0 */
    boolean mo156514r0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: s */
    boolean mo156515s(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: s0 */
    TypeCheckerState.SupertypesPolicy mo156516s0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: t */
    boolean mo156517t(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: t0 */
    boolean mo156518t0(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: v */
    boolean mo156521v(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: v0 */
    KotlinTypeMarker mo156522v0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: w */
    boolean mo156523w(SimpleTypeMarker simpleTypeMarker);

    /* JADX INFO: renamed from: x */
    List mo156525x(TypeParameterMarker typeParameterMarker);

    /* JADX INFO: renamed from: x0 */
    List mo156526x0(TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: y0 */
    boolean mo156528y0(KotlinTypeMarker kotlinTypeMarker);

    /* JADX INFO: renamed from: z */
    List mo156529z(SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker);

    /* JADX INFO: renamed from: z0 */
    TypeParameterMarker mo156530z0(TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker);
}
