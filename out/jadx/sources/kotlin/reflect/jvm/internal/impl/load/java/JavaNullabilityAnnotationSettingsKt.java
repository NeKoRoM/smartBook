package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class JavaNullabilityAnnotationSettingsKt {

    /* JADX INFO: renamed from: a */
    private static final FqName f177331a;

    /* JADX INFO: renamed from: b */
    private static final FqName f177332b;

    /* JADX INFO: renamed from: c */
    private static final FqName f177333c;

    /* JADX INFO: renamed from: d */
    private static final FqName f177334d;

    /* JADX INFO: renamed from: e */
    private static final String f177335e;

    /* JADX INFO: renamed from: f */
    private static final FqName[] f177336f;

    /* JADX INFO: renamed from: g */
    private static final NullabilityAnnotationStates f177337g;

    /* JADX INFO: renamed from: h */
    private static final JavaNullabilityAnnotationsStatus f177338h;

    static {
        FqName fqName = new FqName("org.jspecify.nullness");
        f177331a = fqName;
        FqName fqName2 = new FqName("org.jspecify.annotations");
        f177332b = fqName2;
        FqName fqName3 = new FqName("io.reactivex.rxjava3.annotations");
        f177333c = fqName3;
        FqName fqName4 = new FqName("org.checkerframework.checker.nullness.compatqual");
        f177334d = fqName4;
        String strM155631b = fqName3.m155631b();
        Intrinsics.m151743i(strM155631b, "RXJAVA3_ANNOTATIONS_PACKAGE.asString()");
        f177335e = strM155631b;
        f177336f = new FqName[]{new FqName(strM155631b + ".Nullable"), new FqName(strM155631b + ".NonNull")};
        FqName fqName5 = new FqName("org.jetbrains.annotations");
        JavaNullabilityAnnotationsStatus.Companion companion = JavaNullabilityAnnotationsStatus.f177339d;
        Pair pairM150704a = TuplesKt.m150704a(fqName5, companion.m153425a());
        Pair pairM150704a2 = TuplesKt.m150704a(new FqName("androidx.annotation"), companion.m153425a());
        Pair pairM150704a3 = TuplesKt.m150704a(new FqName("android.support.annotation"), companion.m153425a());
        Pair pairM150704a4 = TuplesKt.m150704a(new FqName("android.annotation"), companion.m153425a());
        Pair pairM150704a5 = TuplesKt.m150704a(new FqName("com.android.annotations"), companion.m153425a());
        Pair pairM150704a6 = TuplesKt.m150704a(new FqName("org.eclipse.jdt.annotation"), companion.m153425a());
        Pair pairM150704a7 = TuplesKt.m150704a(new FqName("org.checkerframework.checker.nullness.qual"), companion.m153425a());
        Pair pairM150704a8 = TuplesKt.m150704a(fqName4, companion.m153425a());
        Pair pairM150704a9 = TuplesKt.m150704a(new FqName("javax.annotation"), companion.m153425a());
        Pair pairM150704a10 = TuplesKt.m150704a(new FqName("edu.umd.cs.findbugs.annotations"), companion.m153425a());
        Pair pairM150704a11 = TuplesKt.m150704a(new FqName("io.reactivex.annotations"), companion.m153425a());
        FqName fqName6 = new FqName("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pairM150704a12 = TuplesKt.m150704a(fqName6, new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairM150704a13 = TuplesKt.m150704a(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null));
        Pair pairM150704a14 = TuplesKt.m150704a(new FqName("lombok"), companion.m153425a());
        KotlinVersion kotlinVersion = new KotlinVersion(1, 9);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f177337g = new NullabilityAnnotationStatesImpl(MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, pairM150704a6, pairM150704a7, pairM150704a8, pairM150704a9, pairM150704a10, pairM150704a11, pairM150704a12, pairM150704a13, pairM150704a14, TuplesKt.m150704a(fqName, new JavaNullabilityAnnotationsStatus(reportLevel, kotlinVersion, reportLevel2)), TuplesKt.m150704a(fqName2, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 9), reportLevel2)), TuplesKt.m150704a(fqName3, new JavaNullabilityAnnotationsStatus(reportLevel, new KotlinVersion(1, 8), reportLevel2))));
        f177338h = new JavaNullabilityAnnotationsStatus(reportLevel, null, null, 4, null);
    }

    /* JADX INFO: renamed from: a */
    public static final Jsr305Settings m153413a(KotlinVersion configuredKotlinVersion) {
        Intrinsics.m151744j(configuredKotlinVersion, "configuredKotlinVersion");
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = f177338h;
        ReportLevel reportLevelM153423c = (javaNullabilityAnnotationsStatus.m153424d() == null || javaNullabilityAnnotationsStatus.m153424d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.m153423c() : javaNullabilityAnnotationsStatus.m153422b();
        return new Jsr305Settings(reportLevelM153423c, m153415c(reportLevelM153423c), null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Jsr305Settings m153414b(KotlinVersion kotlinVersion, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            kotlinVersion = KotlinVersion.CURRENT;
        }
        return m153413a(kotlinVersion);
    }

    /* JADX INFO: renamed from: c */
    public static final ReportLevel m153415c(ReportLevel globalReportLevel) {
        Intrinsics.m151744j(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    /* JADX INFO: renamed from: d */
    public static final ReportLevel m153416d(FqName annotationFqName) {
        Intrinsics.m151744j(annotationFqName, "annotationFqName");
        return m153420h(annotationFqName, NullabilityAnnotationStates.f177402a.m153462a(), null, 4, null);
    }

    /* JADX INFO: renamed from: e */
    public static final FqName m153417e() {
        return f177332b;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName[] m153418f() {
        return f177336f;
    }

    /* JADX INFO: renamed from: g */
    public static final ReportLevel m153419g(FqName annotation, NullabilityAnnotationStates configuredReportLevels, KotlinVersion configuredKotlinVersion) {
        Intrinsics.m151744j(annotation, "annotation");
        Intrinsics.m151744j(configuredReportLevels, "configuredReportLevels");
        Intrinsics.m151744j(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevel = (ReportLevel) configuredReportLevels.mo153461a(annotation);
        if (reportLevel != null) {
            return reportLevel;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) f177337g.mo153461a(annotation);
        if (javaNullabilityAnnotationsStatus == null) {
            return ReportLevel.IGNORE;
        }
        return (javaNullabilityAnnotationsStatus.m153424d() == null || javaNullabilityAnnotationsStatus.m153424d().compareTo(configuredKotlinVersion) > 0) ? javaNullabilityAnnotationsStatus.m153423c() : javaNullabilityAnnotationsStatus.m153422b();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ ReportLevel m153420h(FqName fqName, NullabilityAnnotationStates nullabilityAnnotationStates, KotlinVersion kotlinVersion, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            kotlinVersion = new KotlinVersion(1, 7, 20);
        }
        return m153419g(fqName, nullabilityAnnotationStates, kotlinVersion);
    }
}
