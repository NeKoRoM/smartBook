package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes11.dex */
public final class AccessibilityEventCompat {

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28285a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.isAccessibilityDataSensitive();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m28286b(AccessibilityEvent accessibilityEvent, boolean z2) {
            accessibilityEvent.setAccessibilityDataSensitive(z2);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ContentChangeType {
    }

    /* JADX INFO: renamed from: a */
    public static int m28283a(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    /* JADX INFO: renamed from: b */
    public static void m28284b(AccessibilityEvent accessibilityEvent, int i3) {
        accessibilityEvent.setContentChangeTypes(i3);
    }
}
