package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class JavaNullabilityAnnotationsStatus {

    /* JADX INFO: renamed from: d */
    public static final Companion f177339d = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final JavaNullabilityAnnotationsStatus f177340e = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a */
    private final ReportLevel f177341a;

    /* JADX INFO: renamed from: b */
    private final KotlinVersion f177342b;

    /* JADX INFO: renamed from: c */
    private final ReportLevel f177343c;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JavaNullabilityAnnotationsStatus m153425a() {
            return JavaNullabilityAnnotationsStatus.f177340e;
        }
    }

    public JavaNullabilityAnnotationsStatus(ReportLevel reportLevelBefore, KotlinVersion kotlinVersion, ReportLevel reportLevelAfter) {
        Intrinsics.m151744j(reportLevelBefore, "reportLevelBefore");
        Intrinsics.m151744j(reportLevelAfter, "reportLevelAfter");
        this.f177341a = reportLevelBefore;
        this.f177342b = kotlinVersion;
        this.f177343c = reportLevelAfter;
    }

    public /* synthetic */ JavaNullabilityAnnotationsStatus(ReportLevel reportLevel, KotlinVersion kotlinVersion, ReportLevel reportLevel2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i3 & 2) != 0 ? new KotlinVersion(1, 0) : kotlinVersion, (i3 & 4) != 0 ? reportLevel : reportLevel2);
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m153422b() {
        return this.f177343c;
    }

    /* JADX INFO: renamed from: c */
    public final ReportLevel m153423c() {
        return this.f177341a;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinVersion m153424d() {
        return this.f177342b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus) obj;
        return this.f177341a == javaNullabilityAnnotationsStatus.f177341a && Intrinsics.m151739e(this.f177342b, javaNullabilityAnnotationsStatus.f177342b) && this.f177343c == javaNullabilityAnnotationsStatus.f177343c;
    }

    public int hashCode() {
        int iHashCode = this.f177341a.hashCode() * 31;
        KotlinVersion kotlinVersion = this.f177342b;
        return ((iHashCode + (kotlinVersion == null ? 0 : kotlinVersion.getVersion())) * 31) + this.f177343c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f177341a + ", sinceVersion=" + this.f177342b + ", reportLevelAfter=" + this.f177343c + ')';
    }
}
