package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class NullabilityQualifierWithMigrationStatus {

    /* JADX INFO: renamed from: a */
    private final NullabilityQualifier f177766a;

    /* JADX INFO: renamed from: b */
    private final boolean f177767b;

    public NullabilityQualifierWithMigrationStatus(NullabilityQualifier qualifier, boolean z2) {
        Intrinsics.m151744j(qualifier, "qualifier");
        this.f177766a = qualifier;
        this.f177767b = z2;
    }

    public /* synthetic */ NullabilityQualifierWithMigrationStatus(NullabilityQualifier nullabilityQualifier, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, (i3 & 2) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ NullabilityQualifierWithMigrationStatus m153961b(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifier nullabilityQualifier, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            nullabilityQualifier = nullabilityQualifierWithMigrationStatus.f177766a;
        }
        if ((i3 & 2) != 0) {
            z2 = nullabilityQualifierWithMigrationStatus.f177767b;
        }
        return nullabilityQualifierWithMigrationStatus.m153962a(nullabilityQualifier, z2);
    }

    /* JADX INFO: renamed from: a */
    public final NullabilityQualifierWithMigrationStatus m153962a(NullabilityQualifier qualifier, boolean z2) {
        Intrinsics.m151744j(qualifier, "qualifier");
        return new NullabilityQualifierWithMigrationStatus(qualifier, z2);
    }

    /* JADX INFO: renamed from: c */
    public final NullabilityQualifier m153963c() {
        return this.f177766a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m153964d() {
        return this.f177767b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NullabilityQualifierWithMigrationStatus)) {
            return false;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus = (NullabilityQualifierWithMigrationStatus) obj;
        return this.f177766a == nullabilityQualifierWithMigrationStatus.f177766a && this.f177767b == nullabilityQualifierWithMigrationStatus.f177767b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f177766a.hashCode() * 31;
        boolean z2 = this.f177767b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f177766a + ", isForWarningOnly=" + this.f177767b + ')';
    }
}
