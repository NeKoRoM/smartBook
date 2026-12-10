package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class StandardNames {

    /* JADX INFO: renamed from: A */
    public static final FqName f176469A;

    /* JADX INFO: renamed from: B */
    private static final FqName f176470B;

    /* JADX INFO: renamed from: C */
    public static final Set f176471C;

    /* JADX INFO: renamed from: a */
    public static final StandardNames f176472a = new StandardNames();

    /* JADX INFO: renamed from: b */
    public static final Name f176473b;

    /* JADX INFO: renamed from: c */
    public static final Name f176474c;

    /* JADX INFO: renamed from: d */
    public static final Name f176475d;

    /* JADX INFO: renamed from: e */
    public static final Name f176476e;

    /* JADX INFO: renamed from: f */
    public static final Name f176477f;

    /* JADX INFO: renamed from: g */
    public static final Name f176478g;

    /* JADX INFO: renamed from: h */
    public static final String f176479h;

    /* JADX INFO: renamed from: i */
    public static final Name f176480i;

    /* JADX INFO: renamed from: j */
    public static final Name f176481j;

    /* JADX INFO: renamed from: k */
    public static final Name f176482k;

    /* JADX INFO: renamed from: l */
    public static final Name f176483l;

    /* JADX INFO: renamed from: m */
    public static final FqName f176484m;

    /* JADX INFO: renamed from: n */
    public static final FqName f176485n;

    /* JADX INFO: renamed from: o */
    public static final FqName f176486o;

    /* JADX INFO: renamed from: p */
    public static final FqName f176487p;

    /* JADX INFO: renamed from: q */
    public static final FqName f176488q;

    /* JADX INFO: renamed from: r */
    public static final FqName f176489r;

    /* JADX INFO: renamed from: s */
    public static final FqName f176490s;

    /* JADX INFO: renamed from: t */
    public static final List f176491t;

    /* JADX INFO: renamed from: u */
    public static final Name f176492u;

    /* JADX INFO: renamed from: v */
    public static final FqName f176493v;

    /* JADX INFO: renamed from: w */
    public static final FqName f176494w;

    /* JADX INFO: renamed from: x */
    public static final FqName f176495x;

    /* JADX INFO: renamed from: y */
    public static final FqName f176496y;

    /* JADX INFO: renamed from: z */
    public static final FqName f176497z;

    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    public static final class FqNames {

        /* JADX INFO: renamed from: A */
        public static final FqName f176498A;

        /* JADX INFO: renamed from: A0 */
        public static final ClassId f176499A0;

        /* JADX INFO: renamed from: B */
        public static final FqName f176500B;

        /* JADX INFO: renamed from: B0 */
        public static final ClassId f176501B0;

        /* JADX INFO: renamed from: C */
        public static final FqName f176502C;

        /* JADX INFO: renamed from: C0 */
        public static final ClassId f176503C0;

        /* JADX INFO: renamed from: D */
        public static final FqName f176504D;

        /* JADX INFO: renamed from: D0 */
        public static final FqName f176505D0;

        /* JADX INFO: renamed from: E */
        public static final FqName f176506E;

        /* JADX INFO: renamed from: E0 */
        public static final FqName f176507E0;

        /* JADX INFO: renamed from: F */
        public static final ClassId f176508F;

        /* JADX INFO: renamed from: F0 */
        public static final FqName f176509F0;

        /* JADX INFO: renamed from: G */
        public static final FqName f176510G;

        /* JADX INFO: renamed from: G0 */
        public static final FqName f176511G0;

        /* JADX INFO: renamed from: H */
        public static final FqName f176512H;

        /* JADX INFO: renamed from: H0 */
        public static final Set f176513H0;

        /* JADX INFO: renamed from: I */
        public static final ClassId f176514I;

        /* JADX INFO: renamed from: I0 */
        public static final Set f176515I0;

        /* JADX INFO: renamed from: J */
        public static final FqName f176516J;

        /* JADX INFO: renamed from: J0 */
        public static final Map f176517J0;

        /* JADX INFO: renamed from: K */
        public static final FqName f176518K;

        /* JADX INFO: renamed from: K0 */
        public static final Map f176519K0;

        /* JADX INFO: renamed from: L */
        public static final FqName f176520L;

        /* JADX INFO: renamed from: M */
        public static final ClassId f176521M;

        /* JADX INFO: renamed from: N */
        public static final FqName f176522N;

        /* JADX INFO: renamed from: O */
        public static final ClassId f176523O;

        /* JADX INFO: renamed from: P */
        public static final FqName f176524P;

        /* JADX INFO: renamed from: Q */
        public static final FqName f176525Q;

        /* JADX INFO: renamed from: R */
        public static final FqName f176526R;

        /* JADX INFO: renamed from: S */
        public static final FqName f176527S;

        /* JADX INFO: renamed from: T */
        public static final FqName f176528T;

        /* JADX INFO: renamed from: U */
        public static final FqName f176529U;

        /* JADX INFO: renamed from: V */
        public static final FqName f176530V;

        /* JADX INFO: renamed from: W */
        public static final FqName f176531W;

        /* JADX INFO: renamed from: X */
        public static final FqName f176532X;

        /* JADX INFO: renamed from: Y */
        public static final FqName f176533Y;

        /* JADX INFO: renamed from: Z */
        public static final FqName f176534Z;

        /* JADX INFO: renamed from: a */
        public static final FqNames f176535a;

        /* JADX INFO: renamed from: a0 */
        public static final FqName f176536a0;

        /* JADX INFO: renamed from: b */
        public static final FqNameUnsafe f176537b;

        /* JADX INFO: renamed from: b0 */
        public static final FqName f176538b0;

        /* JADX INFO: renamed from: c */
        public static final FqNameUnsafe f176539c;

        /* JADX INFO: renamed from: c0 */
        public static final FqName f176540c0;

        /* JADX INFO: renamed from: d */
        public static final FqNameUnsafe f176541d;

        /* JADX INFO: renamed from: d0 */
        public static final FqName f176542d0;

        /* JADX INFO: renamed from: e */
        public static final FqName f176543e;

        /* JADX INFO: renamed from: e0 */
        public static final FqName f176544e0;

        /* JADX INFO: renamed from: f */
        public static final FqNameUnsafe f176545f;

        /* JADX INFO: renamed from: f0 */
        public static final FqName f176546f0;

        /* JADX INFO: renamed from: g */
        public static final FqNameUnsafe f176547g;

        /* JADX INFO: renamed from: g0 */
        public static final FqName f176548g0;

        /* JADX INFO: renamed from: h */
        public static final FqNameUnsafe f176549h;

        /* JADX INFO: renamed from: h0 */
        public static final FqName f176550h0;

        /* JADX INFO: renamed from: i */
        public static final FqNameUnsafe f176551i;

        /* JADX INFO: renamed from: i0 */
        public static final FqName f176552i0;

        /* JADX INFO: renamed from: j */
        public static final FqNameUnsafe f176553j;

        /* JADX INFO: renamed from: j0 */
        public static final FqNameUnsafe f176554j0;

        /* JADX INFO: renamed from: k */
        public static final FqNameUnsafe f176555k;

        /* JADX INFO: renamed from: k0 */
        public static final FqNameUnsafe f176556k0;

        /* JADX INFO: renamed from: l */
        public static final FqNameUnsafe f176557l;

        /* JADX INFO: renamed from: l0 */
        public static final FqNameUnsafe f176558l0;

        /* JADX INFO: renamed from: m */
        public static final FqNameUnsafe f176559m;

        /* JADX INFO: renamed from: m0 */
        public static final FqNameUnsafe f176560m0;

        /* JADX INFO: renamed from: n */
        public static final FqNameUnsafe f176561n;

        /* JADX INFO: renamed from: n0 */
        public static final FqNameUnsafe f176562n0;

        /* JADX INFO: renamed from: o */
        public static final FqNameUnsafe f176563o;

        /* JADX INFO: renamed from: o0 */
        public static final FqNameUnsafe f176564o0;

        /* JADX INFO: renamed from: p */
        public static final FqNameUnsafe f176565p;

        /* JADX INFO: renamed from: p0 */
        public static final FqNameUnsafe f176566p0;

        /* JADX INFO: renamed from: q */
        public static final FqNameUnsafe f176567q;

        /* JADX INFO: renamed from: q0 */
        public static final FqNameUnsafe f176568q0;

        /* JADX INFO: renamed from: r */
        public static final FqNameUnsafe f176569r;

        /* JADX INFO: renamed from: r0 */
        public static final FqNameUnsafe f176570r0;

        /* JADX INFO: renamed from: s */
        public static final FqNameUnsafe f176571s;

        /* JADX INFO: renamed from: s0 */
        public static final FqNameUnsafe f176572s0;

        /* JADX INFO: renamed from: t */
        public static final FqNameUnsafe f176573t;

        /* JADX INFO: renamed from: t0 */
        public static final ClassId f176574t0;

        /* JADX INFO: renamed from: u */
        public static final FqName f176575u;

        /* JADX INFO: renamed from: u0 */
        public static final FqNameUnsafe f176576u0;

        /* JADX INFO: renamed from: v */
        public static final FqName f176577v;

        /* JADX INFO: renamed from: v0 */
        public static final FqName f176578v0;

        /* JADX INFO: renamed from: w */
        public static final FqNameUnsafe f176579w;

        /* JADX INFO: renamed from: w0 */
        public static final FqName f176580w0;

        /* JADX INFO: renamed from: x */
        public static final FqNameUnsafe f176581x;

        /* JADX INFO: renamed from: x0 */
        public static final FqName f176582x0;

        /* JADX INFO: renamed from: y */
        public static final FqName f176583y;

        /* JADX INFO: renamed from: y0 */
        public static final FqName f176584y0;

        /* JADX INFO: renamed from: z */
        public static final FqName f176585z;

        /* JADX INFO: renamed from: z0 */
        public static final ClassId f176586z0;

        static {
            FqNames fqNames = new FqNames();
            f176535a = fqNames;
            f176537b = fqNames.m152486d("Any");
            f176539c = fqNames.m152486d("Nothing");
            f176541d = fqNames.m152486d("Cloneable");
            f176543e = fqNames.m152485c("Suppress");
            f176545f = fqNames.m152486d("Unit");
            f176547g = fqNames.m152486d("CharSequence");
            f176549h = fqNames.m152486d("String");
            f176551i = fqNames.m152486d("Array");
            f176553j = fqNames.m152486d("Boolean");
            f176555k = fqNames.m152486d("Char");
            f176557l = fqNames.m152486d("Byte");
            f176559m = fqNames.m152486d("Short");
            f176561n = fqNames.m152486d("Int");
            f176563o = fqNames.m152486d("Long");
            f176565p = fqNames.m152486d("Float");
            f176567q = fqNames.m152486d("Double");
            f176569r = fqNames.m152486d("Number");
            f176571s = fqNames.m152486d("Enum");
            f176573t = fqNames.m152486d("Function");
            f176575u = fqNames.m152485c("Throwable");
            f176577v = fqNames.m152485c("Comparable");
            f176579w = fqNames.m152488f("IntRange");
            f176581x = fqNames.m152488f("LongRange");
            f176583y = fqNames.m152485c("Deprecated");
            f176585z = fqNames.m152485c("DeprecatedSinceKotlin");
            f176498A = fqNames.m152485c("DeprecationLevel");
            f176500B = fqNames.m152485c("ReplaceWith");
            f176502C = fqNames.m152485c("ExtensionFunctionType");
            f176504D = fqNames.m152485c("ContextFunctionTypeParams");
            FqName fqNameM152485c = fqNames.m152485c("ParameterName");
            f176506E = fqNameM152485c;
            ClassId classIdM155619m = ClassId.m155619m(fqNameM152485c);
            Intrinsics.m151743i(classIdM155619m, "topLevel(parameterName)");
            f176508F = classIdM155619m;
            f176510G = fqNames.m152485c("Annotation");
            FqName fqNameM152483a = fqNames.m152483a("Target");
            f176512H = fqNameM152483a;
            ClassId classIdM155619m2 = ClassId.m155619m(fqNameM152483a);
            Intrinsics.m151743i(classIdM155619m2, "topLevel(target)");
            f176514I = classIdM155619m2;
            f176516J = fqNames.m152483a("AnnotationTarget");
            f176518K = fqNames.m152483a("AnnotationRetention");
            FqName fqNameM152483a2 = fqNames.m152483a("Retention");
            f176520L = fqNameM152483a2;
            ClassId classIdM155619m3 = ClassId.m155619m(fqNameM152483a2);
            Intrinsics.m151743i(classIdM155619m3, "topLevel(retention)");
            f176521M = classIdM155619m3;
            FqName fqNameM152483a3 = fqNames.m152483a("Repeatable");
            f176522N = fqNameM152483a3;
            ClassId classIdM155619m4 = ClassId.m155619m(fqNameM152483a3);
            Intrinsics.m151743i(classIdM155619m4, "topLevel(repeatable)");
            f176523O = classIdM155619m4;
            f176524P = fqNames.m152483a("MustBeDocumented");
            f176525Q = fqNames.m152485c("UnsafeVariance");
            f176526R = fqNames.m152485c("PublishedApi");
            f176527S = fqNames.m152487e("AccessibleLateinitPropertyLiteral");
            f176528T = fqNames.m152484b("Iterator");
            f176529U = fqNames.m152484b("Iterable");
            f176530V = fqNames.m152484b("Collection");
            f176531W = fqNames.m152484b("List");
            f176532X = fqNames.m152484b("ListIterator");
            f176533Y = fqNames.m152484b("Set");
            FqName fqNameM152484b = fqNames.m152484b("Map");
            f176534Z = fqNameM152484b;
            FqName fqNameM155632c = fqNameM152484b.m155632c(Name.m155663g("Entry"));
            Intrinsics.m151743i(fqNameM155632c, "map.child(Name.identifier(\"Entry\"))");
            f176536a0 = fqNameM155632c;
            f176538b0 = fqNames.m152484b("MutableIterator");
            f176540c0 = fqNames.m152484b("MutableIterable");
            f176542d0 = fqNames.m152484b("MutableCollection");
            f176544e0 = fqNames.m152484b("MutableList");
            f176546f0 = fqNames.m152484b("MutableListIterator");
            f176548g0 = fqNames.m152484b("MutableSet");
            FqName fqNameM152484b2 = fqNames.m152484b("MutableMap");
            f176550h0 = fqNameM152484b2;
            FqName fqNameM155632c2 = fqNameM152484b2.m155632c(Name.m155663g("MutableEntry"));
            Intrinsics.m151743i(fqNameM155632c2, "mutableMap.child(Name.identifier(\"MutableEntry\"))");
            f176552i0 = fqNameM155632c2;
            f176554j0 = m152489g("KClass");
            f176556k0 = m152489g("KCallable");
            f176558l0 = m152489g("KProperty0");
            f176560m0 = m152489g("KProperty1");
            f176562n0 = m152489g("KProperty2");
            f176564o0 = m152489g("KMutableProperty0");
            f176566p0 = m152489g("KMutableProperty1");
            f176568q0 = m152489g("KMutableProperty2");
            FqNameUnsafe fqNameUnsafeM152489g = m152489g("KProperty");
            f176570r0 = fqNameUnsafeM152489g;
            f176572s0 = m152489g("KMutableProperty");
            ClassId classIdM155619m5 = ClassId.m155619m(fqNameUnsafeM152489g.m155652l());
            Intrinsics.m151743i(classIdM155619m5, "topLevel(kPropertyFqName.toSafe())");
            f176574t0 = classIdM155619m5;
            f176576u0 = m152489g("KDeclarationContainer");
            FqName fqNameM152485c2 = fqNames.m152485c("UByte");
            f176578v0 = fqNameM152485c2;
            FqName fqNameM152485c3 = fqNames.m152485c("UShort");
            f176580w0 = fqNameM152485c3;
            FqName fqNameM152485c4 = fqNames.m152485c("UInt");
            f176582x0 = fqNameM152485c4;
            FqName fqNameM152485c5 = fqNames.m152485c("ULong");
            f176584y0 = fqNameM152485c5;
            ClassId classIdM155619m6 = ClassId.m155619m(fqNameM152485c2);
            Intrinsics.m151743i(classIdM155619m6, "topLevel(uByteFqName)");
            f176586z0 = classIdM155619m6;
            ClassId classIdM155619m7 = ClassId.m155619m(fqNameM152485c3);
            Intrinsics.m151743i(classIdM155619m7, "topLevel(uShortFqName)");
            f176499A0 = classIdM155619m7;
            ClassId classIdM155619m8 = ClassId.m155619m(fqNameM152485c4);
            Intrinsics.m151743i(classIdM155619m8, "topLevel(uIntFqName)");
            f176501B0 = classIdM155619m8;
            ClassId classIdM155619m9 = ClassId.m155619m(fqNameM152485c5);
            Intrinsics.m151743i(classIdM155619m9, "topLevel(uLongFqName)");
            f176503C0 = classIdM155619m9;
            f176505D0 = fqNames.m152485c("UByteArray");
            f176507E0 = fqNames.m152485c("UShortArray");
            f176509F0 = fqNames.m152485c("UIntArray");
            f176511G0 = fqNames.m152485c("ULongArray");
            HashSet hashSetM157700f = CollectionsKt.m157700f(PrimitiveType.values().length);
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                hashSetM157700f.add(primitiveType.m152468e());
            }
            f176513H0 = hashSetM157700f;
            HashSet hashSetM157700f2 = CollectionsKt.m157700f(PrimitiveType.values().length);
            for (PrimitiveType primitiveType2 : PrimitiveType.values()) {
                hashSetM157700f2.add(primitiveType2.m152466c());
            }
            f176515I0 = hashSetM157700f2;
            HashMap mapM157699e = CollectionsKt.m157699e(PrimitiveType.values().length);
            for (PrimitiveType primitiveType3 : PrimitiveType.values()) {
                FqNames fqNames2 = f176535a;
                String strM155666b = primitiveType3.m152468e().m155666b();
                Intrinsics.m151743i(strM155666b, "primitiveType.typeName.asString()");
                mapM157699e.put(fqNames2.m152486d(strM155666b), primitiveType3);
            }
            f176517J0 = mapM157699e;
            HashMap mapM157699e2 = CollectionsKt.m157699e(PrimitiveType.values().length);
            for (PrimitiveType primitiveType4 : PrimitiveType.values()) {
                FqNames fqNames3 = f176535a;
                String strM155666b2 = primitiveType4.m152466c().m155666b();
                Intrinsics.m151743i(strM155666b2, "primitiveType.arrayTypeName.asString()");
                mapM157699e2.put(fqNames3.m152486d(strM155666b2), primitiveType4);
            }
            f176519K0 = mapM157699e2;
        }

        private FqNames() {
        }

        /* JADX INFO: renamed from: a */
        private final FqName m152483a(String str) {
            FqName fqNameM155632c = StandardNames.f176494w.m155632c(Name.m155663g(str));
            Intrinsics.m151743i(fqNameM155632c, "ANNOTATION_PACKAGE_FQ_NA…e.identifier(simpleName))");
            return fqNameM155632c;
        }

        /* JADX INFO: renamed from: b */
        private final FqName m152484b(String str) {
            FqName fqNameM155632c = StandardNames.f176495x.m155632c(Name.m155663g(str));
            Intrinsics.m151743i(fqNameM155632c, "COLLECTIONS_PACKAGE_FQ_N…e.identifier(simpleName))");
            return fqNameM155632c;
        }

        /* JADX INFO: renamed from: c */
        private final FqName m152485c(String str) {
            FqName fqNameM155632c = StandardNames.f176493v.m155632c(Name.m155663g(str));
            Intrinsics.m151743i(fqNameM155632c, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(simpleName))");
            return fqNameM155632c;
        }

        /* JADX INFO: renamed from: d */
        private final FqNameUnsafe m152486d(String str) {
            FqNameUnsafe fqNameUnsafeM155639j = m152485c(str).m155639j();
            Intrinsics.m151743i(fqNameUnsafeM155639j, "fqName(simpleName).toUnsafe()");
            return fqNameUnsafeM155639j;
        }

        /* JADX INFO: renamed from: e */
        private final FqName m152487e(String str) {
            FqName fqNameM155632c = StandardNames.f176469A.m155632c(Name.m155663g(str));
            Intrinsics.m151743i(fqNameM155632c, "KOTLIN_INTERNAL_FQ_NAME.…e.identifier(simpleName))");
            return fqNameM155632c;
        }

        /* JADX INFO: renamed from: f */
        private final FqNameUnsafe m152488f(String str) {
            FqNameUnsafe fqNameUnsafeM155639j = StandardNames.f176496y.m155632c(Name.m155663g(str)).m155639j();
            Intrinsics.m151743i(fqNameUnsafeM155639j, "RANGES_PACKAGE_FQ_NAME.c…r(simpleName)).toUnsafe()");
            return fqNameUnsafeM155639j;
        }

        /* JADX INFO: renamed from: g */
        public static final FqNameUnsafe m152489g(String simpleName) {
            Intrinsics.m151744j(simpleName, "simpleName");
            FqNameUnsafe fqNameUnsafeM155639j = StandardNames.f176490s.m155632c(Name.m155663g(simpleName)).m155639j();
            Intrinsics.m151743i(fqNameUnsafeM155639j, "KOTLIN_REFLECT_FQ_NAME.c…r(simpleName)).toUnsafe()");
            return fqNameUnsafeM155639j;
        }
    }

    static {
        Name nameM155663g = Name.m155663g("field");
        Intrinsics.m151743i(nameM155663g, "identifier(\"field\")");
        f176473b = nameM155663g;
        Name nameM155663g2 = Name.m155663g("value");
        Intrinsics.m151743i(nameM155663g2, "identifier(\"value\")");
        f176474c = nameM155663g2;
        Name nameM155663g3 = Name.m155663g("values");
        Intrinsics.m151743i(nameM155663g3, "identifier(\"values\")");
        f176475d = nameM155663g3;
        Name nameM155663g4 = Name.m155663g("entries");
        Intrinsics.m151743i(nameM155663g4, "identifier(\"entries\")");
        f176476e = nameM155663g4;
        Name nameM155663g5 = Name.m155663g("valueOf");
        Intrinsics.m151743i(nameM155663g5, "identifier(\"valueOf\")");
        f176477f = nameM155663g5;
        Name nameM155663g6 = Name.m155663g("copy");
        Intrinsics.m151743i(nameM155663g6, "identifier(\"copy\")");
        f176478g = nameM155663g6;
        f176479h = "component";
        Name nameM155663g7 = Name.m155663g("hashCode");
        Intrinsics.m151743i(nameM155663g7, "identifier(\"hashCode\")");
        f176480i = nameM155663g7;
        Name nameM155663g8 = Name.m155663g("code");
        Intrinsics.m151743i(nameM155663g8, "identifier(\"code\")");
        f176481j = nameM155663g8;
        Name nameM155663g9 = Name.m155663g("nextChar");
        Intrinsics.m151743i(nameM155663g9, "identifier(\"nextChar\")");
        f176482k = nameM155663g9;
        Name nameM155663g10 = Name.m155663g("count");
        Intrinsics.m151743i(nameM155663g10, "identifier(\"count\")");
        f176483l = nameM155663g10;
        f176484m = new FqName("<dynamic>");
        FqName fqName = new FqName("kotlin.coroutines");
        f176485n = fqName;
        f176486o = new FqName("kotlin.coroutines.jvm.internal");
        f176487p = new FqName("kotlin.coroutines.intrinsics");
        FqName fqNameM155632c = fqName.m155632c(Name.m155663g("Continuation"));
        Intrinsics.m151743i(fqNameM155632c, "COROUTINES_PACKAGE_FQ_NA…entifier(\"Continuation\"))");
        f176488q = fqNameM155632c;
        f176489r = new FqName("kotlin.Result");
        FqName fqName2 = new FqName("kotlin.reflect");
        f176490s = fqName2;
        f176491t = kotlin.collections.CollectionsKt.m151045q("KProperty", "KMutableProperty", "KFunction", "KSuspendFunction");
        Name nameM155663g11 = Name.m155663g("kotlin");
        Intrinsics.m151743i(nameM155663g11, "identifier(\"kotlin\")");
        f176492u = nameM155663g11;
        FqName fqNameM155630k = FqName.m155630k(nameM155663g11);
        Intrinsics.m151743i(fqNameM155630k, "topLevel(BUILT_INS_PACKAGE_NAME)");
        f176493v = fqNameM155630k;
        FqName fqNameM155632c2 = fqNameM155630k.m155632c(Name.m155663g("annotation"));
        Intrinsics.m151743i(fqNameM155632c2, "BUILT_INS_PACKAGE_FQ_NAM…identifier(\"annotation\"))");
        f176494w = fqNameM155632c2;
        FqName fqNameM155632c3 = fqNameM155630k.m155632c(Name.m155663g("collections"));
        Intrinsics.m151743i(fqNameM155632c3, "BUILT_INS_PACKAGE_FQ_NAM…dentifier(\"collections\"))");
        f176495x = fqNameM155632c3;
        FqName fqNameM155632c4 = fqNameM155630k.m155632c(Name.m155663g("ranges"));
        Intrinsics.m151743i(fqNameM155632c4, "BUILT_INS_PACKAGE_FQ_NAM…ame.identifier(\"ranges\"))");
        f176496y = fqNameM155632c4;
        FqName fqNameM155632c5 = fqNameM155630k.m155632c(Name.m155663g("text"));
        Intrinsics.m151743i(fqNameM155632c5, "BUILT_INS_PACKAGE_FQ_NAM…(Name.identifier(\"text\"))");
        f176497z = fqNameM155632c5;
        FqName fqNameM155632c6 = fqNameM155630k.m155632c(Name.m155663g("internal"));
        Intrinsics.m151743i(fqNameM155632c6, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(\"internal\"))");
        f176469A = fqNameM155632c6;
        f176470B = new FqName("error.NonExistentClass");
        f176471C = SetsKt.m151246i(fqNameM155630k, fqNameM155632c3, fqNameM155632c4, fqNameM155632c2, fqName2, fqNameM155632c6, fqName);
    }

    private StandardNames() {
    }

    /* JADX INFO: renamed from: a */
    public static final ClassId m152478a(int i3) {
        return new ClassId(f176493v, Name.m155663g(m152479b(i3)));
    }

    /* JADX INFO: renamed from: b */
    public static final String m152479b(int i3) {
        return "Function" + i3;
    }

    /* JADX INFO: renamed from: c */
    public static final FqName m152480c(PrimitiveType primitiveType) {
        Intrinsics.m151744j(primitiveType, "primitiveType");
        FqName fqNameM155632c = f176493v.m155632c(primitiveType.m152468e());
        Intrinsics.m151743i(fqNameM155632c, "BUILT_INS_PACKAGE_FQ_NAM…d(primitiveType.typeName)");
        return fqNameM155632c;
    }

    /* JADX INFO: renamed from: d */
    public static final String m152481d(int i3) {
        return FunctionClassKind.f176626i.m152545b() + i3;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m152482e(FqNameUnsafe arrayFqName) {
        Intrinsics.m151744j(arrayFqName, "arrayFqName");
        return FqNames.f176519K0.get(arrayFqName) != null;
    }
}
