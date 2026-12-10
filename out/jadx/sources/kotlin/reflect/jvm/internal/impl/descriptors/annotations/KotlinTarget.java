package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'y' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class KotlinTarget {

    /* JADX INFO: renamed from: A */
    public static final KotlinTarget f176860A;

    /* JADX INFO: renamed from: B */
    public static final KotlinTarget f176861B;

    /* JADX INFO: renamed from: C */
    public static final KotlinTarget f176862C;

    /* JADX INFO: renamed from: D */
    public static final KotlinTarget f176863D;

    /* JADX INFO: renamed from: E */
    public static final KotlinTarget f176864E;

    /* JADX INFO: renamed from: F */
    public static final KotlinTarget f176865F;

    /* JADX INFO: renamed from: g */
    private static final Set f176894g;

    /* JADX INFO: renamed from: h */
    private static final Set f176896h;

    /* JADX INFO: renamed from: i */
    private static final List f176898i;

    /* JADX INFO: renamed from: j */
    private static final List f176900j;

    /* JADX INFO: renamed from: k */
    private static final List f176902k;

    /* JADX INFO: renamed from: l */
    private static final List f176904l;

    /* JADX INFO: renamed from: m */
    private static final List f176906m;

    /* JADX INFO: renamed from: n */
    private static final List f176908n;

    /* JADX INFO: renamed from: o */
    private static final List f176909o;

    /* JADX INFO: renamed from: p */
    private static final List f176910p;

    /* JADX INFO: renamed from: q */
    private static final List f176911q;

    /* JADX INFO: renamed from: r */
    private static final List f176912r;

    /* JADX INFO: renamed from: s */
    private static final List f176913s;

    /* JADX INFO: renamed from: t */
    private static final List f176914t;

    /* JADX INFO: renamed from: u */
    private static final Map f176915u;

    /* JADX INFO: renamed from: y */
    public static final KotlinTarget f176919y;

    /* JADX INFO: renamed from: z */
    public static final KotlinTarget f176920z;

    /* JADX INFO: renamed from: b */
    private final String f176921b;

    /* JADX INFO: renamed from: c */
    private final boolean f176922c;

    /* JADX INFO: renamed from: v */
    public static final KotlinTarget f176916v = new KotlinTarget("CLASS", 0, "class", false, 2, null);

    /* JADX INFO: renamed from: w */
    public static final KotlinTarget f176917w = new KotlinTarget("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);

    /* JADX INFO: renamed from: x */
    public static final KotlinTarget f176918x = new KotlinTarget("TYPE_PARAMETER", 2, "type parameter", false);

    /* JADX INFO: renamed from: G */
    public static final KotlinTarget f176866G = new KotlinTarget("TYPE", 11, "type usage", false);

    /* JADX INFO: renamed from: H */
    public static final KotlinTarget f176867H = new KotlinTarget("EXPRESSION", 12, "expression", false);

    /* JADX INFO: renamed from: I */
    public static final KotlinTarget f176868I = new KotlinTarget("FILE", 13, C14170v8.h.f104164b, false);

    /* JADX INFO: renamed from: J */
    public static final KotlinTarget f176869J = new KotlinTarget("TYPEALIAS", 14, "typealias", false);

    /* JADX INFO: renamed from: K */
    public static final KotlinTarget f176870K = new KotlinTarget("TYPE_PROJECTION", 15, "type projection", false);

    /* JADX INFO: renamed from: L */
    public static final KotlinTarget f176871L = new KotlinTarget("STAR_PROJECTION", 16, "star projection", false);

    /* JADX INFO: renamed from: M */
    public static final KotlinTarget f176872M = new KotlinTarget("PROPERTY_PARAMETER", 17, "property constructor parameter", false);

    /* JADX INFO: renamed from: N */
    public static final KotlinTarget f176873N = new KotlinTarget("CLASS_ONLY", 18, "class", false);

    /* JADX INFO: renamed from: O */
    public static final KotlinTarget f176874O = new KotlinTarget("OBJECT", 19, "object", false);

    /* JADX INFO: renamed from: P */
    public static final KotlinTarget f176875P = new KotlinTarget("STANDALONE_OBJECT", 20, "standalone object", false);

    /* JADX INFO: renamed from: Q */
    public static final KotlinTarget f176876Q = new KotlinTarget("COMPANION_OBJECT", 21, "companion object", false);

    /* JADX INFO: renamed from: R */
    public static final KotlinTarget f176877R = new KotlinTarget("INTERFACE", 22, "interface", false);

    /* JADX INFO: renamed from: S */
    public static final KotlinTarget f176878S = new KotlinTarget("ENUM_CLASS", 23, "enum class", false);

    /* JADX INFO: renamed from: T */
    public static final KotlinTarget f176879T = new KotlinTarget("ENUM_ENTRY", 24, "enum entry", false);

    /* JADX INFO: renamed from: U */
    public static final KotlinTarget f176880U = new KotlinTarget("LOCAL_CLASS", 25, "local class", false);

    /* JADX INFO: renamed from: V */
    public static final KotlinTarget f176881V = new KotlinTarget("LOCAL_FUNCTION", 26, "local function", false);

    /* JADX INFO: renamed from: W */
    public static final KotlinTarget f176882W = new KotlinTarget("MEMBER_FUNCTION", 27, "member function", false);

    /* JADX INFO: renamed from: X */
    public static final KotlinTarget f176883X = new KotlinTarget("TOP_LEVEL_FUNCTION", 28, "top level function", false);

    /* JADX INFO: renamed from: Y */
    public static final KotlinTarget f176884Y = new KotlinTarget("MEMBER_PROPERTY", 29, "member property", false);

    /* JADX INFO: renamed from: Z */
    public static final KotlinTarget f176885Z = new KotlinTarget("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, "member property with backing field", false);

    /* JADX INFO: renamed from: a0 */
    public static final KotlinTarget f176886a0 = new KotlinTarget("MEMBER_PROPERTY_WITH_DELEGATE", 31, "member property with delegate", false);

    /* JADX INFO: renamed from: b0 */
    public static final KotlinTarget f176887b0 = new KotlinTarget("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 32, "member property without backing field or delegate", false);

    /* JADX INFO: renamed from: c0 */
    public static final KotlinTarget f176888c0 = new KotlinTarget("TOP_LEVEL_PROPERTY", 33, "top level property", false);

    /* JADX INFO: renamed from: d0 */
    public static final KotlinTarget f176890d0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, "top level property with backing field", false);

    /* JADX INFO: renamed from: e0 */
    public static final KotlinTarget f176891e0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, "top level property with delegate", false);

    /* JADX INFO: renamed from: f0 */
    public static final KotlinTarget f176893f0 = new KotlinTarget("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, "top level property without backing field or delegate", false);

    /* JADX INFO: renamed from: g0 */
    public static final KotlinTarget f176895g0 = new KotlinTarget("BACKING_FIELD", 37, "backing field", false, 2, null);

    /* JADX INFO: renamed from: h0 */
    public static final KotlinTarget f176897h0 = new KotlinTarget("INITIALIZER", 38, "initializer", false);

    /* JADX INFO: renamed from: i0 */
    public static final KotlinTarget f176899i0 = new KotlinTarget("DESTRUCTURING_DECLARATION", 39, "destructuring declaration", false);

    /* JADX INFO: renamed from: j0 */
    public static final KotlinTarget f176901j0 = new KotlinTarget("LAMBDA_EXPRESSION", 40, "lambda expression", false);

    /* JADX INFO: renamed from: k0 */
    public static final KotlinTarget f176903k0 = new KotlinTarget("ANONYMOUS_FUNCTION", 41, "anonymous function", false);

    /* JADX INFO: renamed from: l0 */
    public static final KotlinTarget f176905l0 = new KotlinTarget("OBJECT_LITERAL", 42, "object literal", false);

    /* JADX INFO: renamed from: m0 */
    private static final /* synthetic */ KotlinTarget[] f176907m0 = m152873a();

    /* JADX INFO: renamed from: d */
    public static final Companion f176889d = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final HashMap f176892f = new HashMap();

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i3 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        f176919y = new KotlinTarget("PROPERTY", 3, "property", z2, i3, defaultConstructorMarker);
        int i4 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z3 = false;
        f176920z = new KotlinTarget("FIELD", 4, "field", z3, i4, defaultConstructorMarker2);
        f176860A = new KotlinTarget("LOCAL_VARIABLE", 5, "local variable", z2, i3, defaultConstructorMarker);
        f176861B = new KotlinTarget("VALUE_PARAMETER", 6, "value parameter", z3, i4, defaultConstructorMarker2);
        f176862C = new KotlinTarget("CONSTRUCTOR", 7, "constructor", z2, i3, defaultConstructorMarker);
        f176863D = new KotlinTarget("FUNCTION", 8, "function", z3, i4, defaultConstructorMarker2);
        f176864E = new KotlinTarget("PROPERTY_GETTER", 9, "getter", z2, i3, defaultConstructorMarker);
        f176865F = new KotlinTarget("PROPERTY_SETTER", 10, "setter", z3, i4, defaultConstructorMarker2);
        for (KotlinTarget kotlinTarget : values()) {
            f176892f.put(kotlinTarget.name(), kotlinTarget);
        }
        KotlinTarget[] kotlinTargetArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (KotlinTarget kotlinTarget2 : kotlinTargetArrValues) {
            if (kotlinTarget2.f176922c) {
                arrayList.add(kotlinTarget2);
            }
        }
        f176894g = CollectionsKt.m151147t1(arrayList);
        f176896h = ArraysKt.m150943K1(values());
        KotlinTarget kotlinTarget3 = f176916v;
        f176898i = CollectionsKt.m151045q(f176917w, kotlinTarget3);
        f176900j = CollectionsKt.m151045q(f176880U, kotlinTarget3);
        f176902k = CollectionsKt.m151045q(f176873N, kotlinTarget3);
        KotlinTarget kotlinTarget4 = f176874O;
        f176904l = CollectionsKt.m151045q(f176876Q, kotlinTarget4, kotlinTarget3);
        f176906m = CollectionsKt.m151045q(f176875P, kotlinTarget4, kotlinTarget3);
        f176908n = CollectionsKt.m151045q(f176877R, kotlinTarget3);
        f176909o = CollectionsKt.m151045q(f176878S, kotlinTarget3);
        KotlinTarget kotlinTarget5 = f176919y;
        KotlinTarget kotlinTarget6 = f176920z;
        f176910p = CollectionsKt.m151045q(f176879T, kotlinTarget5, kotlinTarget6);
        KotlinTarget kotlinTarget7 = f176865F;
        f176911q = CollectionsKt.m151033e(kotlinTarget7);
        KotlinTarget kotlinTarget8 = f176864E;
        f176912r = CollectionsKt.m151033e(kotlinTarget8);
        f176913s = CollectionsKt.m151033e(f176863D);
        KotlinTarget kotlinTarget9 = f176868I;
        f176914t = CollectionsKt.m151033e(kotlinTarget9);
        AnnotationUseSiteTarget annotationUseSiteTarget = AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER;
        KotlinTarget kotlinTarget10 = f176861B;
        f176915u = MapsKt.m151210o(TuplesKt.m150704a(annotationUseSiteTarget, kotlinTarget10), TuplesKt.m150704a(AnnotationUseSiteTarget.FIELD, kotlinTarget6), TuplesKt.m150704a(AnnotationUseSiteTarget.PROPERTY, kotlinTarget5), TuplesKt.m150704a(AnnotationUseSiteTarget.FILE, kotlinTarget9), TuplesKt.m150704a(AnnotationUseSiteTarget.PROPERTY_GETTER, kotlinTarget8), TuplesKt.m150704a(AnnotationUseSiteTarget.PROPERTY_SETTER, kotlinTarget7), TuplesKt.m150704a(AnnotationUseSiteTarget.RECEIVER, kotlinTarget10), TuplesKt.m150704a(AnnotationUseSiteTarget.SETTER_PARAMETER, kotlinTarget10), TuplesKt.m150704a(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, kotlinTarget6));
    }

    private KotlinTarget(String str, int i3, String str2, boolean z2) {
        super(str, i3);
        this.f176921b = str2;
        this.f176922c = z2;
    }

    /* synthetic */ KotlinTarget(String str, int i3, String str2, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, str2, (i4 & 2) != 0 ? true : z2);
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ KotlinTarget[] m152873a() {
        return new KotlinTarget[]{f176916v, f176917w, f176918x, f176919y, f176920z, f176860A, f176861B, f176862C, f176863D, f176864E, f176865F, f176866G, f176867H, f176868I, f176869J, f176870K, f176871L, f176872M, f176873N, f176874O, f176875P, f176876Q, f176877R, f176878S, f176879T, f176880U, f176881V, f176882W, f176883X, f176884Y, f176885Z, f176886a0, f176887b0, f176888c0, f176890d0, f176891e0, f176893f0, f176895g0, f176897h0, f176899i0, f176901j0, f176903k0, f176905l0};
    }

    public static KotlinTarget valueOf(String str) {
        return (KotlinTarget) Enum.valueOf(KotlinTarget.class, str);
    }

    public static KotlinTarget[] values() {
        return (KotlinTarget[]) f176907m0.clone();
    }
}
