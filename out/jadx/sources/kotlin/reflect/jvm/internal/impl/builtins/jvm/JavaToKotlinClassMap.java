package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class JavaToKotlinClassMap {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMap f176642a;

    /* JADX INFO: renamed from: b */
    private static final String f176643b;

    /* JADX INFO: renamed from: c */
    private static final String f176644c;

    /* JADX INFO: renamed from: d */
    private static final String f176645d;

    /* JADX INFO: renamed from: e */
    private static final String f176646e;

    /* JADX INFO: renamed from: f */
    private static final ClassId f176647f;

    /* JADX INFO: renamed from: g */
    private static final FqName f176648g;

    /* JADX INFO: renamed from: h */
    private static final ClassId f176649h;

    /* JADX INFO: renamed from: i */
    private static final ClassId f176650i;

    /* JADX INFO: renamed from: j */
    private static final ClassId f176651j;

    /* JADX INFO: renamed from: k */
    private static final HashMap f176652k;

    /* JADX INFO: renamed from: l */
    private static final HashMap f176653l;

    /* JADX INFO: renamed from: m */
    private static final HashMap f176654m;

    /* JADX INFO: renamed from: n */
    private static final HashMap f176655n;

    /* JADX INFO: renamed from: o */
    private static final HashMap f176656o;

    /* JADX INFO: renamed from: p */
    private static final HashMap f176657p;

    /* JADX INFO: renamed from: q */
    private static final List f176658q;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class PlatformMutabilityMapping {

        /* JADX INFO: renamed from: a */
        private final ClassId f176659a;

        /* JADX INFO: renamed from: b */
        private final ClassId f176660b;

        /* JADX INFO: renamed from: c */
        private final ClassId f176661c;

        public PlatformMutabilityMapping(ClassId javaClass, ClassId kotlinReadOnly, ClassId kotlinMutable) {
            Intrinsics.m151744j(javaClass, "javaClass");
            Intrinsics.m151744j(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.m151744j(kotlinMutable, "kotlinMutable");
            this.f176659a = javaClass;
            this.f176660b = kotlinReadOnly;
            this.f176661c = kotlinMutable;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m152583a() {
            return this.f176659a;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m152584b() {
            return this.f176660b;
        }

        /* JADX INFO: renamed from: c */
        public final ClassId m152585c() {
            return this.f176661c;
        }

        /* JADX INFO: renamed from: d */
        public final ClassId m152586d() {
            return this.f176659a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlatformMutabilityMapping)) {
                return false;
            }
            PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping) obj;
            return Intrinsics.m151739e(this.f176659a, platformMutabilityMapping.f176659a) && Intrinsics.m151739e(this.f176660b, platformMutabilityMapping.f176660b) && Intrinsics.m151739e(this.f176661c, platformMutabilityMapping.f176661c);
        }

        public int hashCode() {
            return (((this.f176659a.hashCode() * 31) + this.f176660b.hashCode()) * 31) + this.f176661c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f176659a + ", kotlinReadOnly=" + this.f176660b + ", kotlinMutable=" + this.f176661c + ')';
        }
    }

    static {
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        f176642a = javaToKotlinClassMap;
        StringBuilder sb = new StringBuilder();
        FunctionClassKind functionClassKind = FunctionClassKind.f176625h;
        sb.append(functionClassKind.m152546c().toString());
        sb.append('.');
        sb.append(functionClassKind.m152545b());
        f176643b = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        FunctionClassKind functionClassKind2 = FunctionClassKind.f176627j;
        sb2.append(functionClassKind2.m152546c().toString());
        sb2.append('.');
        sb2.append(functionClassKind2.m152545b());
        f176644c = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        FunctionClassKind functionClassKind3 = FunctionClassKind.f176626i;
        sb3.append(functionClassKind3.m152546c().toString());
        sb3.append('.');
        sb3.append(functionClassKind3.m152545b());
        f176645d = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        FunctionClassKind functionClassKind4 = FunctionClassKind.f176628k;
        sb4.append(functionClassKind4.m152546c().toString());
        sb4.append('.');
        sb4.append(functionClassKind4.m152545b());
        f176646e = sb4.toString();
        ClassId classIdM155619m = ClassId.m155619m(new FqName("kotlin.jvm.functions.FunctionN"));
        Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
        f176647f = classIdM155619m;
        FqName fqNameM155620b = classIdM155619m.m155620b();
        Intrinsics.m151743i(fqNameM155620b, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        f176648g = fqNameM155620b;
        StandardClassIds standardClassIds = StandardClassIds.f178817a;
        f176649h = standardClassIds.m155684k();
        f176650i = standardClassIds.m155683j();
        f176651j = javaToKotlinClassMap.m152573g(Class.class);
        f176652k = new HashMap();
        f176653l = new HashMap();
        f176654m = new HashMap();
        f176655n = new HashMap();
        f176656o = new HashMap();
        f176657p = new HashMap();
        ClassId classIdM155619m2 = ClassId.m155619m(StandardNames.FqNames.f176529U);
        Intrinsics.m151743i(classIdM155619m2, "topLevel(FqNames.iterable)");
        FqName fqName = StandardNames.FqNames.f176540c0;
        FqName fqNameM155624h = classIdM155619m2.m155624h();
        FqName fqNameM155624h2 = classIdM155619m2.m155624h();
        Intrinsics.m151743i(fqNameM155624h2, "kotlinReadOnly.packageFqName");
        FqName fqNameM155660g = FqNamesUtilKt.m155660g(fqName, fqNameM155624h2);
        PlatformMutabilityMapping platformMutabilityMapping = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Iterable.class), classIdM155619m2, new ClassId(fqNameM155624h, fqNameM155660g, false));
        ClassId classIdM155619m3 = ClassId.m155619m(StandardNames.FqNames.f176528T);
        Intrinsics.m151743i(classIdM155619m3, "topLevel(FqNames.iterator)");
        FqName fqName2 = StandardNames.FqNames.f176538b0;
        FqName fqNameM155624h3 = classIdM155619m3.m155624h();
        FqName fqNameM155624h4 = classIdM155619m3.m155624h();
        Intrinsics.m151743i(fqNameM155624h4, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping2 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Iterator.class), classIdM155619m3, new ClassId(fqNameM155624h3, FqNamesUtilKt.m155660g(fqName2, fqNameM155624h4), false));
        ClassId classIdM155619m4 = ClassId.m155619m(StandardNames.FqNames.f176530V);
        Intrinsics.m151743i(classIdM155619m4, "topLevel(FqNames.collection)");
        FqName fqName3 = StandardNames.FqNames.f176542d0;
        FqName fqNameM155624h5 = classIdM155619m4.m155624h();
        FqName fqNameM155624h6 = classIdM155619m4.m155624h();
        Intrinsics.m151743i(fqNameM155624h6, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping3 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Collection.class), classIdM155619m4, new ClassId(fqNameM155624h5, FqNamesUtilKt.m155660g(fqName3, fqNameM155624h6), false));
        ClassId classIdM155619m5 = ClassId.m155619m(StandardNames.FqNames.f176531W);
        Intrinsics.m151743i(classIdM155619m5, "topLevel(FqNames.list)");
        FqName fqName4 = StandardNames.FqNames.f176544e0;
        FqName fqNameM155624h7 = classIdM155619m5.m155624h();
        FqName fqNameM155624h8 = classIdM155619m5.m155624h();
        Intrinsics.m151743i(fqNameM155624h8, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping4 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(List.class), classIdM155619m5, new ClassId(fqNameM155624h7, FqNamesUtilKt.m155660g(fqName4, fqNameM155624h8), false));
        ClassId classIdM155619m6 = ClassId.m155619m(StandardNames.FqNames.f176533Y);
        Intrinsics.m151743i(classIdM155619m6, "topLevel(FqNames.set)");
        FqName fqName5 = StandardNames.FqNames.f176548g0;
        FqName fqNameM155624h9 = classIdM155619m6.m155624h();
        FqName fqNameM155624h10 = classIdM155619m6.m155624h();
        Intrinsics.m151743i(fqNameM155624h10, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping5 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Set.class), classIdM155619m6, new ClassId(fqNameM155624h9, FqNamesUtilKt.m155660g(fqName5, fqNameM155624h10), false));
        ClassId classIdM155619m7 = ClassId.m155619m(StandardNames.FqNames.f176532X);
        Intrinsics.m151743i(classIdM155619m7, "topLevel(FqNames.listIterator)");
        FqName fqName6 = StandardNames.FqNames.f176546f0;
        FqName fqNameM155624h11 = classIdM155619m7.m155624h();
        FqName fqNameM155624h12 = classIdM155619m7.m155624h();
        Intrinsics.m151743i(fqNameM155624h12, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping6 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(ListIterator.class), classIdM155619m7, new ClassId(fqNameM155624h11, FqNamesUtilKt.m155660g(fqName6, fqNameM155624h12), false));
        FqName fqName7 = StandardNames.FqNames.f176534Z;
        ClassId classIdM155619m8 = ClassId.m155619m(fqName7);
        Intrinsics.m151743i(classIdM155619m8, "topLevel(FqNames.map)");
        FqName fqName8 = StandardNames.FqNames.f176550h0;
        FqName fqNameM155624h13 = classIdM155619m8.m155624h();
        FqName fqNameM155624h14 = classIdM155619m8.m155624h();
        Intrinsics.m151743i(fqNameM155624h14, "kotlinReadOnly.packageFqName");
        PlatformMutabilityMapping platformMutabilityMapping7 = new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Map.class), classIdM155619m8, new ClassId(fqNameM155624h13, FqNamesUtilKt.m155660g(fqName8, fqNameM155624h14), false));
        ClassId classIdM155622d = ClassId.m155619m(fqName7).m155622d(StandardNames.FqNames.f176536a0.m155636g());
        Intrinsics.m151743i(classIdM155622d, "topLevel(FqNames.map).cr…mes.mapEntry.shortName())");
        FqName fqName9 = StandardNames.FqNames.f176552i0;
        FqName fqNameM155624h15 = classIdM155622d.m155624h();
        FqName fqNameM155624h16 = classIdM155622d.m155624h();
        Intrinsics.m151743i(fqNameM155624h16, "kotlinReadOnly.packageFqName");
        List listQ = CollectionsKt.m151045q(platformMutabilityMapping, platformMutabilityMapping2, platformMutabilityMapping3, platformMutabilityMapping4, platformMutabilityMapping5, platformMutabilityMapping6, platformMutabilityMapping7, new PlatformMutabilityMapping(javaToKotlinClassMap.m152573g(Map.Entry.class), classIdM155622d, new ClassId(fqNameM155624h15, FqNamesUtilKt.m155660g(fqName9, fqNameM155624h16), false)));
        f176658q = listQ;
        javaToKotlinClassMap.m152572f(Object.class, StandardNames.FqNames.f176537b);
        javaToKotlinClassMap.m152572f(String.class, StandardNames.FqNames.f176549h);
        javaToKotlinClassMap.m152572f(CharSequence.class, StandardNames.FqNames.f176547g);
        javaToKotlinClassMap.m152571e(Throwable.class, StandardNames.FqNames.f176575u);
        javaToKotlinClassMap.m152572f(Cloneable.class, StandardNames.FqNames.f176541d);
        javaToKotlinClassMap.m152572f(Number.class, StandardNames.FqNames.f176569r);
        javaToKotlinClassMap.m152571e(Comparable.class, StandardNames.FqNames.f176577v);
        javaToKotlinClassMap.m152572f(Enum.class, StandardNames.FqNames.f176571s);
        javaToKotlinClassMap.m152571e(Annotation.class, StandardNames.FqNames.f176510G);
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            f176642a.m152570d((PlatformMutabilityMapping) it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = f176642a;
            ClassId classIdM155619m9 = ClassId.m155619m(jvmPrimitiveType.m156668i());
            Intrinsics.m151743i(classIdM155619m9, "topLevel(jvmType.wrapperFqName)");
            PrimitiveType primitiveTypeM156667g = jvmPrimitiveType.m156667g();
            Intrinsics.m151743i(primitiveTypeM156667g, "jvmType.primitiveType");
            ClassId classIdM155619m10 = ClassId.m155619m(StandardNames.m152480c(primitiveTypeM156667g));
            Intrinsics.m151743i(classIdM155619m10, "topLevel(StandardNames.g…e(jvmType.primitiveType))");
            javaToKotlinClassMap2.m152567a(classIdM155619m9, classIdM155619m10);
        }
        for (ClassId classId : CompanionObjectMapping.f176419a.m152351a()) {
            JavaToKotlinClassMap javaToKotlinClassMap3 = f176642a;
            ClassId classIdM155619m11 = ClassId.m155619m(new FqName("kotlin.jvm.internal." + classId.m155626j().m155666b() + "CompanionObject"));
            Intrinsics.m151743i(classIdM155619m11, "topLevel(FqName(\"kotlin.…g() + \"CompanionObject\"))");
            ClassId classIdM155622d2 = classId.m155622d(SpecialNames.f178773d);
            Intrinsics.m151743i(classIdM155622d2, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            javaToKotlinClassMap3.m152567a(classIdM155619m11, classIdM155622d2);
        }
        for (int i3 = 0; i3 < 23; i3++) {
            JavaToKotlinClassMap javaToKotlinClassMap4 = f176642a;
            ClassId classIdM155619m12 = ClassId.m155619m(new FqName("kotlin.jvm.functions.Function" + i3));
            Intrinsics.m151743i(classIdM155619m12, "topLevel(FqName(\"kotlin.…m.functions.Function$i\"))");
            javaToKotlinClassMap4.m152567a(classIdM155619m12, StandardNames.m152478a(i3));
            javaToKotlinClassMap4.m152569c(new FqName(f176644c + i3), f176649h);
        }
        for (int i4 = 0; i4 < 22; i4++) {
            FunctionClassKind functionClassKind5 = FunctionClassKind.f176628k;
            f176642a.m152569c(new FqName((functionClassKind5.m152546c().toString() + '.' + functionClassKind5.m152545b()) + i4), f176649h);
        }
        JavaToKotlinClassMap javaToKotlinClassMap5 = f176642a;
        FqName fqNameM155652l = StandardNames.FqNames.f176539c.m155652l();
        Intrinsics.m151743i(fqNameM155652l, "nothing.toSafe()");
        javaToKotlinClassMap5.m152569c(fqNameM155652l, javaToKotlinClassMap5.m152573g(Void.class));
    }

    private JavaToKotlinClassMap() {
    }

    /* JADX INFO: renamed from: a */
    private final void m152567a(ClassId classId, ClassId classId2) {
        m152568b(classId, classId2);
        FqName fqNameM155620b = classId2.m155620b();
        Intrinsics.m151743i(fqNameM155620b, "kotlinClassId.asSingleFqName()");
        m152569c(fqNameM155620b, classId);
    }

    /* JADX INFO: renamed from: b */
    private final void m152568b(ClassId classId, ClassId classId2) {
        HashMap map = f176652k;
        FqNameUnsafe fqNameUnsafeM155639j = classId.m155620b().m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "javaClassId.asSingleFqName().toUnsafe()");
        map.put(fqNameUnsafeM155639j, classId2);
    }

    /* JADX INFO: renamed from: c */
    private final void m152569c(FqName fqName, ClassId classId) {
        HashMap map = f176653l;
        FqNameUnsafe fqNameUnsafeM155639j = fqName.m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "kotlinFqNameUnsafe.toUnsafe()");
        map.put(fqNameUnsafeM155639j, classId);
    }

    /* JADX INFO: renamed from: d */
    private final void m152570d(PlatformMutabilityMapping platformMutabilityMapping) {
        ClassId classIdM152583a = platformMutabilityMapping.m152583a();
        ClassId classIdM152584b = platformMutabilityMapping.m152584b();
        ClassId classIdM152585c = platformMutabilityMapping.m152585c();
        m152567a(classIdM152583a, classIdM152584b);
        FqName fqNameM155620b = classIdM152585c.m155620b();
        Intrinsics.m151743i(fqNameM155620b, "mutableClassId.asSingleFqName()");
        m152569c(fqNameM155620b, classIdM152583a);
        f176656o.put(classIdM152585c, classIdM152584b);
        f176657p.put(classIdM152584b, classIdM152585c);
        FqName fqNameM155620b2 = classIdM152584b.m155620b();
        Intrinsics.m151743i(fqNameM155620b2, "readOnlyClassId.asSingleFqName()");
        FqName fqNameM155620b3 = classIdM152585c.m155620b();
        Intrinsics.m151743i(fqNameM155620b3, "mutableClassId.asSingleFqName()");
        HashMap map = f176654m;
        FqNameUnsafe fqNameUnsafeM155639j = classIdM152585c.m155620b().m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j, "mutableClassId.asSingleFqName().toUnsafe()");
        map.put(fqNameUnsafeM155639j, fqNameM155620b2);
        HashMap map2 = f176655n;
        FqNameUnsafe fqNameUnsafeM155639j2 = fqNameM155620b2.m155639j();
        Intrinsics.m151743i(fqNameUnsafeM155639j2, "readOnlyFqName.toUnsafe()");
        map2.put(fqNameUnsafeM155639j2, fqNameM155620b3);
    }

    /* JADX INFO: renamed from: e */
    private final void m152571e(Class cls, FqName fqName) {
        ClassId classIdM152573g = m152573g(cls);
        ClassId classIdM155619m = ClassId.m155619m(fqName);
        Intrinsics.m151743i(classIdM155619m, "topLevel(kotlinFqName)");
        m152567a(classIdM152573g, classIdM155619m);
    }

    /* JADX INFO: renamed from: f */
    private final void m152572f(Class cls, FqNameUnsafe fqNameUnsafe) {
        FqName fqNameM155652l = fqNameUnsafe.m155652l();
        Intrinsics.m151743i(fqNameM155652l, "kotlinFqName.toSafe()");
        m152571e(cls, fqNameM155652l);
    }

    /* JADX INFO: renamed from: g */
    private final ClassId m152573g(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ClassId classIdM155619m = ClassId.m155619m(new FqName(cls.getCanonicalName()));
            Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(clazz.canonicalName))");
            return classIdM155619m;
        }
        ClassId classIdM155622d = m152573g(declaringClass).m155622d(Name.m155663g(cls.getSimpleName()));
        Intrinsics.m151743i(classIdM155622d, "classId(outer).createNes…tifier(clazz.simpleName))");
        return classIdM155622d;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m152574j(FqNameUnsafe fqNameUnsafe, String str) {
        Integer numN;
        String strM155643b = fqNameUnsafe.m155643b();
        Intrinsics.m151743i(strM155643b, "kotlinFqName.asString()");
        String strY0 = StringsKt.m158012Y0(strM155643b, str, "");
        return strY0.length() > 0 && !StringsKt.m158002T0(strY0, '0', false, 2, null) && (numN = StringsKt.m157950n(strY0)) != null && numN.intValue() >= 23;
    }

    /* JADX INFO: renamed from: h */
    public final FqName m152575h() {
        return f176648g;
    }

    /* JADX INFO: renamed from: i */
    public final List m152576i() {
        return f176658q;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m152577k(FqNameUnsafe fqNameUnsafe) {
        return f176654m.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m152578l(FqNameUnsafe fqNameUnsafe) {
        return f176655n.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: m */
    public final ClassId m152579m(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return (ClassId) f176652k.get(fqName.m155639j());
    }

    /* JADX INFO: renamed from: n */
    public final ClassId m152580n(FqNameUnsafe kotlinFqName) {
        Intrinsics.m151744j(kotlinFqName, "kotlinFqName");
        if (!m152574j(kotlinFqName, f176643b) && !m152574j(kotlinFqName, f176645d)) {
            if (!m152574j(kotlinFqName, f176644c) && !m152574j(kotlinFqName, f176646e)) {
                return (ClassId) f176653l.get(kotlinFqName);
            }
            return f176649h;
        }
        return f176647f;
    }

    /* JADX INFO: renamed from: o */
    public final FqName m152581o(FqNameUnsafe fqNameUnsafe) {
        return (FqName) f176654m.get(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: p */
    public final FqName m152582p(FqNameUnsafe fqNameUnsafe) {
        return (FqName) f176655n.get(fqNameUnsafe);
    }
}
