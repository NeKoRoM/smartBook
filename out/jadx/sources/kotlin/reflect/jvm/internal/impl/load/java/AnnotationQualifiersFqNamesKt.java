package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes6.dex */
public final class AnnotationQualifiersFqNamesKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f177293a = new FqName("javax.annotation.meta.TypeQualifierNickname");

    /* JADX INFO: renamed from: b */
    private static final FqName f177294b = new FqName("javax.annotation.meta.TypeQualifier");

    /* JADX INFO: renamed from: c */
    private static final FqName f177295c = new FqName("javax.annotation.meta.TypeQualifierDefault");

    /* JADX INFO: renamed from: d */
    private static final FqName f177296d = new FqName("kotlin.annotations.jvm.UnderMigration");

    /* JADX INFO: renamed from: e */
    private static final List f177297e;

    /* JADX INFO: renamed from: f */
    private static final Map f177298f;

    /* JADX INFO: renamed from: g */
    private static final Map f177299g;

    /* JADX INFO: renamed from: h */
    private static final Set f177300h;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List listQ = CollectionsKt.m151045q(AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, annotationQualifierApplicabilityType, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f177297e = listQ;
        FqName fqNameM153456l = JvmAnnotationNamesKt.m153456l();
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        Map mapO = MapsKt.m151210o(TuplesKt.m150704a(fqNameM153456l, new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), listQ, false)), TuplesKt.m150704a(JvmAnnotationNamesKt.m153453i(), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), listQ, false)));
        f177298f = mapO;
        f177299g = MapsKt.m151216u(MapsKt.m151210o(TuplesKt.m150704a(new FqName("javax.annotation.ParametersAreNullableByDefault"), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, false, 2, null), CollectionsKt.m151033e(annotationQualifierApplicabilityType), false, 4, null)), TuplesKt.m150704a(new FqName("javax.annotation.ParametersAreNonnullByDefault"), new JavaDefaultQualifiers(new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, false, 2, null), CollectionsKt.m151033e(annotationQualifierApplicabilityType), false, 4, null))), mapO);
        f177300h = SetsKt.m151246i(JvmAnnotationNamesKt.m153450f(), JvmAnnotationNamesKt.m153449e());
    }

    /* JADX INFO: renamed from: a */
    public static final Map m153343a() {
        return f177299g;
    }

    /* JADX INFO: renamed from: b */
    public static final Set m153344b() {
        return f177300h;
    }

    /* JADX INFO: renamed from: c */
    public static final Map m153345c() {
        return f177298f;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m153346d() {
        return f177296d;
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m153347e() {
        return f177295c;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m153348f() {
        return f177294b;
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m153349g() {
        return f177293a;
    }
}
