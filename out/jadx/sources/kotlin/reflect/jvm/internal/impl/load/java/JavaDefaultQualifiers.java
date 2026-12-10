package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

/* JADX INFO: loaded from: classes4.dex */
public final class JavaDefaultQualifiers {

    /* JADX INFO: renamed from: a */
    private final NullabilityQualifierWithMigrationStatus f177323a;

    /* JADX INFO: renamed from: b */
    private final Collection f177324b;

    /* JADX INFO: renamed from: c */
    private final boolean f177325c;

    public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z2) {
        Intrinsics.m151744j(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.m151744j(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f177323a = nullabilityQualifier;
        this.f177324b = qualifierApplicabilityTypes;
        this.f177325c = z2;
    }

    public /* synthetic */ JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifierWithMigrationStatus, collection, (i3 & 4) != 0 ? nullabilityQualifierWithMigrationStatus.m153963c() == NullabilityQualifier.NOT_NULL : z2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ JavaDefaultQualifiers m153393b(JavaDefaultQualifiers javaDefaultQualifiers, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, Collection collection, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            nullabilityQualifierWithMigrationStatus = javaDefaultQualifiers.f177323a;
        }
        if ((i3 & 2) != 0) {
            collection = javaDefaultQualifiers.f177324b;
        }
        if ((i3 & 4) != 0) {
            z2 = javaDefaultQualifiers.f177325c;
        }
        return javaDefaultQualifiers.m153394a(nullabilityQualifierWithMigrationStatus, collection, z2);
    }

    /* JADX INFO: renamed from: a */
    public final JavaDefaultQualifiers m153394a(NullabilityQualifierWithMigrationStatus nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z2) {
        Intrinsics.m151744j(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.m151744j(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new JavaDefaultQualifiers(nullabilityQualifier, qualifierApplicabilityTypes, z2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m153395c() {
        return this.f177325c;
    }

    /* JADX INFO: renamed from: d */
    public final NullabilityQualifierWithMigrationStatus m153396d() {
        return this.f177323a;
    }

    /* JADX INFO: renamed from: e */
    public final Collection m153397e() {
        return this.f177324b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaDefaultQualifiers)) {
            return false;
        }
        JavaDefaultQualifiers javaDefaultQualifiers = (JavaDefaultQualifiers) obj;
        return Intrinsics.m151739e(this.f177323a, javaDefaultQualifiers.f177323a) && Intrinsics.m151739e(this.f177324b, javaDefaultQualifiers.f177324b) && this.f177325c == javaDefaultQualifiers.f177325c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((this.f177323a.hashCode() * 31) + this.f177324b.hashCode()) * 31;
        boolean z2 = this.f177325c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f177323a + ", qualifierApplicabilityTypes=" + this.f177324b + ", definitelyNotNull=" + this.f177325c + ')';
    }
}
