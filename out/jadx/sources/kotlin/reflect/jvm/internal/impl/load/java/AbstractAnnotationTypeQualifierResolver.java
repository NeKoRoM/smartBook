package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {

    /* JADX INFO: renamed from: c */
    private static final Companion f177280c = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Map f177281d;

    /* JADX INFO: renamed from: a */
    private final JavaTypeEnhancementState f177282a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap f177283b;

    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType : AnnotationQualifierApplicabilityType.values()) {
            String strM153342b = annotationQualifierApplicabilityType.m153342b();
            if (linkedHashMap.get(strM153342b) == null) {
                linkedHashMap.put(strM153342b, annotationQualifierApplicabilityType);
            }
        }
        f177281d = linkedHashMap;
    }

    public AbstractAnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.m151744j(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f177282a = javaTypeEnhancementState;
        this.f177283b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    private final Set m153320a(Set set) {
        return set.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? SetsKt.m151249l(SetsKt.m151248k(ArraysKt.m150943K1(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    /* JADX INFO: renamed from: d */
    private final JavaDefaultQualifiers m153321d(Object obj) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153322g;
        JavaDefaultQualifiers javaDefaultQualifiersM153329r = m153329r(obj);
        if (javaDefaultQualifiersM153329r != null) {
            return javaDefaultQualifiersM153329r;
        }
        Pair pairM153330t = m153330t(obj);
        if (pairM153330t == null) {
            return null;
        }
        Object first = pairM153330t.getFirst();
        Set set = (Set) pairM153330t.getSecond();
        ReportLevel reportLevelM153328q = m153328q(obj);
        if (reportLevelM153328q == null) {
            reportLevelM153328q = m153327p(first);
        }
        if (reportLevelM153328q.m153473c() || (nullabilityQualifierWithMigrationStatusM153322g = m153322g(first, new Function1<TAnnotation, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver$extractDefaultQualifiers$nullabilityQualifier$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object extractNullability) {
                Intrinsics.m151744j(extractNullability, "$this$extractNullability");
                return Boolean.FALSE;
            }
        })) == null) {
            return null;
        }
        return new JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus.m153961b(nullabilityQualifierWithMigrationStatusM153322g, null, reportLevelM153328q.m153474d(), 1, null), set, false, 4, null);
    }

    /* JADX INFO: renamed from: g */
    private final NullabilityQualifierWithMigrationStatus m153322g(Object obj, Function1 function1) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153325n;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153325n2 = m153325n(obj, ((Boolean) function1.invoke(obj)).booleanValue());
        if (nullabilityQualifierWithMigrationStatusM153325n2 != null) {
            return nullabilityQualifierWithMigrationStatusM153325n2;
        }
        Object objM153339s = m153339s(obj);
        if (objM153339s == null) {
            return null;
        }
        ReportLevel reportLevelM153327p = m153327p(obj);
        if (reportLevelM153327p.m153473c() || (nullabilityQualifierWithMigrationStatusM153325n = m153325n(objM153339s, ((Boolean) function1.invoke(objM153339s)).booleanValue())) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.m153961b(nullabilityQualifierWithMigrationStatusM153325n, null, reportLevelM153327p.m153474d(), 1, null);
    }

    /* JADX INFO: renamed from: h */
    private final Object m153323h(Object obj, FqName fqName) {
        for (Object obj2 : mo153337k(obj)) {
            if (Intrinsics.m151739e(mo153335i(obj2), fqName)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private final boolean m153324l(Object obj, FqName fqName) {
        Iterable iterableMo153337k = mo153337k(obj);
        if ((iterableMo153337k instanceof Collection) && ((Collection) iterableMo153337k).isEmpty()) {
            return false;
        }
        Iterator it = iterableMo153337k.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m151739e(mo153335i(it.next()), fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r7.equals("ALWAYS") != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        if (r7.equals("NEVER") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        if (r7.equals("MAYBE") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b2, code lost:
    
        r7 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NullabilityQualifierWithMigrationStatus m153325n(Object obj, boolean z2) {
        NullabilityQualifier nullabilityQualifier;
        FqName fqNameMo153335i = mo153335i(obj);
        if (fqNameMo153335i == null) {
            return null;
        }
        ReportLevel reportLevel = (ReportLevel) this.f177282a.m153428c().invoke(fqNameMo153335i);
        if (reportLevel.m153473c()) {
            return null;
        }
        if (JvmAnnotationNamesKt.m153459o().contains(fqNameMo153335i)) {
            nullabilityQualifier = NullabilityQualifier.NULLABLE;
        } else if (JvmAnnotationNamesKt.m153458n().contains(fqNameMo153335i)) {
            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        } else {
            if (Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153454j()) ? true : Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153451g())) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            } else {
                if (Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153455k()) ? true : Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153452h())) {
                    nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                } else if (Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153450f())) {
                    String str = (String) CollectionsKt.m151150v0(mo153331b(obj, false));
                    if (str != null) {
                        switch (str.hashCode()) {
                            case 73135176:
                                break;
                            case 74175084:
                                break;
                            case 433141802:
                                if (str.equals("UNKNOWN")) {
                                    nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                                    break;
                                }
                                return null;
                            case 1933739535:
                                break;
                            default:
                                return null;
                        }
                    } else {
                        nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                    }
                } else if (Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153448d())) {
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                } else if (Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153447c()) || Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153445a())) {
                    nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                } else {
                    if (!Intrinsics.m151739e(fqNameMo153335i, JvmAnnotationNamesKt.m153446b())) {
                        return null;
                    }
                    nullabilityQualifier = NullabilityQualifier.NULLABLE;
                }
            }
        }
        return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, reportLevel.m153474d() || z2);
    }

    /* JADX INFO: renamed from: o */
    private final ReportLevel m153326o(Object obj) {
        FqName fqNameMo153335i = mo153335i(obj);
        return (fqNameMo153335i == null || !AnnotationQualifiersFqNamesKt.m153345c().containsKey(fqNameMo153335i)) ? m153327p(obj) : (ReportLevel) this.f177282a.m153428c().invoke(fqNameMo153335i);
    }

    /* JADX INFO: renamed from: p */
    private final ReportLevel m153327p(Object obj) {
        ReportLevel reportLevelM153328q = m153328q(obj);
        return reportLevelM153328q != null ? reportLevelM153328q : this.f177282a.m153429d().m153434a();
    }

    /* JADX INFO: renamed from: q */
    private final ReportLevel m153328q(Object obj) {
        Iterable iterableMo153331b;
        String str;
        ReportLevel reportLevel = (ReportLevel) this.f177282a.m153429d().m153436c().get(mo153335i(obj));
        if (reportLevel != null) {
            return reportLevel;
        }
        Object objM153323h = m153323h(obj, AnnotationQualifiersFqNamesKt.m153346d());
        if (objM153323h == null || (iterableMo153331b = mo153331b(objM153323h, false)) == null || (str = (String) CollectionsKt.m151150v0(iterableMo153331b)) == null) {
            return null;
        }
        ReportLevel reportLevelM153435b = this.f177282a.m153429d().m153435b();
        if (reportLevelM153435b != null) {
            return reportLevelM153435b;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return ReportLevel.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return ReportLevel.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return ReportLevel.WARN;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private final JavaDefaultQualifiers m153329r(Object obj) {
        JavaDefaultQualifiers javaDefaultQualifiers;
        if (this.f177282a.m153427b() || (javaDefaultQualifiers = (JavaDefaultQualifiers) AnnotationQualifiersFqNamesKt.m153343a().get(mo153335i(obj))) == null) {
            return null;
        }
        ReportLevel reportLevelM153326o = m153326o(obj);
        if (reportLevelM153326o == ReportLevel.IGNORE) {
            reportLevelM153326o = null;
        }
        if (reportLevelM153326o == null) {
            return null;
        }
        return JavaDefaultQualifiers.m153393b(javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus.m153961b(javaDefaultQualifiers.m153396d(), null, reportLevelM153326o.m153474d(), 1, null), null, false, 6, null);
    }

    /* JADX INFO: renamed from: t */
    private final Pair m153330t(Object obj) {
        Object objM153323h;
        Object next;
        if (this.f177282a.m153429d().m153437d() || (objM153323h = m153323h(obj, AnnotationQualifiersFqNamesKt.m153347e())) == null) {
            return null;
        }
        Iterator it = mo153337k(obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (m153339s(next) == null);
        if (next == null) {
            return null;
        }
        Iterable iterableMo153331b = mo153331b(objM153323h, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterableMo153331b.iterator();
        while (it2.hasNext()) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = (AnnotationQualifierApplicabilityType) f177281d.get((String) it2.next());
            if (annotationQualifierApplicabilityType != null) {
                linkedHashSet.add(annotationQualifierApplicabilityType);
            }
        }
        return new Pair(next, m153320a(linkedHashSet));
    }

    /* JADX INFO: renamed from: b */
    protected abstract Iterable mo153331b(Object obj, boolean z2);

    /* JADX INFO: renamed from: c */
    public final JavaTypeQualifiersByElementType m153332c(JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, Iterable annotations) {
        EnumMap enumMapM153433b;
        Intrinsics.m151744j(annotations, "annotations");
        if (this.f177282a.m153427b()) {
            return javaTypeQualifiersByElementType;
        }
        ArrayList<JavaDefaultQualifiers> arrayList = new ArrayList();
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            JavaDefaultQualifiers javaDefaultQualifiersM153321d = m153321d(it.next());
            if (javaDefaultQualifiersM153321d != null) {
                arrayList.add(javaDefaultQualifiersM153321d);
            }
        }
        if (arrayList.isEmpty()) {
            return javaTypeQualifiersByElementType;
        }
        EnumMap enumMap = (javaTypeQualifiersByElementType == null || (enumMapM153433b = javaTypeQualifiersByElementType.m153433b()) == null) ? new EnumMap(AnnotationQualifierApplicabilityType.class) : new EnumMap(enumMapM153433b);
        boolean z2 = false;
        for (JavaDefaultQualifiers javaDefaultQualifiers : arrayList) {
            Iterator it2 = javaDefaultQualifiers.m153397e().iterator();
            while (it2.hasNext()) {
                enumMap.put((AnnotationQualifierApplicabilityType) it2.next(), javaDefaultQualifiers);
                z2 = true;
            }
        }
        return !z2 ? javaTypeQualifiersByElementType : new JavaTypeQualifiersByElementType(enumMap);
    }

    /* JADX INFO: renamed from: e */
    public final MutabilityQualifier m153333e(Iterable annotations) {
        MutabilityQualifier mutabilityQualifier;
        Intrinsics.m151744j(annotations, "annotations");
        Iterator it = annotations.iterator();
        MutabilityQualifier mutabilityQualifier2 = null;
        while (it.hasNext()) {
            FqName fqNameMo153335i = mo153335i(it.next());
            if (JvmAnnotationNamesKt.m153460p().contains(fqNameMo153335i)) {
                mutabilityQualifier = MutabilityQualifier.READ_ONLY;
            } else if (JvmAnnotationNamesKt.m153457m().contains(fqNameMo153335i)) {
                mutabilityQualifier = MutabilityQualifier.MUTABLE;
            } else {
                continue;
            }
            if (mutabilityQualifier2 != null && mutabilityQualifier2 != mutabilityQualifier) {
                return null;
            }
            mutabilityQualifier2 = mutabilityQualifier;
        }
        return mutabilityQualifier2;
    }

    /* JADX INFO: renamed from: f */
    public final NullabilityQualifierWithMigrationStatus m153334f(Iterable annotations, Function1 forceWarning) {
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(forceWarning, "forceWarning");
        Iterator it = annotations.iterator();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = null;
        while (it.hasNext()) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM153322g = m153322g(it.next(), forceWarning);
            if (nullabilityQualifierWithMigrationStatus != null) {
                if (nullabilityQualifierWithMigrationStatusM153322g != null && !Intrinsics.m151739e(nullabilityQualifierWithMigrationStatusM153322g, nullabilityQualifierWithMigrationStatus) && (!nullabilityQualifierWithMigrationStatusM153322g.m153964d() || nullabilityQualifierWithMigrationStatus.m153964d())) {
                    if (nullabilityQualifierWithMigrationStatusM153322g.m153964d() || !nullabilityQualifierWithMigrationStatus.m153964d()) {
                        return null;
                    }
                }
            }
            nullabilityQualifierWithMigrationStatus = nullabilityQualifierWithMigrationStatusM153322g;
        }
        return nullabilityQualifierWithMigrationStatus;
    }

    /* JADX INFO: renamed from: i */
    protected abstract FqName mo153335i(Object obj);

    /* JADX INFO: renamed from: j */
    protected abstract Object mo153336j(Object obj);

    /* JADX INFO: renamed from: k */
    protected abstract Iterable mo153337k(Object obj);

    /* JADX INFO: renamed from: m */
    public final boolean m153338m(Object annotation) {
        Intrinsics.m151744j(annotation, "annotation");
        Object objM153323h = m153323h(annotation, StandardNames.FqNames.f176512H);
        if (objM153323h == null) {
            return false;
        }
        Iterable iterableMo153331b = mo153331b(objM153323h, false);
        if ((iterableMo153331b instanceof Collection) && ((Collection) iterableMo153331b).isEmpty()) {
            return false;
        }
        Iterator it = iterableMo153331b.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m151739e((String) it.next(), KotlinTarget.f176866G.name())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final Object m153339s(Object annotation) {
        Object objM153339s;
        Intrinsics.m151744j(annotation, "annotation");
        if (this.f177282a.m153429d().m153437d()) {
            return null;
        }
        if (CollectionsKt.m151126j0(AnnotationQualifiersFqNamesKt.m153344b(), mo153335i(annotation)) || m153324l(annotation, AnnotationQualifiersFqNamesKt.m153348f())) {
            return annotation;
        }
        if (!m153324l(annotation, AnnotationQualifiersFqNamesKt.m153349g())) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f177283b;
        Object objMo153336j = mo153336j(annotation);
        Object obj = concurrentHashMap.get(objMo153336j);
        if (obj != null) {
            return obj;
        }
        Iterator it = mo153337k(annotation).iterator();
        do {
            if (!it.hasNext()) {
                objM153339s = null;
                break;
            }
            objM153339s = m153339s(it.next());
        } while (objM153339s == null);
        if (objM153339s == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objMo153336j, objM153339s);
        return objPutIfAbsent == null ? objM153339s : objPutIfAbsent;
    }
}
