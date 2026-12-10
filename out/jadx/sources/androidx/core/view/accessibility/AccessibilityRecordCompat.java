package androidx.core.view.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: loaded from: classes9.dex */
public class AccessibilityRecordCompat {

    /* JADX INFO: renamed from: a */
    private final AccessibilityRecord f36161a;

    /* JADX INFO: renamed from: a */
    public static void m28438a(AccessibilityRecord accessibilityRecord, int i3) {
        accessibilityRecord.setMaxScrollX(i3);
    }

    /* JADX INFO: renamed from: b */
    public static void m28439b(AccessibilityRecord accessibilityRecord, int i3) {
        accessibilityRecord.setMaxScrollY(i3);
    }

    /* JADX INFO: renamed from: c */
    public static void m28440c(AccessibilityRecord accessibilityRecord, View view, int i3) {
        accessibilityRecord.setSource(view, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityRecordCompat)) {
            return false;
        }
        AccessibilityRecordCompat accessibilityRecordCompat = (AccessibilityRecordCompat) obj;
        AccessibilityRecord accessibilityRecord = this.f36161a;
        if (accessibilityRecord == null) {
            return accessibilityRecordCompat.f36161a == null;
        }
        return accessibilityRecord.equals(accessibilityRecordCompat.f36161a);
    }

    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f36161a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }
}
