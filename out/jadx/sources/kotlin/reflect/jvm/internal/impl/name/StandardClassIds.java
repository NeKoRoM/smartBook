package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class StandardClassIds {

    /* JADX INFO: renamed from: A */
    private static final ClassId f178788A;

    /* JADX INFO: renamed from: A0 */
    private static final ClassId f178789A0;

    /* JADX INFO: renamed from: B */
    private static final ClassId f178790B;

    /* JADX INFO: renamed from: B0 */
    private static final ClassId f178791B0;

    /* JADX INFO: renamed from: C */
    private static final ClassId f178792C;

    /* JADX INFO: renamed from: C0 */
    private static final ClassId f178793C0;

    /* JADX INFO: renamed from: D */
    private static final ClassId f178794D;

    /* JADX INFO: renamed from: E */
    private static final ClassId f178795E;

    /* JADX INFO: renamed from: F */
    private static final ClassId f178796F;

    /* JADX INFO: renamed from: G */
    private static final ClassId f178797G;

    /* JADX INFO: renamed from: H */
    private static final ClassId f178798H;

    /* JADX INFO: renamed from: I */
    private static final ClassId f178799I;

    /* JADX INFO: renamed from: J */
    private static final ClassId f178800J;

    /* JADX INFO: renamed from: K */
    private static final ClassId f178801K;

    /* JADX INFO: renamed from: L */
    private static final ClassId f178802L;

    /* JADX INFO: renamed from: M */
    private static final ClassId f178803M;

    /* JADX INFO: renamed from: N */
    private static final ClassId f178804N;

    /* JADX INFO: renamed from: O */
    private static final ClassId f178805O;

    /* JADX INFO: renamed from: P */
    private static final ClassId f178806P;

    /* JADX INFO: renamed from: Q */
    private static final ClassId f178807Q;

    /* JADX INFO: renamed from: R */
    private static final ClassId f178808R;

    /* JADX INFO: renamed from: S */
    private static final ClassId f178809S;

    /* JADX INFO: renamed from: T */
    private static final ClassId f178810T;

    /* JADX INFO: renamed from: U */
    private static final ClassId f178811U;

    /* JADX INFO: renamed from: V */
    private static final ClassId f178812V;

    /* JADX INFO: renamed from: W */
    private static final ClassId f178813W;

    /* JADX INFO: renamed from: X */
    private static final Set f178814X;

    /* JADX INFO: renamed from: Y */
    private static final Map f178815Y;

    /* JADX INFO: renamed from: Z */
    private static final Map f178816Z;

    /* JADX INFO: renamed from: a */
    public static final StandardClassIds f178817a = new StandardClassIds();

    /* JADX INFO: renamed from: a0 */
    private static final Set f178818a0;

    /* JADX INFO: renamed from: b */
    private static final FqName f178819b;

    /* JADX INFO: renamed from: b0 */
    private static final Map f178820b0;

    /* JADX INFO: renamed from: c */
    private static final FqName f178821c;

    /* JADX INFO: renamed from: c0 */
    private static final Map f178822c0;

    /* JADX INFO: renamed from: d */
    private static final FqName f178823d;

    /* JADX INFO: renamed from: d0 */
    private static final Set f178824d0;

    /* JADX INFO: renamed from: e */
    private static final FqName f178825e;

    /* JADX INFO: renamed from: e0 */
    private static final ClassId f178826e0;

    /* JADX INFO: renamed from: f */
    private static final FqName f178827f;

    /* JADX INFO: renamed from: f0 */
    private static final ClassId f178828f0;

    /* JADX INFO: renamed from: g */
    private static final FqName f178829g;

    /* JADX INFO: renamed from: g0 */
    private static final ClassId f178830g0;

    /* JADX INFO: renamed from: h */
    private static final FqName f178831h;

    /* JADX INFO: renamed from: h0 */
    private static final ClassId f178832h0;

    /* JADX INFO: renamed from: i */
    private static final FqName f178833i;

    /* JADX INFO: renamed from: i0 */
    private static final ClassId f178834i0;

    /* JADX INFO: renamed from: j */
    private static final FqName f178835j;

    /* JADX INFO: renamed from: j0 */
    private static final ClassId f178836j0;

    /* JADX INFO: renamed from: k */
    private static final FqName f178837k;

    /* JADX INFO: renamed from: k0 */
    private static final ClassId f178838k0;

    /* JADX INFO: renamed from: l */
    private static final FqName f178839l;

    /* JADX INFO: renamed from: l0 */
    private static final ClassId f178840l0;

    /* JADX INFO: renamed from: m */
    private static final Set f178841m;

    /* JADX INFO: renamed from: m0 */
    private static final ClassId f178842m0;

    /* JADX INFO: renamed from: n */
    private static final ClassId f178843n;

    /* JADX INFO: renamed from: n0 */
    private static final ClassId f178844n0;

    /* JADX INFO: renamed from: o */
    private static final ClassId f178845o;

    /* JADX INFO: renamed from: o0 */
    private static final ClassId f178846o0;

    /* JADX INFO: renamed from: p */
    private static final ClassId f178847p;

    /* JADX INFO: renamed from: p0 */
    private static final ClassId f178848p0;

    /* JADX INFO: renamed from: q */
    private static final ClassId f178849q;

    /* JADX INFO: renamed from: q0 */
    private static final ClassId f178850q0;

    /* JADX INFO: renamed from: r */
    private static final ClassId f178851r;

    /* JADX INFO: renamed from: r0 */
    private static final ClassId f178852r0;

    /* JADX INFO: renamed from: s */
    private static final ClassId f178853s;

    /* JADX INFO: renamed from: s0 */
    private static final ClassId f178854s0;

    /* JADX INFO: renamed from: t */
    private static final ClassId f178855t;

    /* JADX INFO: renamed from: t0 */
    private static final ClassId f178856t0;

    /* JADX INFO: renamed from: u */
    private static final ClassId f178857u;

    /* JADX INFO: renamed from: u0 */
    private static final ClassId f178858u0;

    /* JADX INFO: renamed from: v */
    private static final ClassId f178859v;

    /* JADX INFO: renamed from: v0 */
    private static final ClassId f178860v0;

    /* JADX INFO: renamed from: w */
    private static final ClassId f178861w;

    /* JADX INFO: renamed from: w0 */
    private static final ClassId f178862w0;

    /* JADX INFO: renamed from: x */
    private static final ClassId f178863x;

    /* JADX INFO: renamed from: x0 */
    private static final ClassId f178864x0;

    /* JADX INFO: renamed from: y */
    private static final ClassId f178865y;

    /* JADX INFO: renamed from: y0 */
    private static final ClassId f178866y0;

    /* JADX INFO: renamed from: z */
    private static final ClassId f178867z;

    /* JADX INFO: renamed from: z0 */
    private static final ClassId f178868z0;

    static {
        FqName fqName = new FqName("kotlin");
        f178819b = fqName;
        FqName fqNameM155632c = fqName.m155632c(Name.m155663g("reflect"));
        Intrinsics.m151743i(fqNameM155632c, "BASE_KOTLIN_PACKAGE.chil…me.identifier(\"reflect\"))");
        f178821c = fqNameM155632c;
        FqName fqNameM155632c2 = fqName.m155632c(Name.m155663g("collections"));
        Intrinsics.m151743i(fqNameM155632c2, "BASE_KOTLIN_PACKAGE.chil…dentifier(\"collections\"))");
        f178823d = fqNameM155632c2;
        FqName fqNameM155632c3 = fqName.m155632c(Name.m155663g("ranges"));
        Intrinsics.m151743i(fqNameM155632c3, "BASE_KOTLIN_PACKAGE.chil…ame.identifier(\"ranges\"))");
        f178825e = fqNameM155632c3;
        FqName fqNameM155632c4 = fqName.m155632c(Name.m155663g("jvm"));
        Intrinsics.m151743i(fqNameM155632c4, "BASE_KOTLIN_PACKAGE.child(Name.identifier(\"jvm\"))");
        f178827f = fqNameM155632c4;
        FqName fqNameM155632c5 = fqNameM155632c4.m155632c(Name.m155663g("internal"));
        Intrinsics.m151743i(fqNameM155632c5, "BASE_JVM_PACKAGE.child(N…e.identifier(\"internal\"))");
        f178829g = fqNameM155632c5;
        FqName fqNameM155632c6 = fqName.m155632c(Name.m155663g("annotation"));
        Intrinsics.m151743i(fqNameM155632c6, "BASE_KOTLIN_PACKAGE.chil…identifier(\"annotation\"))");
        f178831h = fqNameM155632c6;
        FqName fqNameM155632c7 = fqName.m155632c(Name.m155663g("internal"));
        Intrinsics.m151743i(fqNameM155632c7, "BASE_KOTLIN_PACKAGE.chil…e.identifier(\"internal\"))");
        f178833i = fqNameM155632c7;
        FqName fqNameM155632c8 = fqNameM155632c7.m155632c(Name.m155663g("ir"));
        Intrinsics.m151743i(fqNameM155632c8, "BASE_INTERNAL_PACKAGE.child(Name.identifier(\"ir\"))");
        f178835j = fqNameM155632c8;
        FqName fqNameM155632c9 = fqName.m155632c(Name.m155663g("coroutines"));
        Intrinsics.m151743i(fqNameM155632c9, "BASE_KOTLIN_PACKAGE.chil…identifier(\"coroutines\"))");
        f178837k = fqNameM155632c9;
        FqName fqNameM155632c10 = fqName.m155632c(Name.m155663g("enums"));
        Intrinsics.m151743i(fqNameM155632c10, "BASE_KOTLIN_PACKAGE.chil…Name.identifier(\"enums\"))");
        f178839l = fqNameM155632c10;
        f178841m = SetsKt.m151246i(fqName, fqNameM155632c2, fqNameM155632c3, fqNameM155632c6, fqNameM155632c, fqNameM155632c7, fqNameM155632c9);
        f178843n = StandardClassIdsKt.m155699l("Nothing");
        f178845o = StandardClassIdsKt.m155699l("Unit");
        f178847p = StandardClassIdsKt.m155699l("Any");
        f178849q = StandardClassIdsKt.m155699l("Enum");
        f178851r = StandardClassIdsKt.m155699l("Annotation");
        f178853s = StandardClassIdsKt.m155699l("Array");
        ClassId classIdM155699l = StandardClassIdsKt.m155699l("Boolean");
        f178855t = classIdM155699l;
        ClassId classIdM155699l2 = StandardClassIdsKt.m155699l("Char");
        f178857u = classIdM155699l2;
        ClassId classIdM155699l3 = StandardClassIdsKt.m155699l("Byte");
        f178859v = classIdM155699l3;
        ClassId classIdM155699l4 = StandardClassIdsKt.m155699l("Short");
        f178861w = classIdM155699l4;
        ClassId classIdM155699l5 = StandardClassIdsKt.m155699l("Int");
        f178863x = classIdM155699l5;
        ClassId classIdM155699l6 = StandardClassIdsKt.m155699l("Long");
        f178865y = classIdM155699l6;
        ClassId classIdM155699l7 = StandardClassIdsKt.m155699l("Float");
        f178867z = classIdM155699l7;
        ClassId classIdM155699l8 = StandardClassIdsKt.m155699l("Double");
        f178788A = classIdM155699l8;
        f178790B = StandardClassIdsKt.m155707t(classIdM155699l3);
        f178792C = StandardClassIdsKt.m155707t(classIdM155699l4);
        f178794D = StandardClassIdsKt.m155707t(classIdM155699l5);
        f178795E = StandardClassIdsKt.m155707t(classIdM155699l6);
        f178796F = StandardClassIdsKt.m155699l("CharSequence");
        f178797G = StandardClassIdsKt.m155699l("String");
        f178798H = StandardClassIdsKt.m155699l("Throwable");
        f178799I = StandardClassIdsKt.m155699l("Cloneable");
        f178800J = StandardClassIdsKt.m155706s("KProperty");
        f178801K = StandardClassIdsKt.m155706s("KMutableProperty");
        f178802L = StandardClassIdsKt.m155706s("KProperty0");
        f178803M = StandardClassIdsKt.m155706s("KMutableProperty0");
        f178804N = StandardClassIdsKt.m155706s("KProperty1");
        f178805O = StandardClassIdsKt.m155706s("KMutableProperty1");
        f178806P = StandardClassIdsKt.m155706s("KProperty2");
        f178807Q = StandardClassIdsKt.m155706s("KMutableProperty2");
        f178808R = StandardClassIdsKt.m155706s("KFunction");
        f178809S = StandardClassIdsKt.m155706s("KClass");
        f178810T = StandardClassIdsKt.m155706s("KCallable");
        f178811U = StandardClassIdsKt.m155699l("Comparable");
        f178812V = StandardClassIdsKt.m155699l("Number");
        f178813W = StandardClassIdsKt.m155699l("Function");
        Set setI = SetsKt.m151246i(classIdM155699l, classIdM155699l2, classIdM155699l3, classIdM155699l4, classIdM155699l5, classIdM155699l6, classIdM155699l7, classIdM155699l8);
        f178814X = setI;
        Set set = setI;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(set, 10)), 16));
        for (Object obj : set) {
            Name nameM155626j = ((ClassId) obj).m155626j();
            Intrinsics.m151743i(nameM155626j, "id.shortClassName");
            linkedHashMap.put(obj, StandardClassIdsKt.m155704q(nameM155626j));
        }
        f178815Y = linkedHashMap;
        f178816Z = StandardClassIdsKt.m155703p(linkedHashMap);
        Set setI2 = SetsKt.m151246i(f178790B, f178792C, f178794D, f178795E);
        f178818a0 = setI2;
        Set set2 = setI2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(set2, 10)), 16));
        for (Object obj2 : set2) {
            Name nameM155626j2 = ((ClassId) obj2).m155626j();
            Intrinsics.m151743i(nameM155626j2, "id.shortClassName");
            linkedHashMap2.put(obj2, StandardClassIdsKt.m155704q(nameM155626j2));
        }
        f178820b0 = linkedHashMap2;
        f178822c0 = StandardClassIdsKt.m155703p(linkedHashMap2);
        f178824d0 = SetsKt.m151250m(SetsKt.m151249l(f178814X, f178818a0), f178797G);
        f178826e0 = StandardClassIdsKt.m155701n("Continuation");
        f178828f0 = StandardClassIdsKt.m155700m("Iterator");
        f178830g0 = StandardClassIdsKt.m155700m("Iterable");
        f178832h0 = StandardClassIdsKt.m155700m("Collection");
        f178834i0 = StandardClassIdsKt.m155700m("List");
        f178836j0 = StandardClassIdsKt.m155700m("ListIterator");
        f178838k0 = StandardClassIdsKt.m155700m("Set");
        ClassId classIdM155700m = StandardClassIdsKt.m155700m("Map");
        f178840l0 = classIdM155700m;
        f178842m0 = StandardClassIdsKt.m155700m("MutableIterator");
        f178844n0 = StandardClassIdsKt.m155700m("CharIterator");
        f178846o0 = StandardClassIdsKt.m155700m("MutableIterable");
        f178848p0 = StandardClassIdsKt.m155700m("MutableCollection");
        f178850q0 = StandardClassIdsKt.m155700m("MutableList");
        f178852r0 = StandardClassIdsKt.m155700m("MutableListIterator");
        f178854s0 = StandardClassIdsKt.m155700m("MutableSet");
        ClassId classIdM155700m2 = StandardClassIdsKt.m155700m("MutableMap");
        f178856t0 = classIdM155700m2;
        ClassId classIdM155622d = classIdM155700m.m155622d(Name.m155663g("Entry"));
        Intrinsics.m151743i(classIdM155622d, "Map.createNestedClassId(Name.identifier(\"Entry\"))");
        f178858u0 = classIdM155622d;
        ClassId classIdM155622d2 = classIdM155700m2.m155622d(Name.m155663g("MutableEntry"));
        Intrinsics.m151743i(classIdM155622d2, "MutableMap.createNestedC…entifier(\"MutableEntry\"))");
        f178860v0 = classIdM155622d2;
        f178862w0 = StandardClassIdsKt.m155699l("Result");
        f178864x0 = StandardClassIdsKt.m155705r("IntRange");
        f178866y0 = StandardClassIdsKt.m155705r("LongRange");
        f178868z0 = StandardClassIdsKt.m155705r("CharRange");
        f178789A0 = StandardClassIdsKt.m155698k("AnnotationRetention");
        f178791B0 = StandardClassIdsKt.m155698k("AnnotationTarget");
        f178793C0 = StandardClassIdsKt.m155702o("EnumEntries");
    }

    private StandardClassIds() {
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m155674a() {
        return f178853s;
    }

    /* JADX INFO: renamed from: b */
    public final FqName m155675b() {
        return f178831h;
    }

    /* JADX INFO: renamed from: c */
    public final FqName m155676c() {
        return f178823d;
    }

    /* JADX INFO: renamed from: d */
    public final FqName m155677d() {
        return f178837k;
    }

    /* JADX INFO: renamed from: e */
    public final FqName m155678e() {
        return f178839l;
    }

    /* JADX INFO: renamed from: f */
    public final FqName m155679f() {
        return f178819b;
    }

    /* JADX INFO: renamed from: g */
    public final FqName m155680g() {
        return f178825e;
    }

    /* JADX INFO: renamed from: h */
    public final FqName m155681h() {
        return f178821c;
    }

    /* JADX INFO: renamed from: i */
    public final ClassId m155682i() {
        return f178793C0;
    }

    /* JADX INFO: renamed from: j */
    public final ClassId m155683j() {
        return f178809S;
    }

    /* JADX INFO: renamed from: k */
    public final ClassId m155684k() {
        return f178808R;
    }

    /* JADX INFO: renamed from: l */
    public final ClassId m155685l() {
        return f178850q0;
    }

    /* JADX INFO: renamed from: m */
    public final ClassId m155686m() {
        return f178856t0;
    }

    /* JADX INFO: renamed from: n */
    public final ClassId m155687n() {
        return f178854s0;
    }
}
